package bank.cbao.ms_bo_credit.repository;

import bank.cbao.ms_bo_credit.domain.entity.Zone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface ZoneRepository extends JpaRepository<Zone, UUID> {

    /** Toutes les zones avec leurs agences chargées (ordre alphabétique). */
    @Query("""
            SELECT DISTINCT z FROM Zone z
            LEFT JOIN FETCH z.agences a
            WHERE z.deletedAt IS NULL
            ORDER BY z.libelle
            """)
    List<Zone> findAllAvecAgences();
}
