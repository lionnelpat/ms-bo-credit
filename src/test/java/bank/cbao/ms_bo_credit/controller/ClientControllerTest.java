package bank.cbao.ms_bo_credit.controller;

import bank.cbao.ms_bo_credit.dto.response.ClientVerificationDTO;
import bank.cbao.ms_bo_credit.exception.IndiceClientIntrouvableException;
import bank.cbao.ms_bo_credit.service.ConventionService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ClientController.class)
@AutoConfigureMockMvc(addFilters = false)
@DisplayName("ClientController — tests web")
class ClientControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ConventionService conventionService;

    @Test
    @DisplayName("GET /api/v1/clients/{indice} — 200 si trouvé (RG4)")
    void verifier_200() throws Exception {
        when(conventionService.verifierIndiceClient("EMP001"))
                .thenReturn(new ClientVerificationDTO("EMP001", "SONATEL SA", "Télécommunications", true));

        mockMvc.perform(get("/api/v1/clients/{indice}", "EMP001"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.existe").value(true))
                .andExpect(jsonPath("$.data.raisonSociale").value("SONATEL SA"))
                .andExpect(jsonPath("$.data.secteurActivite").value("Télécommunications"));
    }

    @Test
    @DisplayName("GET /api/v1/clients/{indice} — 404 si introuvable (RG3)")
    void verifier_404() throws Exception {
        when(conventionService.verifierIndiceClient("XXX"))
                .thenThrow(new IndiceClientIntrouvableException("Indice client introuvable"));

        mockMvc.perform(get("/api/v1/clients/{indice}", "XXX"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.success").value(false));
    }
}
