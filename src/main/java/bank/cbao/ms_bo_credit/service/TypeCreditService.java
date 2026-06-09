package bank.cbao.ms_bo_credit.service;

import bank.cbao.ms_bo_credit.dto.request.TypeCreditRequestDTO;
import bank.cbao.ms_bo_credit.dto.response.TypeCreditResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface TypeCreditService {

    TypeCreditResponseDTO creer(TypeCreditRequestDTO dto);

    TypeCreditResponseDTO modifier(UUID id, TypeCreditRequestDTO dto);

    TypeCreditResponseDTO trouverParId(UUID id);

    Page<TypeCreditResponseDTO> rechercher(String codePays, String libelle, Boolean actif, Pageable pageable);

    TypeCreditResponseDTO changerStatut(UUID id, boolean actif);

    void supprimer(UUID id);
}
