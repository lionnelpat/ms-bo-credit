package bank.cbao.ms_bo_credit.repository;

import bank.cbao.ms_bo_credit.domain.entity.CreditConfig;
import bank.cbao.ms_bo_credit.domain.enums.StatutCredit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.UUID;

/**
 * Accès aux configurations de crédit (paramétrage back-office).
 */
public interface CreditConfigRepository extends JpaRepository<CreditConfig, UUID> {

    boolean existsByCreditId(UUID creditId);

    /**
     * Recherche paginée d'une configuration avec :
     *  - recherche plein texte sur le code OU le libellé du crédit source ({@code q})
     *  - filtres par pays, type de crédit et statut
     */
    @Query("""
            SELECT cc FROM CreditConfig cc
            JOIN cc.credit cr
            LEFT JOIN cc.pays p
            LEFT JOIN cc.typeCredit tc
            WHERE (CAST(:q AS string) IS NULL
                   OR LOWER(cr.code) LIKE LOWER(CONCAT('%', CAST(:q AS string), '%'))
                   OR LOWER(cr.libelle) LIKE LOWER(CONCAT('%', CAST(:q AS string), '%')))
              AND (CAST(:codePays AS string) IS NULL OR p.codePays = CAST(:codePays AS string))
              AND (:typeCreditId IS NULL OR tc.id = :typeCreditId)
              AND (:statut IS NULL OR cc.statut = :statut)
              AND cc.deletedAt IS NULL
            """)
    Page<CreditConfig> search(
            @Param("q") String q,
            @Param("codePays") String codePays,
            @Param("typeCreditId") UUID typeCreditId,
            @Param("statut") StatutCredit statut,
            Pageable pageable
    );
}
