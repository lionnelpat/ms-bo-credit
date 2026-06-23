package bank.cbao.ms_bo_credit.service.impl;

import bank.cbao.ms_bo_credit.client.AmplitudeClient;
import bank.cbao.ms_bo_credit.domain.entity.Convention;
import bank.cbao.ms_bo_credit.domain.entity.CreditConfig;
import bank.cbao.ms_bo_credit.domain.enums.StatutConvention;
import bank.cbao.ms_bo_credit.domain.enums.TypeEmployeur;
import bank.cbao.ms_bo_credit.dto.external.AmplitudeClientDTO;
import bank.cbao.ms_bo_credit.dto.request.ConventionRequestDTO;
import bank.cbao.ms_bo_credit.dto.request.ConventionUpdateRequestDTO;
import bank.cbao.ms_bo_credit.dto.response.ClientVerificationDTO;
import bank.cbao.ms_bo_credit.dto.response.ConventionResponseDTO;
import bank.cbao.ms_bo_credit.dto.response.ConventionSummaryDTO;
import bank.cbao.ms_bo_credit.exception.ConventionDejaExistanteException;
import bank.cbao.ms_bo_credit.exception.IndiceClientIntrouvableException;
import bank.cbao.ms_bo_credit.exception.ResourceNotFoundException;
import bank.cbao.ms_bo_credit.mapper.ConventionMapper;
import bank.cbao.ms_bo_credit.repository.ConventionRepository;
import bank.cbao.ms_bo_credit.repository.CreditConfigRepository;
import bank.cbao.ms_bo_credit.service.ConventionService;
import bank.cbao.ms_bo_credit.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ConventionServiceImpl implements ConventionService {

    /** Statuts considérés comme "non terminaux" pour le blocage RG6. */
    private static final Set<StatutConvention> STATUTS_BLOQUANTS = Set.of(
            StatutConvention.EN_ATTENTE_VALIDATION,
            StatutConvention.ACTIVE,
            StatutConvention.SUSPENDUE);

    private final ConventionRepository conventionRepository;
    private final CreditConfigRepository creditConfigRepository;
    private final AmplitudeClient amplitudeClient;
    private final NotificationService notificationService;
    private final ConventionMapper conventionMapper;

    @Override
    public ClientVerificationDTO verifierIndiceClient(String indice) {
        return amplitudeClient.verifierIndiceClient(indice)
                .map(c -> new ClientVerificationDTO(c.indice(), c.raisonSociale(), c.secteurActivite(), true))
                .orElseThrow(() -> new IndiceClientIntrouvableException(
                        "Indice client introuvable : " + indice));
    }

    @Override
    @Transactional
    public ConventionResponseDTO creerEtSoumettre(ConventionRequestDTO dto) {
        String indice = dto.indiceClient().toUpperCase().trim();

        // RG3 / RG4 — vérification de l'indice et récupération raison sociale + secteur
        AmplitudeClientDTO client = amplitudeClient.verifierIndiceClient(indice)
                .orElseThrow(() -> new IndiceClientIntrouvableException("Indice client introuvable"));

        // RG6 — une convention non terminale existe déjà pour cet employeur
        if (conventionRepository.existsByIndiceClientAndStatutIn(indice, STATUTS_BLOQUANTS)) {
            throw new ConventionDejaExistanteException(
                    "Une convention active existe déjà pour cet employeur. "
                            + "Veuillez la modifier plutôt que d'en créer une nouvelle.");
        }

        // Crédit configuré concerné
        CreditConfig creditConfig = creditConfigRepository.findById(dto.creditConfigId())
                .filter(cc -> cc.getDeletedAt() == null)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Crédit (configuration) introuvable : " + dto.creditConfigId()));

        // Cohérence durées (vs bornes du crédit) et dates (RG9/RG10)
        validerDurees(dto.dureeMin(), dto.dureeMax(), creditConfig);
        validerDates(dto);

        // RG5 — avertissement non bloquant si taux HT > taux standard du crédit
        BigDecimal tauxStandard = creditConfig.getTauxStandard();
        boolean avertissementTaux = tauxStandard != null
                && dto.tauxHt().compareTo(tauxStandard) > 0;
        String messageAvertissement = avertissementTaux
                ? "Le taux HT (%s) est supérieur au taux standard (%s) du crédit."
                    .formatted(dto.tauxHt(), tauxStandard)
                : null;

        // RG7 — statut EN_ATTENTE_VALIDATION
        Convention convention = conventionMapper.toEntity(dto, client, creditConfig);
        convention.setStatut(StatutConvention.EN_ATTENTE_VALIDATION);
        Convention saved = conventionRepository.save(convention);
        log.info("Convention {} créée pour '{}' (indice {}) sur le crédit '{}' — statut {}",
                saved.getId(), saved.getRaisonSociale(), saved.getIndiceClient(),
                creditConfig.getCredit().getCode(), saved.getStatut());

        // RG8 — notification au responsable plateforme
        notificationService.notifierSoumissionConvention(saved);

        return conventionMapper.toDto(saved, avertissementTaux, messageAvertissement);
    }

    @Override
    @Transactional
    public ConventionResponseDTO modifier(UUID id, ConventionUpdateRequestDTO dto) {
        Convention convention = trouverEntite(id);

        CreditConfig creditConfig = creditConfigRepository.findById(dto.creditConfigId())
                .filter(cc -> cc.getDeletedAt() == null)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Crédit (configuration) introuvable : " + dto.creditConfigId()));

        validerDurees(dto.dureeMin(), dto.dureeMax(), creditConfig);
        // À la modification, on ne ré-impose pas RG9 (la convention peut déjà avoir démarré),
        // mais la cohérence fin > début reste exigée.
        if (dto.dateFinValidite() != null
                && !dto.dateFinValidite().isAfter(dto.dateDebutValidite())) {
            throw new IllegalArgumentException(
                    "La date de fin de validité doit être postérieure à la date de début");
        }

        conventionMapper.appliquerModification(convention, dto, creditConfig);

        BigDecimal tauxStandard = creditConfig.getTauxStandard();
        boolean avertissementTaux = tauxStandard != null
                && dto.tauxHt().compareTo(tauxStandard) > 0;
        String messageAvertissement = avertissementTaux
                ? "Le taux HT (%s) est supérieur au taux standard (%s) du crédit."
                    .formatted(dto.tauxHt(), tauxStandard)
                : null;

        Convention saved = conventionRepository.save(convention);
        return conventionMapper.toDto(saved, avertissementTaux, messageAvertissement);
    }

    @Override
    @Transactional
    public ConventionResponseDTO changerStatut(UUID id, StatutConvention statut) {
        Convention convention = trouverEntite(id);
        convention.setStatut(statut);
        log.info("Convention {} — statut changé en {}", id, statut);
        return conventionMapper.toDto(conventionRepository.save(convention));
    }

    @Override
    @Transactional
    public void supprimer(UUID id) {
        Convention convention = trouverEntite(id);
        convention.setDeletedAt(LocalDateTime.now());
        convention.setDeletedBy(utilisateurCourant());
        conventionRepository.save(convention);
        log.info("Convention {} supprimée (soft delete)", id);
    }

    @Override
    public ConventionResponseDTO trouverParId(UUID id) {
        return conventionMapper.toDto(trouverEntite(id));
    }

    @Override
    public Page<ConventionSummaryDTO> rechercher(String q, StatutConvention statut,
                                                 TypeEmployeur typeEmployeur, Pageable pageable) {
        return conventionRepository.search(q, statut, typeEmployeur, pageable)
                .map(conventionMapper::toSummary);
    }

    private void validerDurees(int dureeMin, int dureeMax, CreditConfig creditConfig) {
        if (dureeMin > dureeMax) {
            throw new IllegalArgumentException(
                    "La durée minimum doit être inférieure ou égale à la durée maximum");
        }
        // durée max ≤ durée max du crédit (si définie)
        if (creditConfig.getDureeMax() != null && dureeMax > creditConfig.getDureeMax()) {
            throw new IllegalArgumentException(
                    "La durée maximum (%d) dépasse la durée maximum du crédit (%d)"
                            .formatted(dureeMax, creditConfig.getDureeMax()));
        }
        // durée min ≥ durée min du crédit (si définie)
        if (creditConfig.getDureeMin() != null && dureeMin < creditConfig.getDureeMin()) {
            throw new IllegalArgumentException(
                    "La durée minimum (%d) est inférieure à la durée minimum du crédit (%d)"
                            .formatted(dureeMin, creditConfig.getDureeMin()));
        }
    }

    private Convention trouverEntite(UUID id) {
        return conventionRepository.findById(id)
                .filter(c -> c.getDeletedAt() == null)
                .orElseThrow(() -> new ResourceNotFoundException("Convention introuvable : " + id));
    }

    private String utilisateurCourant() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()
                || auth instanceof AnonymousAuthenticationToken) {
            return "system";
        }
        return auth.getName();
    }

    private void validerDates(ConventionRequestDTO dto) {
        // RG9 — la date de début ne peut pas être dans le passé
        if (dto.dateDebutValidite().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "La date de début de validité ne peut pas être dans le passé");
        }
        // RG10 — la date de fin doit être postérieure à la date de début
        if (dto.dateFinValidite() != null
                && !dto.dateFinValidite().isAfter(dto.dateDebutValidite())) {
            throw new IllegalArgumentException(
                    "La date de fin de validité doit être postérieure à la date de début");
        }
    }
}
