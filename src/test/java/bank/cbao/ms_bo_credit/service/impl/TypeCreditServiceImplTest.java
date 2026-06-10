package bank.cbao.ms_bo_credit.service.impl;

import bank.cbao.ms_bo_credit.domain.entity.Pays;
import bank.cbao.ms_bo_credit.domain.entity.TypeCredit;
import bank.cbao.ms_bo_credit.dto.request.TypeCreditRequestDTO;
import bank.cbao.ms_bo_credit.dto.response.TypeCreditResponseDTO;
import bank.cbao.ms_bo_credit.exception.CodeDejaExistantException;
import bank.cbao.ms_bo_credit.exception.ResourceNotFoundException;
import bank.cbao.ms_bo_credit.mapper.TypeCreditMapper;
import bank.cbao.ms_bo_credit.repository.PaysRepository;
import bank.cbao.ms_bo_credit.repository.TypeCreditRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("TypeCreditServiceImpl — tests unitaires")
class TypeCreditServiceImplTest {

    @Mock
    private TypeCreditRepository typeCreditRepository;

    @Mock
    private PaysRepository paysRepository;

    @Mock
    private TypeCreditMapper typeCreditMapper;

    @InjectMocks
    private TypeCreditServiceImpl typeCreditService;

    private UUID id;
    private Pays pays;
    private TypeCredit typeCredit;
    private TypeCreditResponseDTO responseDTO;

    @BeforeEach
    void setUp() {
        id = UUID.randomUUID();
        pays = Pays.builder().id(UUID.randomUUID()).codePays("SN").libelle("Sénégal").build();
        typeCredit = TypeCredit.builder()
                .id(id).code("CRED_CONSO_SN").libelle("Crédit Conso").actif(true)
                .montantMin(new BigDecimal("100000")).montantMax(new BigDecimal("50000000"))
                .dureeMinMois(6).dureeMaxMois(84)
                .tauxNominalMin(new BigDecimal("6.5")).tauxNominalMax(new BigDecimal("10.0"))
                .tauxNominalDefaut(new BigDecimal("8.0")).coefficientTaxe(new BigDecimal("1.17"))
                .pays(pays)
                .build();
        responseDTO = new TypeCreditResponseDTO(id, "CRED_CONSO_SN", "SN", "Sénégal",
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
    @DisplayName("creer — succès")
    void creer_succes() {
        TypeCreditRequestDTO dto = requestValide();
        when(typeCreditRepository.existsByCode("CRED_CONSO_SN")).thenReturn(false);
        when(paysRepository.findByCodePays("SN")).thenReturn(Optional.of(pays));
        when(typeCreditMapper.toEntity(dto, pays)).thenReturn(typeCredit);
        when(typeCreditRepository.save(typeCredit)).thenReturn(typeCredit);
        when(typeCreditMapper.toDto(typeCredit)).thenReturn(responseDTO);

        TypeCreditResponseDTO result = typeCreditService.creer(dto);

        assertThat(result.code()).isEqualTo("CRED_CONSO_SN");
        verify(typeCreditRepository).save(typeCredit);
    }

    @Test
    @DisplayName("creer — succès sans tauxNominalDefaut ni coefficientTaxe (champs optionnels)")
    void creer_sansTauxDefautNiCoefficient() {
        TypeCreditRequestDTO dto = new TypeCreditRequestDTO("CRED_CONSO_SN", "SN", "Crédit Conso", null, true,
                new BigDecimal("100000"), new BigDecimal("50000000"), 6, 84,
                new BigDecimal("6.5"), new BigDecimal("10.0"), null, null);
        when(typeCreditRepository.existsByCode("CRED_CONSO_SN")).thenReturn(false);
        when(paysRepository.findByCodePays("SN")).thenReturn(Optional.of(pays));
        when(typeCreditMapper.toEntity(dto, pays)).thenReturn(typeCredit);
        when(typeCreditRepository.save(typeCredit)).thenReturn(typeCredit);
        when(typeCreditMapper.toDto(typeCredit)).thenReturn(responseDTO);

        TypeCreditResponseDTO result = typeCreditService.creer(dto);

        assertThat(result).isNotNull();
        verify(typeCreditRepository).save(typeCredit);
    }

    @Test
    @DisplayName("creer — échec si le code existe déjà")
    void creer_codeExistant() {
        when(typeCreditRepository.existsByCode("CRED_CONSO_SN")).thenReturn(true);

        assertThatThrownBy(() -> typeCreditService.creer(requestValide()))
                .isInstanceOf(CodeDejaExistantException.class);

        verify(typeCreditRepository, never()).save(any());
    }

    @Test
    @DisplayName("creer — échec si le pays est introuvable")
    void creer_paysIntrouvable() {
        when(typeCreditRepository.existsByCode("CRED_CONSO_SN")).thenReturn(false);
        when(paysRepository.findByCodePays("SN")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> typeCreditService.creer(requestValide()))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Pays introuvable");
    }

    @Test
    @DisplayName("creer — échec si montantMin >= montantMax")
    void creer_montantInvalide() {
        TypeCreditRequestDTO dto = new TypeCreditRequestDTO("X", "SN", "Lib", null, true,
                new BigDecimal("5000000"), new BigDecimal("100000"), 6, 84,
                new BigDecimal("6.5"), new BigDecimal("10.0"), new BigDecimal("8.0"),
                new BigDecimal("1.17"));
        when(typeCreditRepository.existsByCode("X")).thenReturn(false);

        assertThatThrownBy(() -> typeCreditService.creer(dto))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("montant minimum");
    }

    @Test
    @DisplayName("creer — échec si tauxDefaut hors bornes")
    void creer_tauxDefautHorsBornes() {
        TypeCreditRequestDTO dto = new TypeCreditRequestDTO("X", "SN", "Lib", null, true,
                new BigDecimal("100000"), new BigDecimal("50000000"), 6, 84,
                new BigDecimal("6.5"), new BigDecimal("10.0"), new BigDecimal("12.0"),
                new BigDecimal("1.17"));
        when(typeCreditRepository.existsByCode("X")).thenReturn(false);

        assertThatThrownBy(() -> typeCreditService.creer(dto))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("par défaut");
    }

    @Test
    @DisplayName("changerStatut — désactive")
    void changerStatut_desactive() {
        when(typeCreditRepository.findById(id)).thenReturn(Optional.of(typeCredit));
        when(typeCreditRepository.save(typeCredit)).thenReturn(typeCredit);
        when(typeCreditMapper.toDto(typeCredit)).thenReturn(responseDTO);

        typeCreditService.changerStatut(id, false);

        assertThat(typeCredit.getActif()).isFalse();
    }

    @Test
    @DisplayName("supprimer — applique un soft delete")
    void supprimer_softDelete() {
        when(typeCreditRepository.findById(id)).thenReturn(Optional.of(typeCredit));
        when(typeCreditRepository.save(any(TypeCredit.class))).thenReturn(typeCredit);

        typeCreditService.supprimer(id);

        ArgumentCaptor<TypeCredit> captor = ArgumentCaptor.forClass(TypeCredit.class);
        verify(typeCreditRepository).save(captor.capture());
        assertThat(captor.getValue().getDeletedAt()).isNotNull();
    }

    @Test
    @DisplayName("trouverParId — échec si introuvable")
    void trouverParId_introuvable() {
        when(typeCreditRepository.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> typeCreditService.trouverParId(id))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
