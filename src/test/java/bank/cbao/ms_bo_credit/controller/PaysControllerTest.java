package bank.cbao.ms_bo_credit.controller;

import bank.cbao.ms_bo_credit.dto.request.PaysRequestDTO;
import bank.cbao.ms_bo_credit.dto.response.PaysResponseDTO;
import bank.cbao.ms_bo_credit.exception.CodeDejaExistantException;
import bank.cbao.ms_bo_credit.exception.ResourceNotFoundException;
import bank.cbao.ms_bo_credit.service.PaysService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.json.JsonMapper;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PaysController.class)
@AutoConfigureMockMvc(addFilters = false)
@DisplayName("PaysController — tests web")
class PaysControllerTest {

    @Autowired
    private MockMvc mockMvc;

    private final JsonMapper objectMapper = JsonMapper.builder().build();

    @MockitoBean
    private PaysService paysService;

    private PaysResponseDTO response(UUID id) {
        return new PaysResponseDTO(id, "SN", "Sénégal", "XOF",
                new BigDecimal("18.00"), new BigDecimal("15.00"), true,
                LocalDateTime.now(), "system", null, null);
    }

    @Test
    @DisplayName("POST /api/v1/pays — 201 Created")
    void creer_201() throws Exception {
        UUID id = UUID.randomUUID();
        PaysRequestDTO dto = new PaysRequestDTO("SN", "Sénégal", "XOF",
                new BigDecimal("18.00"), new BigDecimal("15.00"), true);
        when(paysService.creer(any())).thenReturn(response(id));

        mockMvc.perform(post("/api/v1/pays")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.codePays").value("SN"));
    }

    @Test
    @DisplayName("POST /api/v1/pays — 400 si champ obligatoire manquant")
    void creer_400_validation() throws Exception {
        String invalide = "{\"libelle\":\"Test\"}";

        mockMvc.perform(post("/api/v1/pays")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalide))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false));

        verify(paysService, never()).creer(any());
    }

    @Test
    @DisplayName("POST /api/v1/pays — 409 si code déjà existant")
    void creer_409_conflit() throws Exception {
        PaysRequestDTO dto = new PaysRequestDTO("SN", "Sénégal", "XOF",
                new BigDecimal("18.00"), new BigDecimal("15.00"), true);
        when(paysService.creer(any()))
                .thenThrow(new CodeDejaExistantException("Un pays avec le code 'SN' existe déjà"));

        mockMvc.perform(post("/api/v1/pays")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.success").value(false));
    }

    @Test
    @DisplayName("GET /api/v1/pays/{id} — 200")
    void trouverParId_200() throws Exception {
        UUID id = UUID.randomUUID();
        when(paysService.trouverParId(id)).thenReturn(response(id));

        mockMvc.perform(get("/api/v1/pays/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(id.toString()));
    }

    @Test
    @DisplayName("GET /api/v1/pays/{id} — 404 si introuvable")
    void trouverParId_404() throws Exception {
        UUID id = UUID.randomUUID();
        when(paysService.trouverParId(id))
                .thenThrow(new ResourceNotFoundException("Pays introuvable"));

        mockMvc.perform(get("/api/v1/pays/{id}", id))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.success").value(false));
    }

    @Test
    @DisplayName("PATCH /api/v1/pays/{id}/statut — 200 désactivation")
    void changerStatut_200() throws Exception {
        UUID id = UUID.randomUUID();
        when(paysService.changerStatut(eq(id), eq(false))).thenReturn(response(id));

        mockMvc.perform(patch("/api/v1/pays/{id}/statut", id).param("actif", "false"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Pays désactivé"));

        verify(paysService).changerStatut(id, false);
    }

    @Test
    @DisplayName("DELETE /api/v1/pays/{id} — 200")
    void supprimer_200() throws Exception {
        UUID id = UUID.randomUUID();
        doNothing().when(paysService).supprimer(id);

        mockMvc.perform(delete("/api/v1/pays/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));

        verify(paysService).supprimer(id);
    }
}
