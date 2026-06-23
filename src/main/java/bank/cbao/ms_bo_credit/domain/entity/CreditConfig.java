package bank.cbao.ms_bo_credit.domain.entity;

import bank.cbao.ms_bo_credit.common.entity.AuditEntity;
import bank.cbao.ms_bo_credit.domain.enums.MethodeCalcul;
import bank.cbao.ms_bo_credit.domain.enums.StatutCredit;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * Paramétrage métier d'un crédit du catalogue core banking.
 * <p>
 * Référence un {@link Credit} (source Amplitude) et porte toutes les données
 * configurées dans le back-office : statut, méthode de calcul, montants, taux,
 * durées, ainsi que le pays et le type de crédit. Un crédit du catalogue a au
 * plus une configuration (contrainte d'unicité sur {@code credit_id}).
 * </p>
 */
@Entity
@Table(
        name = "credit_config",
        indexes = {
                @Index(name = "idx_cc_credit", columnList = "credit_id", unique = true),
                @Index(name = "idx_cc_pays_statut", columnList = "code_pays, statut"),
                @Index(name = "idx_cc_type", columnList = "type_credit_id")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreditConfig extends AuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(updatable = false, nullable = false)
    private UUID id;

    /** Crédit source du catalogue core banking. */
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "credit_id", referencedColumnName = "id", nullable = false, unique = true)
    private Credit credit;

    // ===== PARAMÉTRAGE BACK-OFFICE =====

    @Column(name = "description", length = 500)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "statut", nullable = false, length = 20)
    @Builder.Default
    private StatutCredit statut = StatutCredit.BROUILLON;

    @Enumerated(EnumType.STRING)
    @Column(name = "methode_calcul", length = 30)
    private MethodeCalcul methodeCalcul;

    @Column(name = "montant_min", precision = 15, scale = 2)
    private BigDecimal montantMin;

    @Column(name = "montant_max", precision = 15, scale = 2)
    private BigDecimal montantMax;

    @Column(name = "taux_min", precision = 6, scale = 3)
    private BigDecimal tauxMin;

    @Column(name = "taux_max", precision = 6, scale = 3)
    private BigDecimal tauxMax;

    @Column(name = "duree_min")
    private Integer dureeMin;

    @Column(name = "duree_max")
    private Integer dureeMax;

    @Column(name = "taux_standard", precision = 6, scale = 3)
    private BigDecimal tauxStandard;

    // ===== RELATIONS (renseignées au paramétrage) =====

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "code_pays", referencedColumnName = "code_pays")
    private Pays pays;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "type_credit_id", referencedColumnName = "id")
    private TypeCredit typeCredit;
}
