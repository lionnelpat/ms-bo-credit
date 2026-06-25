package bank.cbao.ms_bo_credit.domain.entity;

import bank.cbao.ms_bo_credit.common.entity.AuditEntity;
import bank.cbao.ms_bo_credit.domain.enums.StatutConvention;
import bank.cbao.ms_bo_credit.domain.enums.TypeEmployeur;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Convention employeur : conditions préférentielles accordées au personnel
 * d'un employeur identifié par son indice client (core banking).
 * <p>
 * La raison sociale et le secteur d'activité proviennent du core banking (RG4).
 * La convention porte sur un crédit configuré ({@link CreditConfig}) et reprend
 * ses bornes de durée comme limites. À la création, elle est en attente de
 * validation (RG7).
 * </p>
 */
@Entity
@Table(
        name = "convention",
        indexes = {
                @Index(name = "idx_conv_indice", columnList = "indice_client"),
                @Index(name = "idx_conv_statut", columnList = "statut"),
                @Index(name = "idx_conv_credit_config", columnList = "credit_config_id")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Convention extends AuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(updatable = false, nullable = false)
    private UUID id;

    // ===== EMPLOYEUR (source : core banking) =====

    @Column(name = "indice_client", nullable = false, length = 50)
    private String indiceClient;

    /** Raison sociale, source de vérité = core banking (non modifiable). */
    @Column(name = "raison_sociale", nullable = false, length = 200)
    private String raisonSociale;

    /** Secteur d'activité, source = core banking. */
    @Column(name = "secteur_activite", length = 150)
    private String secteurActivite;

    @Enumerated(EnumType.STRING)
    @Column(name = "type_employeur", nullable = false, length = 20)
    private TypeEmployeur typeEmployeur;

    // ===== CRÉDIT CONCERNÉ =====

    /** Crédit configuré sur lequel porte la convention. */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "credit_config_id", referencedColumnName = "id", nullable = false)
    private CreditConfig creditConfig;

    // ===== CONDITIONS FINANCIÈRES =====

    /** Taux HT en pourcentage. */
    @Column(name = "taux_ht", nullable = false, precision = 6, scale = 3)
    private BigDecimal tauxHt;

    /** Apport en pourcentage (optionnel). */
    @Column(name = "apport", precision = 5, scale = 2)
    private BigDecimal apport;

    /** Montant du financement (en valeur). */
    @Column(name = "financement", nullable = false, precision = 15, scale = 2)
    private BigDecimal financement;

    /** Frais de dossier en pourcentage. */
    @Column(name = "frais_dossier", nullable = false, precision = 5, scale = 2)
    private BigDecimal fraisDossier;

    /** Quotité applicable en pourcentage (valeur saisie, défaut 33.33). */
    @Column(name = "quotite", nullable = false, precision = 5, scale = 2)
    private BigDecimal quotite;

    /** Durée minimum en mois (≥ durée min du crédit). */
    @Column(name = "duree_min", nullable = false)
    private Integer dureeMin;

    /** Durée maximum en mois (≤ durée max du crédit). */
    @Column(name = "duree_max", nullable = false)
    private Integer dureeMax;

    // ===== VALIDITÉ =====

    @Column(name = "date_debut_validite", nullable = false)
    private LocalDate dateDebutValidite;

    /** Date de fin optionnelle. Null = convention sans limite de durée (RG2). */
    @Column(name = "date_fin_validite")
    private LocalDate dateFinValidite;

    @Column(name = "observations", length = 1000)
    private String observations;

    // ===== STATUT (cycle de vie) =====

    @Enumerated(EnumType.STRING)
    @Column(name = "statut", nullable = false, length = 30)
    @Builder.Default
    private StatutConvention statut = StatutConvention.EN_ATTENTE_VALIDATION;
}
