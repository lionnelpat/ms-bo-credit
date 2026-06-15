package bank.cbao.ms_bo_credit.domain.entity;

import bank.cbao.ms_bo_credit.common.entity.AuditEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

/**
 * Crédit du catalogue core banking Amplitude.
 * <p>
 * Donnée brute en lecture seule pour le back-office : seuls {@code code} et
 * {@code libelle} proviennent d'Amplitude. Le paramétrage métier est porté
 * par {@link CreditConfig}, qui référence ce crédit source.
 * </p>
 */
@Entity
@Table(
        name = "credit",
        indexes = {
                @Index(name = "idx_credit_code", columnList = "code", unique = true)
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Credit extends AuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(updatable = false, nullable = false)
    private UUID id;

    @Column(name = "code", nullable = false, unique = true, length = 50)
    private String code;

    @Column(name = "libelle", nullable = false, length = 150)
    private String libelle;
}
