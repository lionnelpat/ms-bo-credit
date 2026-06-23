package bank.cbao.ms_bo_credit.service.impl;

import bank.cbao.ms_bo_credit.client.AmplitudeClient;
import bank.cbao.ms_bo_credit.domain.entity.Convention;
import bank.cbao.ms_bo_credit.domain.entity.Credit;
import bank.cbao.ms_bo_credit.domain.entity.CreditConfig;
import bank.cbao.ms_bo_credit.domain.enums.StatutConvention;
import bank.cbao.ms_bo_credit.domain.enums.TypeEmployeur;
import bank.cbao.ms_bo_credit.dto.external.AmplitudeClientDTO;
import bank.cbao.ms_bo_credit.dto.request.ConventionRequestDTO;
import bank.cbao.ms_bo_credit.dto.request.ConventionUpdateRequestDTO;
import bank.cbao.ms_bo_credit.dto.response.ClientVerificationDTO;
import bank.cbao.ms_bo_credit.dto.response.ConventionResponseDTO;
import bank.cbao.ms_bo_credit.exception.ConventionDejaExistanteException;
import bank.cbao.ms_bo_credit.exception.IndiceClientIntrouvableException;
import bank.cbao.ms_bo_credit.exception.ResourceNotFoundException;
import bank.cbao.ms_bo_credit.mapper.ConventionMapper;
import bank.cbao.ms_bo_credit.repository.ConventionRepository;
import bank.cbao.ms_bo_credit.repository.CreditConfigRepository;
import bank.cbao.ms_bo_credit.service.NotificationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("ConventionServiceImpl — tests unitaires")
class ConventionServiceImplTest {

    @Mock private ConventionRepository conventionRepository;
    @Mock private CreditConfigRepository creditConfigRepository;
    @Mock private AmplitudeClient amplitudeClient;
    @Mock private NotificationService notificationService;
    @Mock private ConventionMapper conventionMapper;

    @InjectMocks private ConventionServiceImpl service;

    private UUID creditConfigId;
    private CreditConfig creditConfig;
    private Convention convention;
    private final AmplitudeClientDTO client =
            new AmplitudeClientDTO("EMP001", "SONATEL SA", "Télécommunications");

    @BeforeEach
    void setUp() {
        creditConfigId = UUID.randomUUID();
        Credit credit = Credit.builder().code("CRED_CONSO").libelle("Crédit Consommation").build();
        creditConfig = CreditConfig.builder()
                .id(creditConfigId).credit(credit)
                .tauxStandard(new BigDecimal("8.0")).dureeMin(6).dureeMax(72)
                .build();
        convention = Convention.builder()
                .id(UUID.randomUUID()).indiceClient("EMP001").raisonSociale("SONATEL SA")
                .creditConfig(creditConfig).tauxHt(new BigDecimal("6.0"))
                .statut(StatutConvention.EN_ATTENTE_VALIDATION)
                .build();
    }

    private ConventionRequestDTO request(BigDecimal tauxHt, int dureeMin, int dureeMax, LocalDate debut, LocalDate fin) {
        return new ConventionRequestDTO("EMP001", TypeEmployeur.PRIVE, creditConfigId,
                dureeMin, dureeMax, tauxHt, null, new BigDecimal("5000000"),
                new BigDecimal("50000"), new BigDecimal("33.33"), debut, fin, null);
    }

    @Test
    @DisplayName("verifierIndiceClient — trouvé (raison sociale + secteur)")
    void verifier_trouve() {
        when(amplitudeClient.verifierIndiceClient("EMP001")).thenReturn(Optional.of(client));

        ClientVerificationDTO result = service.verifierIndiceClient("EMP001");

        assertThat(result.existe()).isTrue();
        assertThat(result.raisonSociale()).isEqualTo("SONATEL SA");
        assertThat(result.secteurActivite()).isEqualTo("Télécommunications");
    }

    @Test
    @DisplayName("verifierIndiceClient — introuvable → 404")
    void verifier_introuvable() {
        when(amplitudeClient.verifierIndiceClient("XXX")).thenReturn(Optional.empty());
        assertThatThrownBy(() -> service.verifierIndiceClient("XXX"))
                .isInstanceOf(IndiceClientIntrouvableException.class);
    }

