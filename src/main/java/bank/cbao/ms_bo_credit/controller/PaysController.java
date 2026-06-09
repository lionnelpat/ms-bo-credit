package bank.cbao.ms_bo_credit.controller;

import bank.cbao.ms_bo_credit.common.response.ApiResponse;
import bank.cbao.ms_bo_credit.dto.request.PaysRequestDTO;
import bank.cbao.ms_bo_credit.dto.response.PaysResponseDTO;
import bank.cbao.ms_bo_credit.service.PaysService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/pays")
@RequiredArgsConstructor
public class PaysController {

    private final PaysService paysService;

    @PostMapping
    public ResponseEntity<ApiResponse<PaysResponseDTO>> creer(
            @Valid @RequestBody PaysRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Pays créé avec succès", paysService.creer(dto)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<PaysResponseDTO>> modifier(
            @PathVariable UUID id,
            @Valid @RequestBody PaysRequestDTO dto) {
        return ResponseEntity.ok(ApiResponse.ok("Pays mis à jour", paysService.modifier(id, dto)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PaysResponseDTO>> trouverParId(@PathVariable UUID id) {
        return ResponseEntity.ok(ApiResponse.ok(paysService.trouverParId(id)));
    }

    @GetMapping("/code/{codePays}")
    public ResponseEntity<ApiResponse<PaysResponseDTO>> trouverParCode(@PathVariable String codePays) {
        return ResponseEntity.ok(ApiResponse.ok(paysService.trouverParCode(codePays)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<PaysResponseDTO>>> rechercher(
            @RequestParam(required = false) String libelle,
            @RequestParam(required = false) Boolean actif,
            @PageableDefault(size = 20, sort = "libelle") Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.ok(paysService.rechercher(libelle, actif, pageable)));
    }

    @PatchMapping("/{id}/statut")
    public ResponseEntity<ApiResponse<PaysResponseDTO>> changerStatut(
            @PathVariable UUID id,
            @RequestParam boolean actif) {
        String msg = actif ? "Pays activé" : "Pays désactivé";
        return ResponseEntity.ok(ApiResponse.ok(msg, paysService.changerStatut(id, actif)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> supprimer(@PathVariable UUID id) {
        paysService.supprimer(id);
        return ResponseEntity.ok(ApiResponse.ok("Pays supprimé", null));
    }
}
