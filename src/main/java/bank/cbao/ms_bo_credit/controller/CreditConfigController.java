package bank.cbao.ms_bo_credit.controller;

import bank.cbao.ms_bo_credit.common.response.ApiResponse;
import bank.cbao.ms_bo_credit.domain.enums.StatutCredit;
import bank.cbao.ms_bo_credit.dto.request.CreditConfigRequestDTO;
import bank.cbao.ms_bo_credit.dto.request.CreditParametrageRequestDTO;
import bank.cbao.ms_bo_credit.dto.response.CreditConfigResponseDTO;
import bank.cbao.ms_bo_credit.dto.response.CreditConfigSummaryDTO;
import bank.cbao.ms_bo_credit.service.CreditConfigService;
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
 * CRUD du paramétrage des crédits (configurations).
 */
@RestController
@RequestMapping("/api/v1/credit-configs")
@RequiredArgsConstructor
public class CreditConfigController {

    private final CreditConfigService creditConfigService;

    /** Crée une configuration à partir d'un crédit du catalogue. */
    @PostMapping
    public ResponseEntity<ApiResponse<CreditConfigResponseDTO>> creer(
            @Valid @RequestBody CreditConfigRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Configuration créée", creditConfigService.creer(dto)));
    }

    /** Liste + recherche (code/libellé via q) + filtres (pays, type, statut). */
    @GetMapping
    public ResponseEntity<ApiResponse<Page<CreditConfigResponseDTO>>> rechercher(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) String codePays,
            @RequestParam(required = false) UUID typeCreditId,
            @RequestParam(required = false) StatutCredit statut,
            @PageableDefault(size = 20, sort = "statut") Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.ok(
                creditConfigService.rechercher(q, codePays, typeCreditId, statut, pageable)));
    }

    /** Détail d'une configuration, paramétrage inclus. */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CreditConfigResponseDTO>> trouverParId(@PathVariable UUID id) {
        return ResponseEntity.ok(ApiResponse.ok(creditConfigService.trouverParId(id)));
    }

    /** Ajoute / met à jour le paramétrage métier d'une configuration. */
    @PutMapping("/{id}/parametrage")
    public ResponseEntity<ApiResponse<CreditConfigResponseDTO>> modifierParametrage(
            @PathVariable UUID id,
            @Valid @RequestBody CreditParametrageRequestDTO dto) {
        return ResponseEntity.ok(ApiResponse.ok(
                "Paramétrage mis à jour", creditConfigService.modifierParametrage(id, dto)));
    }

    /** Change le statut d'une configuration (activer, suspendre, archiver, etc.). */
    @PatchMapping("/{id}/statut")
    public ResponseEntity<ApiResponse<CreditConfigResponseDTO>> changerStatut(
            @PathVariable UUID id,
            @RequestParam StatutCredit statut) {
        return ResponseEntity.ok(ApiResponse.ok(
                "Statut mis à jour : " + statut, creditConfigService.changerStatut(id, statut)));
    }
}
