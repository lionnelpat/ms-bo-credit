package bank.cbao.ms_bo_credit.repository;

import bank.cbao.ms_bo_credit.domain.entity.Credit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

/**
 * Accès au catalogue de crédits core banking.
 */
public interface CreditRepository extends JpaRepository<Credit, UUID> {

    Optional<Credit> findByCode(String code);

    boolean existsByCode(String code);

    /** Liste paginée du catalogue, avec recherche optionnelle sur code OU libellé. */
    @Query("""
            SELECT c FROM Credit c
            WHERE (CAST(:q AS string) IS NULL
                   OR LOWER(c.code) LIKE LOWER(CONCAT('%', CAST(:q AS string), '%'))
                   OR LOWER(c.libelle) LIKE LOWER(CONCAT('%', CAST(:q AS string), '%')))
              AND c.deletedAt IS NULL
            """)
    Page<Credit> search(@Param("q") String q, Pageable pageable);
}
