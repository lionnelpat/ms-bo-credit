package bank.cbao.ms_bo_credit.domain.entity;

import bank.cbao.ms_bo_credit.common.entity.AuditEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

/**
 * Agence CBAO rattachée à une zone.
 * <p>
 * {@code code} est le code métier (colonne "Code") — non unique car partagé
 * par certaines agences (siège). {@code codeSecondaire} (colonne "Second Code")
 * est l'identifiant unique.
 * </p>
 */
@Entity
@Table(
        name = "agence",
        indexes = {
                @Index(name = "idx_agence_code", columnList = "code"),
                @Index(name = "idx_agence_code_secondaire", columnList = "code_secondaire", unique = true),
                @Index(name = "idx_agence_zone", columnList = "zone_id")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Agence extends AuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(updatable = false, nullable = false)
    private UUID id;

    @Column(name = "code", nullable = false, length = 20)
    private String code;

    @Column(name = "code_secondaire", nullable = false, unique = true, length = 20)
    private String codeSecondaire;

    @Column(name = "nom", nullable = false, length = 150)
    private String nom;

    /** Groupe d'agences (colonne "Agency Group", ex: DAKAR, KAOLACK). */
    @Column(name = "agency_group", length = 100)
    private String agencyGroup;

    @Column(name = "actif", nullable = false)
    @Builder.Default
    private Boolean actif = true;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "zone_id", referencedColumnName = "id", nullable = false)
    private Zone zone;
}
