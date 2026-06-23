package bank.cbao.ms_bo_credit.controller;

import bank.cbao.ms_bo_credit.common.response.ApiResponse;
import bank.cbao.ms_bo_credit.dto.response.ZoneAvecAgencesDTO;
import bank.cbao.ms_bo_credit.service.ZoneService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Zones géographiques et leurs agences.
 */
@RestController
@RequestMapping("/api/v1/zones")
@RequiredArgsConstructor
public class ZoneController {

    private final ZoneService zoneService;

    /** Retourne chaque zone avec l'ensemble de ses agences (code + nom). */
    @GetMapping
    public ResponseEntity<ApiResponse<List<ZoneAvecAgencesDTO>>> listerZonesAvecAgences() {
        return ResponseEntity.ok(ApiResponse.ok(zoneService.listerZonesAvecAgences()));
    }
}
