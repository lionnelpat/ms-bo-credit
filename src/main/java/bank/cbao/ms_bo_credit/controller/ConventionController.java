package bank.cbao.ms_bo_credit.controller;

import bank.cbao.ms_bo_credit.common.response.ApiResponse;
import bank.cbao.ms_bo_credit.domain.enums.StatutConvention;
import bank.cbao.ms_bo_credit.domain.enums.TypeEmployeur;
import bank.cbao.ms_bo_credit.dto.request.ConventionRequestDTO;
import bank.cbao.ms_bo_credit.dto.request.ConventionUpdateRequestDTO;
import bank.cbao.ms_bo_credit.dto.response.ConventionResponseDTO;
import bank.cbao.ms_bo_credit.dto.response.ConventionSummaryDTO;
import bank.cbao.ms_bo_credit.service.ConventionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

/**
 * Gestion des conventions employeur.
 */
@RestController
@RequestMapping("/api/v1/conventions")
@RequiredArgsConstructor
public class ConventionController {

    private final ConventionService conventionService;

    /** Crée et soumet une convention pour validation (cinématique CRED-70). */
    @PostMapping
    public ResponseEntity<ApiResponse<ConventionResponseDTO>> creer(
            @Valid @RequestBody ConventionRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Convention créée et soumise pour validation",
                        conventionService.creerEtSoumettre(dto)));
    }

    /** Liste + recherche (indice/nom) + filtres (statut, périmètre). */
    @GetMapping
    public ResponseEntity<ApiResponse<Page<ConventionSummaryDTO>>> rechercher(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) StatutConvention statut,
            @RequestParam(required = false) TypeEmployeur typeEmployeur,
            @PageableDefault(size = 20, sort = "createdAt") Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.ok(
                conventionService.rechercher(q, statut, typeEmployeur, pageable)));
    }

    /** Détail d'une convention. */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ConventionResponseDTO>> trouverParId(@PathVariable UUID id) {
        return ResponseEntity.ok(ApiResponse.ok(conventionService.trouverParId(id)));
    }

    /** Modifie une convention (tout sauf l'identité de l'employeur). */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ConventionResponseDTO>> modifier(
            @PathVariable UUID id,
            @Valid @RequestBody ConventionUpdateRequestDTO dto) {
        return ResponseEntity.ok(ApiResponse.ok(
                "Convention mise à jour", conventionService.modifier(id, dto)));
    }

    /** Change le statut d'une convention (valider → ACTIVE, rejeter → REJETEE, archiver → ARCHIVE, ...). */
    @PatchMapping("/{id}/statut")
    public ResponseEntity<ApiResponse<ConventionResponseDTO>> changerStatut(
            @PathVariable UUID id,
            @RequestParam StatutConvention statut) {
        return ResponseEntity.ok(ApiResponse.ok(
                "Statut mis à jour : " + statut, conventionService.changerStatut(id, statut)));
    }

    /** Suppression logique (soft delete) d'une convention. */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> supprimer(@PathVariable UUID id) {
        conventionService.supprimer(id);
        return ResponseEntity.ok(ApiResponse.ok("Convention supprimée", null));
    }
}
