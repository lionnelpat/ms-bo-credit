package bank.cbao.ms_bo_credit.service;

import bank.cbao.ms_bo_credit.dto.request.PaysRequestDTO;
import bank.cbao.ms_bo_credit.dto.response.PaysResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface PaysService {

    PaysResponseDTO creer(PaysRequestDTO dto);

    PaysResponseDTO modifier(UUID id, PaysRequestDTO dto);

    PaysResponseDTO trouverParId(UUID id);

    PaysResponseDTO trouverParCode(String codePays);

    Page<PaysResponseDTO> rechercher(String libelle, Boolean actif, Pageable pageable);

    PaysResponseDTO changerStatut(UUID id, boolean actif);

    void supprimer(UUID id);
}
