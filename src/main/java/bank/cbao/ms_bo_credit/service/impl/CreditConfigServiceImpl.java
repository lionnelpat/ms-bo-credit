package bank.cbao.ms_bo_credit.service.impl;

import bank.cbao.ms_bo_credit.domain.entity.Credit;
import bank.cbao.ms_bo_credit.domain.entity.CreditConfig;
import bank.cbao.ms_bo_credit.domain.entity.Pays;
import bank.cbao.ms_bo_credit.domain.entity.TypeCredit;
import bank.cbao.ms_bo_credit.domain.enums.StatutCredit;
import bank.cbao.ms_bo_credit.dto.request.CreditConfigRequestDTO;
import bank.cbao.ms_bo_credit.dto.request.CreditParametrageRequestDTO;
import bank.cbao.ms_bo_credit.dto.response.CreditConfigResponseDTO;
import bank.cbao.ms_bo_credit.dto.response.CreditConfigSummaryDTO;
import bank.cbao.ms_bo_credit.exception.CodeDejaExistantException;
import bank.cbao.ms_bo_credit.exception.ResourceNotFoundException;
import bank.cbao.ms_bo_credit.mapper.CreditConfigMapper;
import bank.cbao.ms_bo_credit.repository.CreditConfigRepository;
import bank.cbao.ms_bo_credit.repository.CreditRepository;
import bank.cbao.ms_bo_credit.repository.PaysRepository;
import bank.cbao.ms_bo_credit.repository.TypeCreditRepository;
import bank.cbao.ms_bo_credit.service.CreditConfigService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CreditConfigServiceImpl implements CreditConfigService {

    private final CreditConfigRepository creditConfigRepository;
    private final CreditRepository creditRepository;
    private final PaysRepository paysRepository;
    private final TypeCreditRepository typeCreditRepository;
    private final CreditConfigMapper creditConfigMapper;

    @Override
    @Transactional
    public CreditConfigResponseDTO creer(CreditConfigRequestDTO dto) {
        Credit credit = creditRepository.findById(dto.creditId())
                .filter(c -> c.getDeletedAt() == null)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Crédit (catalogue) introuvable : " + dto.creditId()));

        if (creditConfigRepository.existsByCreditId(credit.getId())) {
            throw new CodeDejaExistantException(
                    "Une configuration existe déjà pour le crédit '%s'".formatted(credit.getCode()));
        }

        CreditParametrageRequestDTO parametrage = dto.toParametrage();
        validerBornes(parametrage);

        CreditConfig config = creditConfigMapper.nouvelleConfig(credit);
        appliquerRelationsEtParametrage(config, parametrage);
        return creditConfigMapper.toDto(creditConfigRepository.save(config));
    }

    @Override
    @Transactional
    public CreditConfigResponseDTO modifierParametrage(UUID id, CreditParametrageRequestDTO dto) {
        CreditConfig config = trouverEntite(id);
        validerBornes(dto);
        appliquerRelationsEtParametrage(config, dto);
        return creditConfigMapper.toDto(creditConfigRepository.save(config));
    }

    @Override
    public CreditConfigResponseDTO trouverParId(UUID id) {
        return creditConfigMapper.toDto(trouverEntite(id));
    }

    @Override
    public Page<CreditConfigResponseDTO> rechercher(String q, String codePays, UUID typeCreditId,
                                                   StatutCredit statut, Pageable pageable) {
        return creditConfigRepository.search(q, codePays, typeCreditId, statut, pageable)
                .map(creditConfigMapper::toDto);
    }

    @Override
    @Transactional
    public CreditConfigResponseDTO changerStatut(UUID id, StatutCredit statut) {
        CreditConfig config = trouverEntite(id);
        config.setStatut(statut);
        return creditConfigMapper.toDto(creditConfigRepository.save(config));
    }

    // ===== Helpers =====

    private void appliquerRelationsEtParametrage(CreditConfig config, CreditParametrageRequestDTO dto) {
        Pays pays = null;
        if (dto.codePays() != null && !dto.codePays().isBlank()) {
            pays = paysRepository.findByCodePays(dto.codePays().toUpperCase().trim())
                    .orElseThrow(() -> new ResourceNotFoundException("Pays introuvable : " + dto.codePays()));
        }
        TypeCredit typeCredit = null;
        if (dto.typeCreditId() != null) {
            typeCredit = typeCreditRepository.findById(dto.typeCreditId())
                    .filter(tc -> tc.getDeletedAt() == null)
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Type de crédit introuvable : " + dto.typeCreditId()));
        }
        creditConfigMapper.appliquerParametrage(config, dto, pays, typeCredit);
    }

    private CreditConfig trouverEntite(UUID id) {
        return creditConfigRepository.findById(id)
                .filter(c -> c.getDeletedAt() == null)
                .orElseThrow(() -> new ResourceNotFoundException("Configuration introuvable : " + id));
    }

    private void validerBornes(CreditParametrageRequestDTO dto) {
        if (dto.montantMin() != null && dto.montantMax() != null
                && dto.montantMin().compareTo(dto.montantMax()) >= 0) {
            throw new IllegalArgumentException("Le montant minimum doit être inférieur au montant maximum");
        }
        if (dto.tauxMin() != null && dto.tauxMax() != null
                && dto.tauxMin().compareTo(dto.tauxMax()) >= 0) {
            throw new IllegalArgumentException("Le taux minimum doit être inférieur au taux maximum");
        }
        if (dto.dureeMin() != null && dto.dureeMax() != null
                && dto.dureeMin() >= dto.dureeMax()) {
            throw new IllegalArgumentException("La durée minimum doit être inférieure à la durée maximum");
        }
        if (dto.tauxStandard() != null && dto.tauxMin() != null && dto.tauxMax() != null
                && (dto.tauxStandard().compareTo(dto.tauxMin()) < 0
                    || dto.tauxStandard().compareTo(dto.tauxMax()) > 0)) {
            throw new IllegalArgumentException("Le taux standard doit être compris entre le taux min et le taux max");
        }
    }
}
