package bank.cbao.ms_bo_credit.mapper;

import bank.cbao.ms_bo_credit.domain.entity.Convention;
import bank.cbao.ms_bo_credit.domain.entity.CreditConfig;
import bank.cbao.ms_bo_credit.dto.external.AmplitudeClientDTO;
import bank.cbao.ms_bo_credit.dto.request.ConventionRequestDTO;
import bank.cbao.ms_bo_credit.dto.request.ConventionUpdateRequestDTO;
import bank.cbao.ms_bo_credit.dto.response.ConventionResponseDTO;
import bank.cbao.ms_bo_credit.dto.response.ConventionSummaryDTO;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class ConventionMapper {

    /** Quotité par défaut si non saisie. */
    private static final BigDecimal QUOTITE_DEFAUT = new BigDecimal("33.33");

    /**
     * Construit l'entité. La raison sociale et le secteur proviennent du core
     * banking (RG4) ; le crédit configuré est résolu en amont.
     */
    public Convention toEntity(ConventionRequestDTO dto, AmplitudeClientDTO client, CreditConfig creditConfig) {
        return Convention.builder()
                .indiceClient(dto.indiceClient().toUpperCase().trim())
                .raisonSociale(client.raisonSociale())
                .secteurActivite(client.secteurActivite())
                .typeEmployeur(dto.typeEmployeur())
                .creditConfig(creditConfig)
                .tauxHt(dto.tauxHt())
                .apport(dto.apport())
                .financement(dto.financement())
                .fraisDossier(dto.fraisDossier())
                .quotite(dto.quotite() != null ? dto.quotite() : QUOTITE_DEFAUT)
                .dureeMin(dto.dureeMin())
                .dureeMax(dto.dureeMax())
                .dateDebutValidite(dto.dateDebutValidite())
                .dateFinValidite(dto.dateFinValidite())
                .observations(dto.observations())
                .build();
    }

    /**
     * Applique une modification. L'identité employeur (indice, raison sociale,
     * secteur) n'est pas touchée. Le crédit configuré est résolu en amont.
     */
    public void appliquerModification(Convention c, ConventionUpdateRequestDTO dto, CreditConfig creditConfig) {
        c.setTypeEmployeur(dto.typeEmployeur());
        c.setCreditConfig(creditConfig);
        c.setTauxHt(dto.tauxHt());
        c.setApport(dto.apport());
        c.setFinancement(dto.financement());
        c.setFraisDossier(dto.fraisDossier());
        c.setQuotite(dto.quotite() != null ? dto.quotite() : QUOTITE_DEFAUT);
        c.setDureeMin(dto.dureeMin());
        c.setDureeMax(dto.dureeMax());
        c.setDateDebutValidite(dto.dateDebutValidite());
        c.setDateFinValidite(dto.dateFinValidite());
        c.setObservations(dto.observations());
    }

    public ConventionResponseDTO toDto(Convention c, boolean avertissementTaux, String messageAvertissement) {
        CreditConfig cc = c.getCreditConfig();
        return new ConventionResponseDTO(
                c.getId(),
                c.getIndiceClient(),
                c.getRaisonSociale(),
                c.getSecteurActivite(),
                c.getTypeEmployeur(),
                cc != null ? cc.getId() : null,
                cc != null ? cc.getCredit().getCode() : null,
                cc != null ? cc.getCredit().getLibelle() : null,
                c.getTauxHt(),
                c.getApport(),
                c.getFinancement(),
                c.getFraisDossier(),
                c.getQuotite(),
                c.getDureeMin(),
                c.getDureeMax(),
                c.getDateDebutValidite(),
                c.getDateFinValidite(),
                c.getObservations(),
                c.getStatut(),
                avertissementTaux,
                messageAvertissement,
                c.getCreatedAt(),
                c.getCreatedBy(),
                c.getUpdatedAt(),
                c.getUpdatedBy()
        );
    }

    public ConventionResponseDTO toDto(Convention c) {
        return toDto(c, false, null);
    }

    public ConventionSummaryDTO toSummary(Convention c) {
        CreditConfig cc = c.getCreditConfig();
        return new ConventionSummaryDTO(
                c.getId(),
                c.getIndiceClient(),
                c.getRaisonSociale(),
                c.getTypeEmployeur(),
                cc != null ? cc.getCredit().getCode() : null,
                cc != null ? cc.getCredit().getLibelle() : null,
                c.getStatut(),
                c.getDateDebutValidite(),
                c.getDateFinValidite()
        );
    }
}
