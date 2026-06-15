package bank.cbao.ms_bo_credit.controller;

import bank.cbao.ms_bo_credit.dto.response.CreditCatalogDTO;
import bank.cbao.ms_bo_credit.dto.response.SynchronisationResultDTO;
import bank.cbao.ms_bo_credit.service.CreditService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CreditController.class)
@AutoConfigureMockMvc(addFilters = false)
@DisplayName("CreditController (catalogue) — tests web")
class CreditControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CreditService creditService;

    @Test
    @DisplayName("POST /api/v1/credits/synchronisation — 200 avec bilan")
    void synchroniser_200() throws Exception {
        when(creditService.synchroniserDepuisAmplitude())
                .thenReturn(new SynchronisationResultDTO(6, 6, 0));

        mockMvc.perform(post("/api/v1/credits/synchronisation"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.nouveaux").value(6))
                .andExpect(jsonPath("$.data.totalRecus").value(6));
    }

    @Test
    @DisplayName("GET /api/v1/credits — 200 liste du catalogue")
    void listerCatalogue_200() throws Exception {
        Page<CreditCatalogDTO> page = new PageImpl<>(List.of(
                new CreditCatalogDTO(UUID.randomUUID(), "CRED_CONSO", "Crédit Consommation")));
        when(creditService.listerCatalogue(isNull(), any())).thenReturn(page);

        mockMvc.perform(get("/api/v1/credits"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.content[0].code").value("CRED_CONSO"))
                .andExpect(jsonPath("$.data.totalElements").value(1));
    }
}
