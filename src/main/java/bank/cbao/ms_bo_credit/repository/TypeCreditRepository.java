package bank.cbao.ms_bo_credit.repository;

import bank.cbao.ms_bo_credit.domain.entity.TypeCredit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.UUID;

public interface TypeCreditRepository extends JpaRepository<TypeCredit, UUID> {

    boolean existsByCode(String code);

    boolean existsByCodeAndIdNot(String code, UUID id);

    @Query("""
            SELECT tc FROM TypeCredit tc
            JOIN FETCH tc.pays p
            WHERE (CAST(:codePays AS string) IS NULL OR p.codePays = CAST(:codePays AS string))
              AND (CAST(:libelle AS string) IS NULL
                   OR LOWER(tc.libelle) LIKE LOWER(CONCAT('%', CAST(:libelle AS string), '%')))
              AND (:actif IS NULL OR tc.actif = :actif)
              AND tc.deletedAt IS NULL
            """)
    Page<TypeCredit> search(
            @Param("codePays") String codePays,
            @Param("libelle") String libelle,
            @Param("actif") Boolean actif,
            Pageable pageable
    );
}