    @Test
    @DisplayName("creerEtSoumettre — succès, statut EN_ATTENTE_VALIDATION + notification")
    void creer_succes() {
        ConventionRequestDTO dto = request(new BigDecimal("6.0"), 12, 60, LocalDate.now().plusDays(1), null);
        when(amplitudeClient.verifierIndiceClient("EMP001")).thenReturn(Optional.of(client));
        when(conventionRepository.existsByIndiceClientAndStatutIn(eq("EMP001"), any())).thenReturn(false);
        when(creditConfigRepository.findById(creditConfigId)).thenReturn(Optional.of(creditConfig));
        when(conventionMapper.toEntity(dto, client, creditConfig)).thenReturn(convention);
        when(conventionRepository.save(convention)).thenReturn(convention);
        when(conventionMapper.toDto(eq(convention), anyBoolean(), any()))
                .thenReturn(mock(ConventionResponseDTO.class));

        service.creerEtSoumettre(dto);

        assertThat(convention.getStatut()).isEqualTo(StatutConvention.EN_ATTENTE_VALIDATION);
        verify(notificationService).notifierSoumissionConvention(convention);
        ArgumentCaptor<Boolean> avertissement = ArgumentCaptor.forClass(Boolean.class);
        verify(conventionMapper).toDto(eq(convention), avertissement.capture(), any());
        assertThat(avertissement.getValue()).isFalse(); // 6.0 <= standard 8.0
    }

    @Test
    @DisplayName("creerEtSoumettre — avertissement non bloquant si taux HT > standard du crédit (RG5)")
    void creer_avertissementTaux() {
        ConventionRequestDTO dto = request(new BigDecimal("9.5"), 12, 60, LocalDate.now().plusDays(1), null);
        when(amplitudeClient.verifierIndiceClient("EMP001")).thenReturn(Optional.of(client));
        when(conventionRepository.existsByIndiceClientAndStatutIn(eq("EMP001"), any())).thenReturn(false);
        when(creditConfigRepository.findById(creditConfigId)).thenReturn(Optional.of(creditConfig));
        when(conventionMapper.toEntity(dto, client, creditConfig)).thenReturn(convention);
        when(conventionRepository.save(convention)).thenReturn(convention);
        when(conventionMapper.toDto(eq(convention), anyBoolean(), any()))
                .thenReturn(mock(ConventionResponseDTO.class));

        service.creerEtSoumettre(dto);

        ArgumentCaptor<Boolean> avertissement = ArgumentCaptor.forClass(Boolean.class);
        verify(conventionMapper).toDto(eq(convention), avertissement.capture(), any());
        assertThat(avertissement.getValue()).isTrue(); // 9.5 > standard 8.0
        verify(conventionRepository).save(convention);
    }

    @Test
    @DisplayName("creerEtSoumettre — indice introuvable → 404 (RG3)")
    void creer_indiceIntrouvable() {
        ConventionRequestDTO dto = request(new BigDecimal("6.0"), 12, 60, LocalDate.now().plusDays(1), null);
        when(amplitudeClient.verifierIndiceClient("EMP001")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.creerEtSoumettre(dto))
                .isInstanceOf(IndiceClientIntrouvableException.class);
        verify(conventionRepository, never()).save(any());
    }

    @Test
    @DisplayName("creerEtSoumettre — convention déjà existante → 409 (RG6)")
    void creer_conventionExistante() {
        ConventionRequestDTO dto = request(new BigDecimal("6.0"), 12, 60, LocalDate.now().plusDays(1), null);
        when(amplitudeClient.verifierIndiceClient("EMP001")).thenReturn(Optional.of(client));
        when(conventionRepository.existsByIndiceClientAndStatutIn(eq("EMP001"), any())).thenReturn(true);

        assertThatThrownBy(() -> service.creerEtSoumettre(dto))
                .isInstanceOf(ConventionDejaExistanteException.class);
        verify(conventionRepository, never()).save(any());
    }

    @Test
    @DisplayName("creerEtSoumettre — crédit configuration introuvable → 404")
    void creer_creditConfigIntrouvable() {
        ConventionRequestDTO dto = request(new BigDecimal("6.0"), 12, 60, LocalDate.now().plusDays(1), null);
        when(amplitudeClient.verifierIndiceClient("EMP001")).thenReturn(Optional.of(client));
        when(conventionRepository.existsByIndiceClientAndStatutIn(eq("EMP001"), any())).thenReturn(false);
        when(creditConfigRepository.findById(creditConfigId)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.creerEtSoumettre(dto))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("configuration");
    }

    @Test
    @DisplayName("creerEtSoumettre — durée max > durée max du crédit → 400")
    void creer_dureeMaxDepasse() {
        ConventionRequestDTO dto = request(new BigDecimal("6.0"), 12, 96, LocalDate.now().plusDays(1), null);
        when(amplitudeClient.verifierIndiceClient("EMP001")).thenReturn(Optional.of(client));
        when(conventionRepository.existsByIndiceClientAndStatutIn(eq("EMP001"), any())).thenReturn(false);
        when(creditConfigRepository.findById(creditConfigId)).thenReturn(Optional.of(creditConfig));

        assertThatThrownBy(() -> service.creerEtSoumettre(dto))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("durée maximum");
    }

