package bank.cbao.ms_bo_credit.repository;

import bank.cbao.ms_bo_credit.domain.entity.Pays;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface PaysRepository extends JpaRepository<Pays, UUID> {

    Optional<Pays> findByCodePays(String codePays);

    boolean existsByCodePays(String codePays);

    boolean existsByCodePaysAndIdNot(String codePays, UUID id);

    Page<Pays> findByActif(Boolean actif, Pageable pageable);

    @Query("""
            SELECT p FROM Pays p
            WHERE (CAST(:libelle AS string) IS NULL
                   OR LOWER(p.libelle) LIKE LOWER(CONCAT('%', CAST(:libelle AS string), '%')))
              AND (:actif IS NULL OR p.actif = :actif)
              AND p.deletedAt IS NULL
            """)
    Page<Pays> search(
            @Param("libelle") String libelle,
            @Param("actif") Boolean actif,
            Pageable pageable
    );
}
