package bank.cbao.ms_bo_credit.service.impl;

import bank.cbao.ms_bo_credit.domain.entity.Credit;
import bank.cbao.ms_bo_credit.domain.entity.CreditConfig;
import bank.cbao.ms_bo_credit.domain.entity.Pays;
import bank.cbao.ms_bo_credit.domain.entity.TypeCredit;
import bank.cbao.ms_bo_credit.domain.enums.StatutCredit;
import bank.cbao.ms_bo_credit.dto.request.CreditConfigRequestDTO;
import bank.cbao.ms_bo_credit.dto.request.CreditParametrageRequestDTO;
import bank.cbao.ms_bo_credit.dto.response.CreditConfigResponseDTO;
import bank.cbao.ms_bo_credit.exception.CodeDejaExistantException;
import bank.cbao.ms_bo_credit.exception.ResourceNotFoundException;
import bank.cbao.ms_bo_credit.mapper.CreditConfigMapper;
import bank.cbao.ms_bo_credit.repository.CreditConfigRepository;
import bank.cbao.ms_bo_credit.repository.CreditRepository;
import bank.cbao.ms_bo_credit.repository.PaysRepository;
import bank.cbao.ms_bo_credit.repository.TypeCreditRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("CreditConfigServiceImpl — tests unitaires")
class CreditConfigServiceImplTest {

    @Mock private CreditConfigRepository creditConfigRepository;
    @Mock private CreditRepository creditRepository;
    @Mock private PaysRepository paysRepository;
    @Mock private TypeCreditRepository typeCreditRepository;
    @Mock private CreditConfigMapper creditConfigMapper;

    @InjectMocks private CreditConfigServiceImpl service;

    private UUID configId;
    private UUID creditId;
    private Credit credit;
    private CreditConfig config;

    @BeforeEach
    void setUp() {
        configId = UUID.randomUUID();
        creditId = UUID.randomUUID();
        credit = Credit.builder().id(creditId).code("CRED_CONSO").libelle("Crédit Consommation").build();
        config = CreditConfig.builder().id(configId).credit(credit).statut(StatutCredit.BROUILLON).build();
    }

    private CreditConfigRequestDTO requestCreation() {
        return new CreditConfigRequestDTO(creditId, "desc", "SN", null, null,
                new BigDecimal("100000"), new BigDecimal("5000000"),
                new BigDecimal("5.0"), new BigDecimal("12.0"), 6, 60, new BigDecimal("8.0"));
    }

    @Test
    @DisplayName("creer — succès : résout le crédit et le pays")
    void creer_succes() {
        Pays pays = Pays.builder().codePays("SN").libelle("Sénégal").build();
        when(creditRepository.findById(creditId)).thenReturn(Optional.of(credit));
        when(creditConfigRepository.existsByCreditId(creditId)).thenReturn(false);
        when(paysRepository.findByCodePays("SN")).thenReturn(Optional.of(pays));
        when(creditConfigMapper.nouvelleConfig(credit)).thenReturn(config);
        when(creditConfigRepository.save(config)).thenReturn(config);
        when(creditConfigMapper.toDto(config)).thenReturn(mock(CreditConfigResponseDTO.class));

        service.creer(requestCreation());

        verify(creditConfigMapper).appliquerParametrage(eq(config), any(), eq(pays), isNull());
        verify(creditConfigRepository).save(config);
    }

    @Test
    @DisplayName("creer — échec si le crédit catalogue est introuvable")
    void creer_creditIntrouvable() {
        when(creditRepository.findById(creditId)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.creer(requestCreation()))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Crédit (catalogue) introuvable");
    }

    @Test
    @DisplayName("creer — échec si une configuration existe déjà pour ce crédit")
    void creer_configDejaExistante() {
        when(creditRepository.findById(creditId)).thenReturn(Optional.of(credit));
        when(creditConfigRepository.existsByCreditId(creditId)).thenReturn(true);

        assertThatThrownBy(() -> service.creer(requestCreation()))
                .isInstanceOf(CodeDejaExistantException.class)
                .hasMessageContaining("existe déjà");

        verify(creditConfigRepository, never()).save(any());
    }

    @Test
    @DisplayName("creer — échec si montantMin >= montantMax")
    void creer_bornesInvalides() {
        CreditConfigRequestDTO dto = new CreditConfigRequestDTO(creditId, null, null, null, null,
                new BigDecimal("5000000"), new BigDecimal("100000"),
                null, null, null, null, null);
        when(creditRepository.findById(creditId)).thenReturn(Optional.of(credit));
        when(creditConfigRepository.existsByCreditId(creditId)).thenReturn(false);

        assertThatThrownBy(() -> service.creer(dto))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("montant minimum");
    }

    @Test
    @DisplayName("modifierParametrage — applique le paramétrage et résout le type")
    void modifierParametrage_succes() {
        TypeCredit type = TypeCredit.builder().id(UUID.randomUUID()).code("TC1").build();
        CreditParametrageRequestDTO dto = new CreditParametrageRequestDTO(
                "desc", null, type.getId(), null,
                null, null, null, null, null, null, null);
        when(creditConfigRepository.findById(configId)).thenReturn(Optional.of(config));
        when(typeCreditRepository.findById(type.getId())).thenReturn(Optional.of(type));
        when(creditConfigRepository.save(config)).thenReturn(config);
        when(creditConfigMapper.toDto(config)).thenReturn(mock(CreditConfigResponseDTO.class));

        service.modifierParametrage(configId, dto);

        verify(creditConfigMapper).appliquerParametrage(eq(config), eq(dto), isNull(), eq(type));
    }

    @Test
    @DisplayName("changerStatut — passe la config à ACTIF")
    void changerStatut_actif() {
        when(creditConfigRepository.findById(configId)).thenReturn(Optional.of(config));
        when(creditConfigRepository.save(config)).thenReturn(config);
        when(creditConfigMapper.toDto(config)).thenReturn(mock(CreditConfigResponseDTO.class));

        service.changerStatut(configId, StatutCredit.ACTIF);

        assertThat(config.getStatut()).isEqualTo(StatutCredit.ACTIF);
    }

    @Test
    @DisplayName("trouverParId — échec si introuvable")
    void trouverParId_introuvable() {
        when(creditConfigRepository.findById(configId)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.trouverParId(configId))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
