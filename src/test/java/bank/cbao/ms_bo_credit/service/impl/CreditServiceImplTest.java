package bank.cbao.ms_bo_credit.service.impl;

import bank.cbao.ms_bo_credit.client.AmplitudeClient;
import bank.cbao.ms_bo_credit.domain.entity.Credit;
import bank.cbao.ms_bo_credit.dto.external.AmplitudeCreditDTO;
import bank.cbao.ms_bo_credit.dto.response.SynchronisationResultDTO;
import bank.cbao.ms_bo_credit.mapper.CreditMapper;
import bank.cbao.ms_bo_credit.repository.CreditRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("CreditServiceImpl (catalogue) — tests unitaires")
class CreditServiceImplTest {

    @Mock private CreditRepository creditRepository;
    @Mock private AmplitudeClient amplitudeClient;
    @Mock private CreditMapper creditMapper;

    @InjectMocks private CreditServiceImpl creditService;

    private Credit credit;

    @BeforeEach
    void setUp() {
        credit = Credit.builder()
                .id(UUID.randomUUID()).code("CRED_CONSO").libelle("Crédit Consommation")
                .build();
    }

    @Test
    @DisplayName("synchroniser — insère les nouveaux et rafraîchit les existants (upsert)")
    void synchroniser_upsert() {
        when(amplitudeClient.fetchCredits()).thenReturn(List.of(
                new AmplitudeCreditDTO("CRED_CONSO", "Crédit Conso v2"), // existant, libellé changé
                new AmplitudeCreditDTO("CRED_NEW", "Crédit Nouveau")      // nouveau
        ));
        when(creditRepository.findByCode("CRED_CONSO")).thenReturn(Optional.of(credit));
        when(creditRepository.findByCode("CRED_NEW")).thenReturn(Optional.empty());
        when(creditMapper.fromAmplitude(any())).thenReturn(Credit.builder().code("CRED_NEW").build());

        SynchronisationResultDTO result = creditService.synchroniserDepuisAmplitude();

        assertThat(result.totalRecus()).isEqualTo(2);
        assertThat(result.nouveaux()).isEqualTo(1);
        assertThat(result.misAJour()).isEqualTo(1);
        assertThat(credit.getLibelle()).isEqualTo("Crédit Conso v2");
        verify(creditRepository, times(2)).save(any(Credit.class));
    }

    @Test
    @DisplayName("synchroniser — ne ré-enregistre pas un existant inchangé")
    void synchroniser_existantInchange() {
        when(amplitudeClient.fetchCredits()).thenReturn(List.of(
                new AmplitudeCreditDTO("CRED_CONSO", "Crédit Consommation")));
        when(creditRepository.findByCode("CRED_CONSO")).thenReturn(Optional.of(credit));

        SynchronisationResultDTO result = creditService.synchroniserDepuisAmplitude();

        assertThat(result.nouveaux()).isZero();
        assertThat(result.misAJour()).isEqualTo(1);
        verify(creditRepository, never()).save(any());
    }
}
