package bank.cbao.ms_bo_credit.domain.entity;

import bank.cbao.ms_bo_credit.common.entity.AuditEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(
        name = "ref_type_credit",
        indexes = {
                @Index(name = "idx_tc_code", columnList = "code", unique = true),
                @Index(name = "idx_tc_pays_actif", columnList = "code_pays, actif")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TypeCredit extends AuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(updatable = false, nullable = false)
    private UUID id;

    @Column(name = "code", nullable = false, unique = true, length = 50)
    private String code;

    @Column(name = "libelle", nullable = false, length = 150)
    private String libelle;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "actif", nullable = false)
    @Builder.Default
    private Boolean actif = true;

    @Column(name = "montant_min", nullable = false, precision = 15, scale = 2)
    private BigDecimal montantMin;

    @Column(name = "montant_max", nullable = false, precision = 15, scale = 2)
    private BigDecimal montantMax;

    @Column(name = "duree_min_mois", nullable = false)
    private Integer dureeMinMois;

    @Column(name = "duree_max_mois", nullable = false)
    private Integer dureeMaxMois;

    @Column(name = "taux_nominal_min", nullable = false, precision = 6, scale = 3)
    private BigDecimal tauxNominalMin;

    @Column(name = "taux_nominal_max", nullable = false, precision = 6, scale = 3)
    private BigDecimal tauxNominalMax;

    @Column(name = "taux_nominal_defaut", nullable = false, precision = 6, scale = 3)
    private BigDecimal tauxNominalDefaut;

    @Column(name = "coefficient_taxe", nullable = false, precision = 6, scale = 3)
    private BigDecimal coefficientTaxe;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "code_pays", referencedColumnName = "code_pays", nullable = false)
    private Pays pays;
}
