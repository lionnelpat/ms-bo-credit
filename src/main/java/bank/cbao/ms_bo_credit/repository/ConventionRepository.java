package bank.cbao.ms_bo_credit.repository;

import bank.cbao.ms_bo_credit.domain.entity.Convention;
import bank.cbao.ms_bo_credit.domain.enums.StatutConvention;
import bank.cbao.ms_bo_credit.domain.enums.TypeEmployeur;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.UUID;

public interface ConventionRepository extends JpaRepository<Convention, UUID> {

    /** RG6 : vérifie l'existence d'une convention non terminale pour cet indice. */
    boolean existsByIndiceClientAndStatutIn(String indiceClient, Collection<StatutConvention> statuts);

    /** Liste paginée + recherche (indice/raison sociale) + filtres (statut, type employeur). */
    @Query("""
            SELECT c FROM Convention c
            JOIN FETCH c.creditConfig cc
            JOIN FETCH cc.credit
            WHERE (CAST(:q AS string) IS NULL
                   OR LOWER(c.indiceClient) LIKE LOWER(CONCAT('%', CAST(:q AS string), '%'))
                   OR LOWER(c.raisonSociale) LIKE LOWER(CONCAT('%', CAST(:q AS string), '%')))
              AND (:statut IS NULL OR c.statut = :statut)
              AND (:typeEmployeur IS NULL OR c.typeEmployeur = :typeEmployeur)
              AND c.deletedAt IS NULL
            """)
    Page<Convention> search(
            @Param("q") String q,
            @Param("statut") StatutConvention statut,
            @Param("typeEmployeur") TypeEmployeur typeEmployeur,
            Pageable pageable
    );
}
