package bank.cbao.ms_bo_credit.controller;

import bank.cbao.ms_bo_credit.domain.enums.StatutConvention;
import bank.cbao.ms_bo_credit.domain.enums.TypeEmployeur;
import bank.cbao.ms_bo_credit.dto.response.ConventionResponseDTO;
import bank.cbao.ms_bo_credit.dto.response.ConventionSummaryDTO;
import bank.cbao.ms_bo_credit.exception.ConventionDejaExistanteException;
import bank.cbao.ms_bo_credit.exception.IndiceClientIntrouvableException;
import bank.cbao.ms_bo_credit.service.ConventionService;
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
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ConventionController.class)
@AutoConfigureMockMvc(addFilters = false)
@DisplayName("ConventionController — tests web")
class ConventionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ConventionService conventionService;

    private ConventionResponseDTO detail() {
        return new ConventionResponseDTO(UUID.randomUUID(), "EMP001", "SONATEL SA", "Télécommunications",
                TypeEmployeur.PRIVE, UUID.randomUUID(), "CRED_CONSO", "Crédit Consommation",
                new BigDecimal("6.0"), null, new BigDecimal("5000000"), new BigDecimal("50000"),
                new BigDecimal("33.33"), 12, 60, LocalDate.now().plusDays(1), null, null,
                StatutConvention.EN_ATTENTE_VALIDATION, false, null,
                LocalDateTime.now(), "agent", null, null);
    }

    private String bodyValide() {
        return """
                { "indiceClient": "EMP001", "typeEmployeur": "PRIVE", "creditConfigId": "%s",
                  "dureeMin": 12, "dureeMax": 60, "tauxHt": 6.0,
                  "financement": 5000000, "fraisDossier": 50000, "quotite": 33.33,
                  "dateDebutValidite": "%s" }
                """.formatted(UUID.randomUUID(), LocalDate.now().plusDays(1));
    }

    @Test
    @DisplayName("POST /api/v1/conventions — 201 créée et soumise")
    void creer_201() throws Exception {
        when(conventionService.creerEtSoumettre(any())).thenReturn(detail());

        mockMvc.perform(post("/api/v1/conventions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(bodyValide()))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.message").value("Convention créée et soumise pour validation"))
                .andExpect(jsonPath("$.data.statut").value("EN_ATTENTE_VALIDATION"))
                .andExpect(jsonPath("$.data.raisonSociale").value("SONATEL SA"))
                .andExpect(jsonPath("$.data.secteurActivite").value("Télécommunications"));
    }

    @Test
    @DisplayName("POST /api/v1/conventions — 400 si champs obligatoires manquants")
    void creer_400() throws Exception {
        mockMvc.perform(post("/api/v1/conventions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"indiceClient\":\"EMP001\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false));

        verify(conventionService, never()).creerEtSoumettre(any());
    }

    @Test
    @DisplayName("POST /api/v1/conventions — 404 si indice introuvable (RG3)")
    void creer_404() throws Exception {
        when(conventionService.creerEtSoumettre(any()))
                .thenThrow(new IndiceClientIntrouvableException("Indice client introuvable"));

        mockMvc.perform(post("/api/v1/conventions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(bodyValide()))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("POST /api/v1/conventions — 409 si convention déjà existante (RG6)")
    void creer_409() throws Exception {
        when(conventionService.creerEtSoumettre(any()))
                .thenThrow(new ConventionDejaExistanteException("Une convention active existe déjà"));

        mockMvc.perform(post("/api/v1/conventions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(bodyValide()))
                .andExpect(status().isConflict());
    }

    @Test
    @DisplayName("GET /api/v1/conventions — 200 liste + filtres")
    void rechercher_200() throws Exception {
        Page<ConventionSummaryDTO> page = new PageImpl<>(List.of(
                new ConventionSummaryDTO(UUID.randomUUID(), "EMP001", "SONATEL SA",
                        TypeEmployeur.PRIVE, "CRED_CONSO", StatutConvention.EN_ATTENTE_VALIDATION,
                        LocalDate.now(), null)));
        when(conventionService.rechercher(eq("sonatel"), eq(StatutConvention.EN_ATTENTE_VALIDATION),
                isNull(), any())).thenReturn(page);

        mockMvc.perform(get("/api/v1/conventions")
                        .param("q", "sonatel")
                        .param("statut", "EN_ATTENTE_VALIDATION"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.content[0].raisonSociale").value("SONATEL SA"))
                .andExpect(jsonPath("$.data.content[0].creditCode").value("CRED_CONSO"))
                .andExpect(jsonPath("$.data.totalElements").value(1));
    }

    @Test
    @DisplayName("GET /api/v1/conventions/{id} — 200 détail")
    void trouverParId_200() throws Exception {
        UUID id = UUID.randomUUID();
        when(conventionService.trouverParId(id)).thenReturn(detail());

        mockMvc.perform(get("/api/v1/conventions/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.indiceClient").value("EMP001"))
                .andExpect(jsonPath("$.data.typeEmployeur").value("PRIVE"));
    }

    @Test
    @DisplayName("PUT /api/v1/conventions/{id} — 200 modification")
    void modifier_200() throws Exception {
        UUID id = UUID.randomUUID();
        String body = """
                { "typeEmployeur": "PUBLIC", "creditConfigId": "%s",
                  "dureeMin": 12, "dureeMax": 60, "tauxHt": 7.0,
                  "financement": 6000000, "fraisDossier": 60000, "quotite": 40.0,
                  "dateDebutValidite": "%s" }
                """.formatted(UUID.randomUUID(), LocalDate.now().plusDays(2));
        when(conventionService.modifier(eq(id), any())).thenReturn(detail());

        mockMvc.perform(put("/api/v1/conventions/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Convention mise à jour"));
    }

    @Test
    @DisplayName("PATCH /api/v1/conventions/{id}/statut — 200 valider (ACTIVE)")
    void changerStatut_200() throws Exception {
        UUID id = UUID.randomUUID();
        when(conventionService.changerStatut(eq(id), eq(StatutConvention.ACTIVE))).thenReturn(detail());

        mockMvc.perform(patch("/api/v1/conventions/{id}/statut", id).param("statut", "ACTIVE"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Statut mis à jour : ACTIVE"));

        verify(conventionService).changerStatut(id, StatutConvention.ACTIVE);
    }

    @Test
    @DisplayName("DELETE /api/v1/conventions/{id} — 200 soft delete")
    void supprimer_200() throws Exception {
        UUID id = UUID.randomUUID();
        doNothing().when(conventionService).supprimer(id);

        mockMvc.perform(delete("/api/v1/conventions/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Convention supprimée"));

        verify(conventionService).supprimer(id);
    }
}
