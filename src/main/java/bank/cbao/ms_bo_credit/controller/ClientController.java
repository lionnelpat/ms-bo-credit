package bank.cbao.ms_bo_credit.controller;

import bank.cbao.ms_bo_credit.common.response.ApiResponse;
import bank.cbao.ms_bo_credit.dto.response.ClientVerificationDTO;
import bank.cbao.ms_bo_credit.service.ConventionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Vérification des indices clients (employeurs) dans le core banking (RG3/RG4).
 */
@RestController
@RequestMapping("/api/v1/clients")
@RequiredArgsConstructor
public class ClientController {

    private final ConventionService conventionService;

    /** Vérifie l'existence d'un indice client et retourne le nom de l'employeur. */
    @GetMapping("/{indice}")
    public ResponseEntity<ApiResponse<ClientVerificationDTO>> verifier(@PathVariable String indice) {
        return ResponseEntity.ok(ApiResponse.ok(conventionService.verifierIndiceClient(indice)));
    }
}
