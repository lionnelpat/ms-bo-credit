package bank.cbao.ms_bo_credit.controller;

import bank.cbao.ms_bo_credit.client.SimulateurBackofficeClient;
import bank.cbao.ms_bo_credit.common.response.ApiResponse;
import bank.cbao.ms_bo_credit.domain.enums.PeriodeSimulation;
import bank.cbao.ms_bo_credit.domain.enums.StatutSimulation;
import bank.cbao.ms_bo_credit.dto.backoffice.*;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

/**
 * BFF dashboard back-office : expose au front-bo-credit les données du
 * ms-simulateur-credit (simulations, leads, statistiques, dashboard).
 */
@RestController
@RequestMapping("/api/v1/backoffice")
@RequiredArgsConstructor
public class BackofficeController {

    private final SimulateurBackofficeClient simulateurClient;

    // ── Simulations ──────────────────────────────────────────────────────────

    /** Liste paginée de toutes les simulations (anonymes + leads) avec filtres. */
    @GetMapping("/simulations")
    public ResponseEntity<ApiResponse<PageResponse<SimulationListItemDTO>>> rechercherSimulations(
            @RequestParam(required = false) String codePays,
            @RequestParam(required = false) String produitCode,
            @RequestParam(required = false) StatutSimulation statut,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateDebut,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFin,
            @RequestParam(required = false) Boolean alerteEndettement,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) PeriodeSimulation periode,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        SimulationFiltre filtre = new SimulationFiltre(codePays, produitCode, statut,
                dateDebut, dateFin, alerteEndettement, search, periode, page, size);
        return ResponseEntity.ok(ApiResponse.ok(simulateurClient.rechercherSimulations(filtre)));
    }

    /** Liste paginée des leads uniquement (simulations avec prospect). */
    @GetMapping("/leads")
    public ResponseEntity<ApiResponse<PageResponse<SimulationListItemDTO>>> listerLeads(
            @RequestParam(required = false) String codePays,
            @RequestParam(required = false) String produitCode,
            @RequestParam(required = false) StatutSimulation statut,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateDebut,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFin,
            @RequestParam(required = false) Boolean alerteEndettement,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) PeriodeSimulation periode,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        SimulationFiltre filtre = new SimulationFiltre(codePays, produitCode, statut,
                dateDebut, dateFin, alerteEndettement, search, periode, page, size);
        return ResponseEntity.ok(ApiResponse.ok(simulateurClient.listerLeads(filtre)));
    }

    /** Statistiques agrégées des simulations. */
    @GetMapping("/simulations/stats")
    public ResponseEntity<ApiResponse<StatsSimulationDTO>> getStats(
            @RequestParam(required = false) String codePays) {
        return ResponseEntity.ok(ApiResponse.ok(simulateurClient.getStats(codePays)));
    }

    /** Détail complet d'une simulation. */
    @GetMapping("/simulations/{id}")
    public ResponseEntity<ApiResponse<SimulationDetailDTO>> getDetail(
            @PathVariable Long id,
            @RequestParam(required = false) String codePays) {
        return ResponseEntity.ok(ApiResponse.ok(simulateurClient.getSimulationDetail(id, codePays)));
    }

    // ── Dashboard ────────────────────────────────────────────────────────────

    /** KPIs principaux du tableau de bord. */
    @GetMapping("/dashboard/stats")
    public ResponseEntity<ApiResponse<DashboardStatsDTO>> getDashboardStats(
            @RequestParam(required = false) String codePays,
            @RequestParam(required = false) PeriodeSimulation periode) {
        return ResponseEntity.ok(ApiResponse.ok(simulateurClient.getDashboardStats(codePays, periode)));
    }

    /** Volumétrie hebdomadaire (8 semaines glissantes). */
    @GetMapping("/dashboard/volumetrie")
    public ResponseEntity<ApiResponse<VolumetrieHebdomadaireDTO>> getVolumetrie(
            @RequestParam(required = false) String codePays,
            @RequestParam(required = false) PeriodeSimulation periode) {
        return ResponseEntity.ok(ApiResponse.ok(simulateurClient.getVolumetrie(codePays, periode)));
    }

    /** Performance par zone géographique. */
    @GetMapping("/dashboard/performance-zones")
    public ResponseEntity<ApiResponse<PerformanceZoneDTO>> getPerformanceZones(
            @RequestParam(required = false) String codePays,
            @RequestParam(required = false) PeriodeSimulation periode) {
        return ResponseEntity.ok(ApiResponse.ok(simulateurClient.getPerformanceZones(codePays, periode)));
    }
}
