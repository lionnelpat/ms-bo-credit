package bank.cbao.ms_bo_credit.domain.entity;

import bank.cbao.ms_bo_credit.common.entity.AuditEntity;
import bank.cbao.ms_bo_credit.domain.enums.StatutNotification;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

/**
 * Notification interne back-office.
 * Le destinataire est identifié par un rôle (ex: RESPONSABLE_PLATEFORME).
 */
@Entity
@Table(
        name = "notification",
        indexes = {
                @Index(name = "idx_notif_destinataire", columnList = "destinataire_role, statut")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notification extends AuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(updatable = false, nullable = false)
    private UUID id;

    /** Rôle destinataire (ex: RESPONSABLE_PLATEFORME). */
    @Column(name = "destinataire_role", nullable = false, length = 50)
    private String destinataireRole;

    @Column(name = "sujet", nullable = false, length = 200)
    private String sujet;

    @Column(name = "message", nullable = false, length = 1000)
    private String message;

    /** Type fonctionnel (ex: CONVENTION_SOUMISE). */
    @Column(name = "type", length = 50)
    private String type;

    /** Référence de l'objet concerné (ex: id de la convention). */
    @Column(name = "reference_id")
    private UUID referenceId;

    @Enumerated(EnumType.STRING)
    @Column(name = "statut", nullable = false, length = 20)
    @Builder.Default
    private StatutNotification statut = StatutNotification.NON_LUE;
}
