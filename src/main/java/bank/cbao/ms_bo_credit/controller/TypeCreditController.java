package bank.cbao.ms_bo_credit.controller;

import bank.cbao.ms_bo_credit.common.response.ApiResponse;
import bank.cbao.ms_bo_credit.dto.request.TypeCreditRequestDTO;
import bank.cbao.ms_bo_credit.dto.response.TypeCreditResponseDTO;
import bank.cbao.ms_bo_credit.service.TypeCreditService;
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
@RequestMapping("/api/v1/types-credit")
@RequiredArgsConstructor
public class TypeCreditController {

    private final TypeCreditService typeCreditService;

    @PostMapping
    public ResponseEntity<ApiResponse<TypeCreditResponseDTO>> creer(
            @Valid @RequestBody TypeCreditRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Type de crédit créé avec succès", typeCreditService.creer(dto)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<TypeCreditResponseDTO>> modifier(
            @PathVariable UUID id,
            @Valid @RequestBody TypeCreditRequestDTO dto) {
        return ResponseEntity.ok(ApiResponse.ok("Type de crédit mis à jour", typeCreditService.modifier(id, dto)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TypeCreditResponseDTO>> trouverParId(@PathVariable UUID id) {
        return ResponseEntity.ok(ApiResponse.ok(typeCreditService.trouverParId(id)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<TypeCreditResponseDTO>>> rechercher(
            @RequestParam(required = false) String codePays,
            @RequestParam(required = false) String libelle,
            @RequestParam(required = false) Boolean actif,
            @PageableDefault(size = 20, sort = "libelle") Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.ok(
                typeCreditService.rechercher(codePays, libelle, actif, pageable)));
    }

    @PatchMapping("/{id}/statut")
    public ResponseEntity<ApiResponse<TypeCreditResponseDTO>> changerStatut(
            @PathVariable UUID id,
            @RequestParam boolean actif) {
        String msg = actif ? "Type de crédit activé" : "Type de crédit désactivé";
        return ResponseEntity.ok(ApiResponse.ok(msg, typeCreditService.changerStatut(id, actif)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> supprimer(@PathVariable UUID id) {
        typeCreditService.supprimer(id);
        return ResponseEntity.ok(ApiResponse.ok("Type de crédit supprimé", null));
    }
}
