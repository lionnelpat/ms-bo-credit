package bank.cbao.ms_bo_credit.service.impl;

import bank.cbao.ms_bo_credit.domain.entity.Pays;
import bank.cbao.ms_bo_credit.dto.request.PaysRequestDTO;
import bank.cbao.ms_bo_credit.dto.response.PaysResponseDTO;
import bank.cbao.ms_bo_credit.exception.CodeDejaExistantException;
import bank.cbao.ms_bo_credit.exception.ResourceNotFoundException;
import bank.cbao.ms_bo_credit.mapper.PaysMapper;
import bank.cbao.ms_bo_credit.repository.PaysRepository;
import bank.cbao.ms_bo_credit.service.PaysService;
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
public class PaysServiceImpl implements PaysService {

    private final PaysRepository paysRepository;
    private final PaysMapper paysMapper;

    @Override
    @Transactional
    public PaysResponseDTO creer(PaysRequestDTO dto) {
        if (paysRepository.existsByCodePays(dto.codePays().toUpperCase().trim())) {
            throw new CodeDejaExistantException("Un pays avec le code '%s' existe déjà".formatted(dto.codePays()));
        }
        Pays pays = paysMapper.toEntity(dto);
        return paysMapper.toDto(paysRepository.save(pays));
    }

    @Override
    @Transactional
    public PaysResponseDTO modifier(UUID id, PaysRequestDTO dto) {
        Pays pays = trouverEntite(id);
        if (paysRepository.existsByCodePaysAndIdNot(dto.codePays().toUpperCase().trim(), id)) {
            throw new CodeDejaExistantException("Un pays avec le code '%s' existe déjà".formatted(dto.codePays()));
        }
        paysMapper.updateEntity(pays, dto);
        return paysMapper.toDto(paysRepository.save(pays));
    }

    @Override
    public PaysResponseDTO trouverParId(UUID id) {
        return paysMapper.toDto(trouverEntite(id));
    }

    @Override
    public PaysResponseDTO trouverParCode(String codePays) {
        return paysRepository.findByCodePays(codePays.toUpperCase().trim())
                .map(paysMapper::toDto)
                .orElseThrow(() -> new ResourceNotFoundException("Pays introuvable : " + codePays));
    }

    @Override
    public Page<PaysResponseDTO> rechercher(String libelle, Boolean actif, Pageable pageable) {
        return paysRepository.search(libelle, actif, pageable).map(paysMapper::toDto);
    }

    @Override
    @Transactional
    public PaysResponseDTO changerStatut(UUID id, boolean actif) {
        Pays pays = trouverEntite(id);
        pays.setActif(actif);
        return paysMapper.toDto(paysRepository.save(pays));
    }

    @Override
    @Transactional
    public void supprimer(UUID id) {
        Pays pays = trouverEntite(id);
        pays.setDeletedAt(LocalDateTime.now());
        pays.setDeletedBy(utilisateurCourant());
        paysRepository.save(pays);
    }

    private Pays trouverEntite(UUID id) {
        return paysRepository.findById(id)
                .filter(p -> p.getDeletedAt() == null)
                .orElseThrow(() -> new ResourceNotFoundException("Pays introuvable : " + id));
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
