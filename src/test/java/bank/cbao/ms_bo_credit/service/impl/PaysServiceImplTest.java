package bank.cbao.ms_bo_credit.service.impl;

import bank.cbao.ms_bo_credit.domain.entity.Pays;
import bank.cbao.ms_bo_credit.dto.request.PaysRequestDTO;
import bank.cbao.ms_bo_credit.dto.response.PaysResponseDTO;
import bank.cbao.ms_bo_credit.exception.CodeDejaExistantException;
import bank.cbao.ms_bo_credit.exception.ResourceNotFoundException;
import bank.cbao.ms_bo_credit.mapper.PaysMapper;
import bank.cbao.ms_bo_credit.repository.PaysRepository;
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
@DisplayName("PaysServiceImpl — tests unitaires")
class PaysServiceImplTest {

    @Mock
    private PaysRepository paysRepository;

    @Mock
    private PaysMapper paysMapper;

    @InjectMocks
    private PaysServiceImpl paysService;

    private UUID id;
    private Pays pays;
    private PaysRequestDTO requestDTO;
    private PaysResponseDTO responseDTO;

    @BeforeEach
    void setUp() {
        id = UUID.randomUUID();
        pays = Pays.builder()
                .id(id)
                .codePays("SN")
                .libelle("Sénégal")
                .devise("XOF")
                .tauxTva(new BigDecimal("18.00"))
                .tauxUsureMax(new BigDecimal("15.00"))
                .actif(true)
                .build();
        requestDTO = new PaysRequestDTO("SN", "Sénégal", "XOF",
                new BigDecimal("18.00"), new BigDecimal("15.00"), true);
        responseDTO = new PaysResponseDTO(id, "SN", "Sénégal", "XOF",
                new BigDecimal("18.00"), new BigDecimal("15.00"), true,
                LocalDateTime.now(), "system", null, null);
    }

    @Test
    @DisplayName("creer — succès quand le code n'existe pas")
    void creer_succes() {
        when(paysRepository.existsByCodePays("SN")).thenReturn(false);
        when(paysMapper.toEntity(requestDTO)).thenReturn(pays);
        when(paysRepository.save(pays)).thenReturn(pays);
        when(paysMapper.toDto(pays)).thenReturn(responseDTO);

        PaysResponseDTO result = paysService.creer(requestDTO);

        assertThat(result).isNotNull();
        assertThat(result.codePays()).isEqualTo("SN");
        verify(paysRepository).save(pays);
    }

    @Test
    @DisplayName("creer — échec si le code pays existe déjà")
    void creer_codeExistant() {
        when(paysRepository.existsByCodePays("SN")).thenReturn(true);

        assertThatThrownBy(() -> paysService.creer(requestDTO))
                .isInstanceOf(CodeDejaExistantException.class)
                .hasMessageContaining("SN");

        verify(paysRepository, never()).save(any());
    }

    @Test
    @DisplayName("modifier — succès")
    void modifier_succes() {
        when(paysRepository.findById(id)).thenReturn(Optional.of(pays));
        when(paysRepository.existsByCodePaysAndIdNot("SN", id)).thenReturn(false);
        when(paysRepository.save(pays)).thenReturn(pays);
        when(paysMapper.toDto(pays)).thenReturn(responseDTO);

        PaysResponseDTO result = paysService.modifier(id, requestDTO);

        assertThat(result.codePays()).isEqualTo("SN");
        verify(paysMapper).updateEntity(pays, requestDTO);
    }

    @Test
    @DisplayName("trouverParId — échec si introuvable")
    void trouverParId_introuvable() {
        when(paysRepository.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> paysService.trouverParId(id))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    @DisplayName("trouverParCode — succès")
    void trouverParCode_succes() {
        when(paysRepository.findByCodePays("SN")).thenReturn(Optional.of(pays));
        when(paysMapper.toDto(pays)).thenReturn(responseDTO);

        PaysResponseDTO result = paysService.trouverParCode("sn");

        assertThat(result.codePays()).isEqualTo("SN");
    }

    @Test
    @DisplayName("changerStatut — désactive le pays")
    void changerStatut_desactive() {
        when(paysRepository.findById(id)).thenReturn(Optional.of(pays));
        when(paysRepository.save(pays)).thenReturn(pays);
        when(paysMapper.toDto(pays)).thenReturn(responseDTO);

        paysService.changerStatut(id, false);

        assertThat(pays.getActif()).isFalse();
        verify(paysRepository).save(pays);
    }

    @Test
    @DisplayName("supprimer — applique un soft delete")
    void supprimer_softDelete() {
        when(paysRepository.findById(id)).thenReturn(Optional.of(pays));
        when(paysRepository.save(any(Pays.class))).thenReturn(pays);

        paysService.supprimer(id);

        ArgumentCaptor<Pays> captor = ArgumentCaptor.forClass(Pays.class);
        verify(paysRepository).save(captor.capture());
        assertThat(captor.getValue().getDeletedAt()).isNotNull();
        assertThat(captor.getValue().getDeletedBy()).isEqualTo("system");
    }

    @Test
    @DisplayName("supprimer — échec si déjà supprimé")
    void supprimer_dejaSupprime() {
        pays.setDeletedAt(LocalDateTime.now());
        when(paysRepository.findById(id)).thenReturn(Optional.of(pays));

        assertThatThrownBy(() -> paysService.supprimer(id))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
