package bank.cbao.ms_bo_credit.controller;

import bank.cbao.ms_bo_credit.client.SimulateurBackofficeClient;
import bank.cbao.ms_bo_credit.domain.enums.PeriodeSimulation;
import bank.cbao.ms_bo_credit.domain.enums.StatutSimulation;
import bank.cbao.ms_bo_credit.dto.backoffice.*;
import bank.cbao.ms_bo_credit.exception.ResourceNotFoundException;
import bank.cbao.ms_bo_credit.exception.SimulateurIndisponibleException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BackofficeController.class)
@AutoConfigureMockMvc(addFilters = false)
@DisplayName("BackofficeController (BFF dashboard) — tests web")
class BackofficeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private SimulateurBackofficeClient simulateurClient;

    private SimulationListItemDTO item() {
        return new SimulationListItemDTO(42L, "SN", "CRED_IMMO", "Crédit immobilier",
                new BigDecimal("5000000.00"), 120, new BigDecimal("58240.00"),
                new BigDecimal("10.5"), new BigDecimal("10.5"), new BigDecimal("29.12"), false,
                "SOUMISE", "WEB", LocalDateTime.parse("2026-06-15T10:23:00"),
                "Dupont", "Jean", "j.dupont@email.com", "+221771234567",
                "SN_DAKAR_PLATEAU", "Dakar Plateau");
    }

    @Test
    @DisplayName("GET /simulations — 200, clés en snake_case + pagination")
    void rechercherSimulations_200() throws Exception {
        PageResponse<SimulationListItemDTO> page = new PageResponse<>(List.of(item()),
                0, 20, 147, 8, true, false, 1);
        when(simulateurClient.rechercherSimulations(any())).thenReturn(page);

        mockMvc.perform(get("/api/v1/backoffice/simulations").param("codePays", "SN"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.content[0].code_pays").value("SN"))
                .andExpect(jsonPath("$.data.content[0].produit_code").value("CRED_IMMO"))
                .andExpect(jsonPath("$.data.content[0].prospect_nom").value("Dupont"))
                .andExpect(jsonPath("$.data.total_elements").value(147))
                .andExpect(jsonPath("$.data.total_pages").value(8));
    }

    @Test
    @DisplayName("GET /leads — 200")
    void listerLeads_200() throws Exception {
        when(simulateurClient.listerLeads(any())).thenReturn(
                new PageResponse<>(List.of(item()), 0, 20, 1, 1, true, true, 1));

        mockMvc.perform(get("/api/v1/backoffice/leads").param("periode", "SEPT_JOURS"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.content[0].prospect_email").value("j.dupont@email.com"));
    }

    @Test
    @DisplayName("GET /simulations/{id} — 200 détail avec prospect imbriqué (snake_case)")
    void getDetail_200() throws Exception {
        SimulationDetailDTO detail = new SimulationDetailDTO(42L, "SN", "CRED_IMMO", "Crédit immobilier",
                "AMORTISSEMENT_CONSTANT", new BigDecimal("5000000.00"), 120, new BigDecimal("10.5"),
                new BigDecimal("1.17"), new BigDecimal("10.5"), new BigDecimal("58240.00"),
                new BigDecimal("6988800.00"), new BigDecimal("1988800.00"), new BigDecimal("200000.00"),
                new BigDecimal("29.12"), false, "SOUMISE", "WEB", LocalDateTime.parse("2026-06-15T10:23:00"),
                new SimulationDetailDTO.ProspectDetailDTO(7L, "Dupont", "Jean", "j.dupont@email.com",
                        "+221771234567", "SN_DAKAR_PLATEAU", "Dakar Plateau",
                        LocalDateTime.parse("2026-06-15T10:25:00")));
        when(simulateurClient.getSimulationDetail(eq(42L), any())).thenReturn(detail);

        mockMvc.perform(get("/api/v1/backoffice/simulations/{id}", 42))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.methode_calcul").value("AMORTISSEMENT_CONSTANT"))
                .andExpect(jsonPath("$.data.prospect.zone_libelle").value("Dakar Plateau"));
    }

    @Test
    @DisplayName("GET /simulations/{id} — 404 si introuvable")
    void getDetail_404() throws Exception {
        when(simulateurClient.getSimulationDetail(eq(99L), any()))
                .thenThrow(new ResourceNotFoundException("Simulation introuvable : 99"));

        mockMvc.perform(get("/api/v1/backoffice/simulations/{id}", 99))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("GET /simulations/stats — 200")
    void getStats_200() throws Exception {
        when(simulateurClient.getStats(any())).thenReturn(new StatsSimulationDTO("SN", 147, 90, 30, 20, 7, 18,
                new BigDecimal("3200000.00"), new BigDecimal("72.5"), new BigDecimal("31.4"),
                List.of(new StatsSimulationDTO.StatProduitDTO("CRED_IMMO", "Crédit immobilier", 85))));

        mockMvc.perform(get("/api/v1/backoffice/simulations/stats").param("codePays", "SN"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.total").value(147))
                .andExpect(jsonPath("$.data.alertes_endettement").value(18))
                .andExpect(jsonPath("$.data.repartition_par_produit[0].produit_code").value("CRED_IMMO"));
    }

    @Test
    @DisplayName("GET /dashboard/stats — 200 KPIs")
    void getDashboardStats_200() throws Exception {
        when(simulateurClient.getDashboardStats(any(), eq(PeriodeSimulation.TRENTE_JOURS)))
                .thenReturn(new DashboardStatsDTO("SN", "TRENTE_JOURS", 147, 58, 39.5,
                        new BigDecimal("470400000.00"), new BigDecimal("3200000.00"), 12, 8.3));

        mockMvc.perform(get("/api/v1/backoffice/dashboard/stats")
                        .param("codePays", "SN").param("periode", "TRENTE_JOURS"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.total_simulations").value(147))
                .andExpect(jsonPath("$.data.taux_conversion_pct").value(39.5))
                .andExpect(jsonPath("$.data.simulations_en_attente").value(12));
    }

    @Test
    @DisplayName("GET /dashboard/volumetrie — 200")
    void getVolumetrie_200() throws Exception {
        when(simulateurClient.getVolumetrie(any(), any())).thenReturn(new VolumetrieHebdomadaireDTO(
                List.of(new VolumetrieHebdomadaireDTO.SemaineDTO("S-1", 28, 13))));

        mockMvc.perform(get("/api/v1/backoffice/dashboard/volumetrie"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.semaines[0].label").value("S-1"))
                .andExpect(jsonPath("$.data.semaines[0].leads").value(13));
    }

    @Test
    @DisplayName("GET /dashboard/performance-zones — 200")
    void getPerformanceZones_200() throws Exception {
        when(simulateurClient.getPerformanceZones(any(), any())).thenReturn(new PerformanceZoneDTO(
                List.of(new PerformanceZoneDTO.ZoneDTO("SN_THIES", "Thiès", 18,
                        new BigDecimal("2600000.00"), 33.5))));

        mockMvc.perform(get("/api/v1/backoffice/dashboard/performance-zones"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.zones[0].zone_libelle").value("Thiès"))
                .andExpect(jsonPath("$.data.zones[0].taux_conversion_pct").value(33.5));
    }

    @Test
    @DisplayName("GET /simulations — 502 si le simulateur est indisponible")
    void rechercherSimulations_502() throws Exception {
        when(simulateurClient.rechercherSimulations(any()))
                .thenThrow(new SimulateurIndisponibleException("Le service simulateur est indisponible"));

        mockMvc.perform(get("/api/v1/backoffice/simulations"))
                .andExpect(status().isBadGateway())
                .andExpect(jsonPath("$.success").value(false));
    }
}
