package bank.cbao.ms_bo_credit.service.impl;

import bank.cbao.ms_bo_credit.client.AmplitudeClient;
import bank.cbao.ms_bo_credit.domain.entity.Credit;
import bank.cbao.ms_bo_credit.dto.external.AmplitudeCreditDTO;
import bank.cbao.ms_bo_credit.dto.response.CreditCatalogDTO;
import bank.cbao.ms_bo_credit.dto.response.SynchronisationResultDTO;
import bank.cbao.ms_bo_credit.mapper.CreditMapper;
import bank.cbao.ms_bo_credit.repository.CreditRepository;
import bank.cbao.ms_bo_credit.service.CreditService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CreditServiceImpl implements CreditService {

    private final CreditRepository creditRepository;
    private final AmplitudeClient amplitudeClient;
    private final CreditMapper creditMapper;

    @Override
    @Transactional
    public SynchronisationResultDTO synchroniserDepuisAmplitude() {
        List<AmplitudeCreditDTO> credits = amplitudeClient.fetchCredits();
        int nouveaux = 0;
        int misAJour = 0;

        for (AmplitudeCreditDTO dto : credits) {
            String code = dto.code().toUpperCase().trim();
            Credit existant = creditRepository.findByCode(code).orElse(null);
            if (existant == null) {
                creditRepository.save(creditMapper.fromAmplitude(dto));
                nouveaux++;
            } else {
                if (!Objects.equals(existant.getLibelle(), dto.libelle())) {
                    existant.setLibelle(dto.libelle());
                    creditRepository.save(existant);
                }
                misAJour++;
            }
        }

        log.info("Synchronisation Amplitude — {} reçus, {} nouveaux, {} existants",
                credits.size(), nouveaux, misAJour);
        return new SynchronisationResultDTO(credits.size(), nouveaux, misAJour);
    }

    @Override
    public Page<CreditCatalogDTO> listerCatalogue(String q, Pageable pageable) {
        return creditRepository.search(q, pageable).map(creditMapper::toDto);
    }
}
