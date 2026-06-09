package bank.cbao.ms_bo_credit.domain.entity;

import bank.cbao.ms_bo_credit.common.entity.AuditEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(
        name = "ref_pays",
        indexes = {
                @Index(name = "idx_pays_code", columnList = "code_pays", unique = true),
                @Index(name = "idx_pays_actif", columnList = "actif")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pays extends AuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(updatable = false, nullable = false)
    private UUID id;

    @Column(name = "code_pays", nullable = false, unique = true, length = 3)
    private String codePays;

    @Column(name = "libelle", nullable = false, length = 100)
    private String libelle;

    @Column(name = "devise", nullable = false, length = 10)
    private String devise;

    @Column(name = "taux_tva", nullable = false, precision = 5, scale = 2)
    private BigDecimal tauxTva;

    @Column(name = "taux_usure_max", nullable = false, precision = 5, scale = 2)
    private BigDecimal tauxUsureMax;

    @Column(name = "actif", nullable = false)
    @Builder.Default
    private Boolean actif = true;

    @OneToMany(mappedBy = "pays", fetch = FetchType.LAZY)
    @Builder.Default
    private List<TypeCredit> typesCredit = new ArrayList<>();
}
