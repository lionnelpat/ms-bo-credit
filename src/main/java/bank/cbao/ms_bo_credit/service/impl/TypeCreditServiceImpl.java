package bank.cbao.ms_bo_credit.service.impl;

import bank.cbao.ms_bo_credit.domain.entity.Pays;
import bank.cbao.ms_bo_credit.domain.entity.TypeCredit;
import bank.cbao.ms_bo_credit.dto.request.TypeCreditRequestDTO;
import bank.cbao.ms_bo_credit.dto.response.TypeCreditResponseDTO;
import bank.cbao.ms_bo_credit.exception.CodeDejaExistantException;
import bank.cbao.ms_bo_credit.exception.ResourceNotFoundException;
import bank.cbao.ms_bo_credit.mapper.TypeCreditMapper;
import bank.cbao.ms_bo_credit.repository.PaysRepository;
import bank.cbao.ms_bo_credit.repository.TypeCreditRepository;
import bank.cbao.ms_bo_credit.service.TypeCreditService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TypeCreditServiceImpl implements TypeCreditService {

    private final TypeCreditRepository typeCreditRepository;
    private final PaysRepository paysRepository;
    private final TypeCreditMapper typeCreditMapper;

    @Override
    @Transactional
    public TypeCreditResponseDTO creer(TypeCreditRequestDTO dto) {
        if (typeCreditRepository.existsByCode(dto.code().toUpperCase().trim())) {
            throw new CodeDejaExistantException("Un type de crédit avec le code '%s' existe déjà".formatted(dto.code()));
        }
        validerMontantsEtDurees(dto);
        Pays pays = trouverPays(dto.codePays());
        TypeCredit tc = typeCreditMapper.toEntity(dto, pays);
        return typeCreditMapper.toDto(typeCreditRepository.save(tc));
    }

    @Override
    @Transactional
    public TypeCreditResponseDTO modifier(UUID id, TypeCreditRequestDTO dto) {
        TypeCredit tc = trouverEntite(id);
        if (typeCreditRepository.existsByCodeAndIdNot(dto.code().toUpperCase().trim(), id)) {
            throw new CodeDejaExistantException("Un type de crédit avec le code '%s' existe déjà".formatted(dto.code()));
        }
        validerMontantsEtDurees(dto);
        Pays pays = trouverPays(dto.codePays());
        typeCreditMapper.updateEntity(tc, dto, pays);
        return typeCreditMapper.toDto(typeCreditRepository.save(tc));
    }

    @Override
    public TypeCreditResponseDTO trouverParId(UUID id) {
        return typeCreditMapper.toDto(trouverEntite(id));
    }

    @Override
    public Page<TypeCreditResponseDTO> rechercher(String codePays, String libelle, Boolean actif, Pageable pageable) {
        return typeCreditRepository.search(codePays, libelle, actif, pageable)
                .map(typeCreditMapper::toDto);
    }

    @Override
    @Transactional
    public TypeCreditResponseDTO changerStatut(UUID id, boolean actif) {
        TypeCredit tc = trouverEntite(id);
        tc.setActif(actif);
        return typeCreditMapper.toDto(typeCreditRepository.save(tc));
    }

    @Override
    @Transactional
    public void supprimer(UUID id) {
        TypeCredit tc = trouverEntite(id);
        tc.setDeletedAt(LocalDateTime.now());
        tc.setDeletedBy(utilisateurCourant());
        typeCreditRepository.save(tc);
    }

    private TypeCredit trouverEntite(UUID id) {
        return typeCreditRepository.findById(id)
                .filter(tc -> tc.getDeletedAt() == null)
                .orElseThrow(() -> new ResourceNotFoundException("Type de crédit introuvable : " + id));
    }

    private Pays trouverPays(String codePays) {
        return paysRepository.findByCodePays(codePays.toUpperCase().trim())
                .orElseThrow(() -> new ResourceNotFoundException("Pays introuvable : " + codePays));
    }

    private void validerMontantsEtDurees(TypeCreditRequestDTO dto) {
        if (dto.montantMin().compareTo(dto.montantMax()) >= 0) {
            throw new IllegalArgumentException("Le montant minimum doit être inférieur au montant maximum");
        }
        if (dto.dureeMinMois() >= dto.dureeMaxMois()) {
            throw new IllegalArgumentException("La durée minimum doit être inférieure à la durée maximum");
        }
        if (dto.tauxNominalMin().compareTo(dto.tauxNominalMax()) >= 0) {
            throw new IllegalArgumentException("Le taux nominal minimum doit être inférieur au taux maximum");
        }
        // tauxNominalDefaut est optionnel : on ne valide les bornes que s'il est fourni
        if (dto.tauxNominalDefaut() != null
                && (dto.tauxNominalDefaut().compareTo(dto.tauxNominalMin()) < 0
                    || dto.tauxNominalDefaut().compareTo(dto.tauxNominalMax()) > 0)) {
            throw new IllegalArgumentException("Le taux nominal par défaut doit être compris entre le min et le max");
        }
    }

    private String utilisateurCourant() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()
                || auth instanceof AnonymousAuthenticationToken) {
            return "system";
        }
        return auth.getName();
    }
}
