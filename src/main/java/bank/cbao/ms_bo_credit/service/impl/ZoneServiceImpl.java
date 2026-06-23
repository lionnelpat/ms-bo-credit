package bank.cbao.ms_bo_credit.service.impl;

import bank.cbao.ms_bo_credit.domain.entity.Agence;
import bank.cbao.ms_bo_credit.dto.response.AgenceDTO;
import bank.cbao.ms_bo_credit.dto.response.ZoneAvecAgencesDTO;
import bank.cbao.ms_bo_credit.repository.ZoneRepository;
import bank.cbao.ms_bo_credit.service.ZoneService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ZoneServiceImpl implements ZoneService {

    private final ZoneRepository zoneRepository;

    @Override
    public List<ZoneAvecAgencesDTO> listerZonesAvecAgences() {
        return zoneRepository.findAllAvecAgences().stream()
                .map(zone -> {
                    List<AgenceDTO> agences = zone.getAgences().stream()
                            .filter(a -> a.getDeletedAt() == null)
                            .sorted(Comparator.comparing(Agence::getCode))
                            .map(a -> new AgenceDTO(a.getCode(), a.getCodeSecondaire(), a.getNom()))
                            .toList();
                    return new ZoneAvecAgencesDTO(zone.getLibelle(), agences.size(), agences);
                })
                .toList();
    }
}
