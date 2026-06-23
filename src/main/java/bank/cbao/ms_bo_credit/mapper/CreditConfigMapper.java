package bank.cbao.ms_bo_credit.mapper;

import bank.cbao.ms_bo_credit.domain.entity.Credit;
import bank.cbao.ms_bo_credit.domain.entity.CreditConfig;
import bank.cbao.ms_bo_credit.domain.entity.Pays;
import bank.cbao.ms_bo_credit.domain.entity.TypeCredit;
import bank.cbao.ms_bo_credit.dto.request.CreditParametrageRequestDTO;
import bank.cbao.ms_bo_credit.dto.response.CreditConfigResponseDTO;
import bank.cbao.ms_bo_credit.dto.response.CreditConfigSummaryDTO;
import org.springframework.stereotype.Component;

@Component
public class CreditConfigMapper {

    /** Crée une configuration rattachée à un crédit du catalogue (statut BROUILLON par défaut). */
    public CreditConfig nouvelleConfig(Credit credit) {
        return CreditConfig.builder()
                .credit(credit)
                .build();
    }

    /**
     * Applique le paramétrage à une configuration.
     * Le pays et le type de crédit résolus sont passés en argument (peuvent être null).
     */
    public void appliquerParametrage(CreditConfig config, CreditParametrageRequestDTO dto,
                                     Pays pays, TypeCredit typeCredit) {
        config.setDescription(dto.description());
        config.setMethodeCalcul(dto.methodeCalcul());
        config.setMontantMin(dto.montantMin());
        config.setMontantMax(dto.montantMax());
        config.setTauxMin(dto.tauxMin());
        config.setTauxMax(dto.tauxMax());
        config.setDureeMin(dto.dureeMin());
        config.setDureeMax(dto.dureeMax());
        config.setTauxStandard(dto.tauxStandard());
        if (pays != null) {
            config.setPays(pays);
        }
        if (typeCredit != null) {
            config.setTypeCredit(typeCredit);
        }
    }

    public CreditConfigSummaryDTO toSummary(CreditConfig cc) {
        Credit credit = cc.getCredit();
        return new CreditConfigSummaryDTO(
                cc.getId(),
                credit.getId(),
                credit.getCode(),
                credit.getLibelle(),
                cc.getPays() != null ? cc.getPays().getCodePays() : null,
                cc.getTypeCredit() != null ? cc.getTypeCredit().getCode() : null,
                cc.getStatut()
        );
    }

    public CreditConfigResponseDTO toDto(CreditConfig cc) {
        Credit credit = cc.getCredit();
        Pays pays = cc.getPays();
        TypeCredit type = cc.getTypeCredit();
        return new CreditConfigResponseDTO(
                cc.getId(),
                credit.getId(),
                credit.getCode(),
                credit.getLibelle(),
                cc.getDescription(),
                cc.getStatut(),
                cc.getMethodeCalcul(),
                cc.getMontantMin(),
                cc.getMontantMax(),
                cc.getTauxMin(),
                cc.getTauxMax(),
                cc.getDureeMin(),
                cc.getDureeMax(),
                cc.getTauxStandard(),
                pays != null ? pays.getCodePays() : null,
                pays != null ? pays.getLibelle() : null,
                type != null ? type.getId() : null,
                type != null ? type.getCode() : null,
                type != null ? type.getLibelle() : null,
                cc.getCreatedAt(),
                cc.getCreatedBy(),
                cc.getUpdatedAt(),
                cc.getUpdatedBy()
        );
    }
}