    @Test
    @DisplayName("creerEtSoumettre — durée min < durée min du crédit → 400")
    void creer_dureeMinInsuffisante() {
        ConventionRequestDTO dto = request(new BigDecimal("6.0"), 3, 60, LocalDate.now().plusDays(1), null);
        when(amplitudeClient.verifierIndiceClient("EMP001")).thenReturn(Optional.of(client));
        when(conventionRepository.existsByIndiceClientAndStatutIn(eq("EMP001"), any())).thenReturn(false);
        when(creditConfigRepository.findById(creditConfigId)).thenReturn(Optional.of(creditConfig));

        assertThatThrownBy(() -> service.creerEtSoumettre(dto))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("durée minimum");
    }

    @Test
    @DisplayName("creerEtSoumettre — date de début dans le passé → 400 (RG9)")
    void creer_dateDebutPassee() {
        ConventionRequestDTO dto = request(new BigDecimal("6.0"), 12, 60, LocalDate.now().minusDays(1), null);
        when(amplitudeClient.verifierIndiceClient("EMP001")).thenReturn(Optional.of(client));
        when(conventionRepository.existsByIndiceClientAndStatutIn(eq("EMP001"), any())).thenReturn(false);
        when(creditConfigRepository.findById(creditConfigId)).thenReturn(Optional.of(creditConfig));

        assertThatThrownBy(() -> service.creerEtSoumettre(dto))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("passé");
    }

    @Test
    @DisplayName("creerEtSoumettre — date de fin avant la date de début → 400 (RG10)")
    void creer_dateFinAvantDebut() {
        LocalDate debut = LocalDate.now().plusDays(5);
        ConventionRequestDTO dto = request(new BigDecimal("6.0"), 12, 60, debut, debut.minusDays(1));
        when(amplitudeClient.verifierIndiceClient("EMP001")).thenReturn(Optional.of(client));
        when(conventionRepository.existsByIndiceClientAndStatutIn(eq("EMP001"), any())).thenReturn(false);
        when(creditConfigRepository.findById(creditConfigId)).thenReturn(Optional.of(creditConfig));

        assertThatThrownBy(() -> service.creerEtSoumettre(dto))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("postérieure");
    }

    private ConventionUpdateRequestDTO updateRequest(int dureeMin, int dureeMax) {
        return new ConventionUpdateRequestDTO(TypeEmployeur.PUBLIC, creditConfigId,
                dureeMin, dureeMax, new BigDecimal("7.0"), null, new BigDecimal("6000000"),
                new BigDecimal("60000"), new BigDecimal("40.0"), LocalDate.now().plusDays(2), null, "maj");
    }

    @Test
    @DisplayName("modifier — applique les changements et conserve l'employeur")
    void modifier_succes() {
        when(conventionRepository.findById(convention.getId())).thenReturn(Optional.of(convention));
        when(creditConfigRepository.findById(creditConfigId)).thenReturn(Optional.of(creditConfig));
        when(conventionRepository.save(convention)).thenReturn(convention);
        when(conventionMapper.toDto(eq(convention), anyBoolean(), any()))
                .thenReturn(mock(ConventionResponseDTO.class));

        ConventionUpdateRequestDTO dto = updateRequest(12, 60);
        service.modifier(convention.getId(), dto);

        verify(conventionMapper).appliquerModification(convention, dto, creditConfig);
        verify(conventionRepository).save(convention);
    }

    @Test
    @DisplayName("modifier — durée max > durée max du crédit → 400")
    void modifier_dureeInvalide() {
        when(conventionRepository.findById(convention.getId())).thenReturn(Optional.of(convention));
        when(creditConfigRepository.findById(creditConfigId)).thenReturn(Optional.of(creditConfig));

        assertThatThrownBy(() -> service.modifier(convention.getId(), updateRequest(12, 96)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("durée maximum");
    }

    @Test
    @DisplayName("modifier — convention introuvable → 404")
    void modifier_introuvable() {
        UUID id = UUID.randomUUID();
        when(conventionRepository.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.modifier(id, updateRequest(12, 60)))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    @DisplayName("changerStatut — valide la convention (ACTIVE)")
    void changerStatut_valider() {
        when(conventionRepository.findById(convention.getId())).thenReturn(Optional.of(convention));
        when(conventionRepository.save(convention)).thenReturn(convention);
        when(conventionMapper.toDto(convention)).thenReturn(mock(ConventionResponseDTO.class));

        service.changerStatut(convention.getId(), StatutConvention.ACTIVE);

        assertThat(convention.getStatut()).isEqualTo(StatutConvention.ACTIVE);
    }

    @Test
    @DisplayName("supprimer — applique un soft delete")
    void supprimer_softDelete() {
        when(conventionRepository.findById(convention.getId())).thenReturn(Optional.of(convention));
        when(conventionRepository.save(convention)).thenReturn(convention);

        service.supprimer(convention.getId());

        assertThat(convention.getDeletedAt()).isNotNull();
        assertThat(convention.getDeletedBy()).isEqualTo("system");
        verify(conventionRepository).save(convention);
    }
}
