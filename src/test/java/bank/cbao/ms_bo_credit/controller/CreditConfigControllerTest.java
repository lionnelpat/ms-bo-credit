package bank.cbao.ms_bo_credit.controller;

import bank.cbao.ms_bo_credit.domain.enums.MethodeCalcul;
import bank.cbao.ms_bo_credit.domain.enums.StatutCredit;
import bank.cbao.ms_bo_credit.dto.response.CreditConfigResponseDTO;
import bank.cbao.ms_bo_credit.dto.response.CreditConfigSummaryDTO;
import bank.cbao.ms_bo_credit.service.CreditConfigService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CreditConfigController.class)
@AutoConfigureMockMvc(addFilters = false)
@DisplayName("CreditConfigController — tests web")
class CreditConfigControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CreditConfigService creditConfigService;

    private CreditConfigResponseDTO detail(UUID id) {
        return new CreditConfigResponseDTO(id, UUID.randomUUID(), "CRED_CONSO", "Crédit Consommation",
                "desc", StatutCredit.ACTIF, MethodeCalcul.AMORTISSEMENT_CONSTANT,
                new BigDecimal("100000"), new BigDecimal("5000000"),
                new BigDecimal("5.0"), new BigDecimal("12.0"), 6, 60, new BigDecimal("8.0"),
                "SN", "Sénégal", UUID.randomUUID(), "TC1", "Type 1",
                LocalDateTime.now(), "system", null, null);
    }

    @Test
    @DisplayName("POST /api/v1/credit-configs — 201 Created")
    void creer_201() throws Exception {
        UUID creditId = UUID.randomUUID();
        String body = """
                { "creditId": "%s", "codePays": "SN", "methodeCalcul": "AMORTISSEMENT_CONSTANT",
                  "montantMin": 100000, "montantMax": 5000000,
                  "tauxMin": 5.0, "tauxMax": 12.0, "dureeMin": 6, "dureeMax": 60, "tauxStandard": 8.0 }
                """.formatted(creditId);
        when(creditConfigService.creer(any())).thenReturn(detail(UUID.randomUUID()));

        mockMvc.perform(post("/api/v1/credit-configs")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.code").value("CRED_CONSO"));
    }

    @Test
    @DisplayName("POST /api/v1/credit-configs — 400 si creditId manquant")
    void creer_400_creditIdManquant() throws Exception {
        mockMvc.perform(post("/api/v1/credit-configs")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"codePays\":\"SN\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false));

        verify(creditConfigService, never()).creer(any());
    }

    @Test
    @DisplayName("GET /api/v1/credit-configs — 200 recherche + filtres")
    void rechercher_200() throws Exception {
        Page<CreditConfigResponseDTO> page = new PageImpl<>(List.of(
                new CreditConfigResponseDTO(UUID.randomUUID(), UUID.randomUUID(), "CRED_CONSO", "Crédit Consommation",
                        "desc", StatutCredit.ACTIF, MethodeCalcul.AMORTISSEMENT_CONSTANT,
                        new BigDecimal("100000"), new BigDecimal("5000000"),
                        new BigDecimal("5.0"), new BigDecimal("12.0"), 6, 60, new BigDecimal("8.0"),
                        "SN", "Sénégal", UUID.randomUUID(), "TC1", "Type 1",
                        LocalDateTime.now(), "system", null, null)));
        when(creditConfigService.rechercher(eq("conso"), eq("SN"), isNull(), eq(StatutCredit.ACTIF), any()))
                .thenReturn(page);

        mockMvc.perform(get("/api/v1/credit-configs")
                        .param("q", "conso")
                        .param("codePays", "SN")
                        .param("statut", "ACTIF"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.content[0].code").value("CRED_CONSO"))
                .andExpect(jsonPath("$.data.totalElements").value(1));
    }

    @Test
    @DisplayName("GET /api/v1/credit-configs/{id} — 200 détail")
    void trouverParId_200() throws Exception {
        UUID id = UUID.randomUUID();
        when(creditConfigService.trouverParId(id)).thenReturn(detail(id));

        mockMvc.perform(get("/api/v1/credit-configs/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.codePays").value("SN"))
                .andExpect(jsonPath("$.data.methodeCalcul").value("AMORTISSEMENT_CONSTANT"));
    }

    @Test
    @DisplayName("PUT /api/v1/credit-configs/{id}/parametrage — 200")
    void modifierParametrage_200() throws Exception {
        UUID id = UUID.randomUUID();
        String body = """
                { "codePays": "SN", "methodeCalcul": "IN_FINE",
                  "montantMin": 100000, "montantMax": 5000000 }
                """;
        when(creditConfigService.modifierParametrage(eq(id), any())).thenReturn(detail(id));

        mockMvc.perform(put("/api/v1/credit-configs/{id}/parametrage", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Paramétrage mis à jour"));
    }

    @Test
    @DisplayName("PATCH /api/v1/credit-configs/{id}/statut — 200")
    void changerStatut_200() throws Exception {
        UUID id = UUID.randomUUID();
        when(creditConfigService.changerStatut(eq(id), eq(StatutCredit.ACTIF))).thenReturn(detail(id));

        mockMvc.perform(patch("/api/v1/credit-configs/{id}/statut", id).param("statut", "ACTIF"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Statut mis à jour : ACTIF"));

        verify(creditConfigService).changerStatut(id, StatutCredit.ACTIF);
    }
}
