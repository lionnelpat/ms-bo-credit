package bank.cbao.ms_bo_credit.controller;

import bank.cbao.ms_bo_credit.common.response.ApiResponse;
import bank.cbao.ms_bo_credit.dto.response.CreditCatalogDTO;
import bank.cbao.ms_bo_credit.dto.response.SynchronisationResultDTO;
import bank.cbao.ms_bo_credit.service.CreditService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Catalogue de crédits provenant du core banking Amplitude (lecture seule + sync).
 */
@RestController
@RequestMapping("/api/v1/credits")
@RequiredArgsConstructor
public class CreditController {

    private final CreditService creditService;

    /** Importe / synchronise les crédits depuis le core banking Amplitude. */
    @PostMapping("/synchronisation")
    public ResponseEntity<ApiResponse<SynchronisationResultDTO>> synchroniser() {
        SynchronisationResultDTO result = creditService.synchroniserDepuisAmplitude();
        return ResponseEntity.ok(ApiResponse.ok(
                "Synchronisation effectuée : %d nouveaux, %d existants"
                        .formatted(result.nouveaux(), result.misAJour()),
                result));
    }

    /** Liste le catalogue core banking, avec recherche optionnelle (code/libellé). */
    @GetMapping
    public ResponseEntity<ApiResponse<Page<CreditCatalogDTO>>> listerCatalogue(
            @RequestParam(required = false) String q,
            @PageableDefault(size = 20, sort = "code") Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.ok(creditService.listerCatalogue(q, pageable)));
    }
}
