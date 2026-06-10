package bank.cbao.ms_bo_credit.controller;

import bank.cbao.ms_bo_credit.dto.request.TypeCreditRequestDTO;
import bank.cbao.ms_bo_credit.dto.response.TypeCreditResponseDTO;
import bank.cbao.ms_bo_credit.exception.ResourceNotFoundException;
import bank.cbao.ms_bo_credit.service.TypeCreditService;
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
import tools.jackson.databind.json.JsonMapper;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TypeCreditController.class)
@AutoConfigureMockMvc(addFilters = false)
@DisplayName("TypeCreditController — tests web")
class TypeCreditControllerTest {

    @Autowired
    private MockMvc mockMvc;

    private final JsonMapper objectMapper = JsonMapper.builder().build();

    @MockitoBean
    private TypeCreditService typeCreditService;

    private TypeCreditResponseDTO response(UUID id) {
        return new TypeCreditResponseDTO(id, "CRED_CONSO_SN", "SN", "Sénégal",
                "Crédit Conso", null, true,
                new BigDecimal("100000"), new BigDecimal("50000000"), 6, 84,
                new BigDecimal("6.5"), new BigDecimal("10.0"), new BigDecimal("8.0"),
                new BigDecimal("1.17"), LocalDateTime.now(), "system", null, null);
    }

    private TypeCreditRequestDTO requestValide() {
        return new TypeCreditRequestDTO("CRED_CONSO_SN", "SN", "Crédit Conso", null, true,
                new BigDecimal("100000"), new BigDecimal("50000000"), 6, 84,
                new BigDecimal("6.5"), new BigDecimal("10.0"), new BigDecimal("8.0"),
                new BigDecimal("1.17"));
    }

    @Test
    @DisplayName("POST /api/v1/types-credit — 201 Created")
    void creer_201() throws Exception {
        UUID id = UUID.randomUUID();
        when(typeCreditService.creer(any())).thenReturn(response(id));

        mockMvc.perform(post("/api/v1/types-credit")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestValide())))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.code").value("CRED_CONSO_SN"))
                .andExpect(jsonPath("$.data.codePays").value("SN"));
    }

    @Test
    @DisplayName("POST /api/v1/types-credit — 201 sans tauxNominalDefaut ni coefficientTaxe")
    void creer_201_champsOptionnelsAbsents() throws Exception {
        UUID id = UUID.randomUUID();
        String body = """
                {
                  "code": "CRED_TEST_SN", "codePays": "SN", "libelle": "Crédit Test",
                  "montantMin": 100000, "montantMax": 50000000,
                  "dureeMinMois": 6, "dureeMaxMois": 84,
                  "tauxNominalMin": 6.5, "tauxNominalMax": 10.0
                }
                """;
        when(typeCreditService.creer(any())).thenReturn(response(id));

        mockMvc.perform(post("/api/v1/types-credit")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true));

        verify(typeCreditService).creer(any());
    }

    @Test
    @DisplayName("POST /api/v1/types-credit — 400 si champs obligatoires manquants")
    void creer_400_validation() throws Exception {
        String invalide = "{\"code\":\"X\"}";

        mockMvc.perform(post("/api/v1/types-credit")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalide))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false));

        verify(typeCreditService, never()).creer(any());
    }

    @Test
    @DisplayName("GET /api/v1/types-credit — 200 recherche paginée")
    void rechercher_200() throws Exception {
        Page<TypeCreditResponseDTO> page =
                new PageImpl<>(List.of(response(UUID.randomUUID())));
        when(typeCreditService.rechercher(eq("SN"), isNull(), isNull(), any()))
                .thenReturn(page);

        mockMvc.perform(get("/api/v1/types-credit").param("codePays", "SN"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.content[0].code").value("CRED_CONSO_SN"))
                .andExpect(jsonPath("$.data.totalElements").value(1));
    }

    @Test
    @DisplayName("GET /api/v1/types-credit/{id} — 404 si introuvable")
    void trouverParId_404() throws Exception {
        UUID id = UUID.randomUUID();
        when(typeCreditService.trouverParId(id))
                .thenThrow(new ResourceNotFoundException("Type de crédit introuvable"));

        mockMvc.perform(get("/api/v1/types-credit/{id}", id))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("PATCH /api/v1/types-credit/{id}/statut — 200 activation")
    void changerStatut_200() throws Exception {
        UUID id = UUID.randomUUID();
        when(typeCreditService.changerStatut(eq(id), eq(true))).thenReturn(response(id));

        mockMvc.perform(patch("/api/v1/types-credit/{id}/statut", id).param("actif", "true"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Type de crédit activé"));

        verify(typeCreditService).changerStatut(id, true);
    }

    @Test
    @DisplayName("DELETE /api/v1/types-credit/{id} — 200")
    void supprimer_200() throws Exception {
        UUID id = UUID.randomUUID();
        doNothing().when(typeCreditService).supprimer(id);

        mockMvc.perform(delete("/api/v1/types-credit/{id}", id))
                .andExpect(status().isOk());

        verify(typeCreditService).supprimer(id);
    }
}
