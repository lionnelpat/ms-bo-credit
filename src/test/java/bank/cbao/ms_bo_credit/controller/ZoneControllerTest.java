package bank.cbao.ms_bo_credit.controller;

import bank.cbao.ms_bo_credit.dto.response.AgenceDTO;
import bank.cbao.ms_bo_credit.dto.response.ZoneAvecAgencesDTO;
import bank.cbao.ms_bo_credit.service.ZoneService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ZoneController.class)
@AutoConfigureMockMvc(addFilters = false)
@DisplayName("ZoneController — tests web")
class ZoneControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ZoneService zoneService;

    @Test
    @DisplayName("GET /api/v1/zones — 200, chaque zone avec ses agences et leur code")
    void listerZonesAvecAgences_200() throws Exception {
        when(zoneService.listerZonesAvecAgences()).thenReturn(List.of(
                new ZoneAvecAgencesDTO("PLATEAU", 2, List.of(
                        new AgenceDTO("01201", "1201B", "AGENCE VIP SIEGE"),
                        new AgenceDTO("01208", "01208", "CBAO BLAISE DIAGNE"))),
                new ZoneAvecAgencesDTO("MEDINA", 1, List.of(
                        new AgenceDTO("01228", "01228", "CBAO MEDINA")))));

        mockMvc.perform(get("/api/v1/zones"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data[0].zone").value("PLATEAU"))
                .andExpect(jsonPath("$.data[0].nbAgences").value(2))
                .andExpect(jsonPath("$.data[0].agences[0].code").value("01201"))
                .andExpect(jsonPath("$.data[0].agences[0].nom").value("AGENCE VIP SIEGE"))
                .andExpect(jsonPath("$.data[1].zone").value("MEDINA"))
                .andExpect(jsonPath("$.data[1].agences[0].code").value("01228"));
    }
}
