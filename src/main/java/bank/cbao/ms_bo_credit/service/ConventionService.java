package bank.cbao.ms_bo_credit.service;

import bank.cbao.ms_bo_credit.domain.enums.StatutConvention;
import bank.cbao.ms_bo_credit.domain.enums.TypeEmployeur;
import bank.cbao.ms_bo_credit.dto.request.ConventionRequestDTO;
import bank.cbao.ms_bo_credit.dto.request.ConventionUpdateRequestDTO;
import bank.cbao.ms_bo_credit.dto.response.ClientVerificationDTO;
import bank.cbao.ms_bo_credit.dto.response.ConventionResponseDTO;
import bank.cbao.ms_bo_credit.dto.response.ConventionSummaryDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface ConventionService {

    /** Vérifie un indice client dans le core banking (RG3/RG4). */
    ClientVerificationDTO verifierIndiceClient(String indice);

    /** Crée et soumet une convention pour validation (RG1-RG11). */
    ConventionResponseDTO creerEtSoumettre(ConventionRequestDTO dto);

    /** Modifie une convention (tout sauf l'identité de l'employeur). */
    ConventionResponseDTO modifier(UUID id, ConventionUpdateRequestDTO dto);

    /** Change le statut d'une convention (valider / rejeter / archiver / suspendre). */
    ConventionResponseDTO changerStatut(UUID id, StatutConvention statut);

    /** Suppression logique (soft delete) d'une convention. */
    void supprimer(UUID id);

    /** Détail d'une convention. */
    ConventionResponseDTO trouverParId(UUID id);

    /** Liste + recherche (indice/raison sociale) + filtres (statut, type employeur). */
    Page<ConventionSummaryDTO> rechercher(String q, StatutConvention statut,
                                          TypeEmployeur typeEmployeur, Pageable pageable);
}
