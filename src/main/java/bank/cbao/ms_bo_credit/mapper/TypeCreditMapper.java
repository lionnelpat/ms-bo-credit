package bank.cbao.ms_bo_credit.mapper;

import bank.cbao.ms_bo_credit.domain.entity.Pays;
import bank.cbao.ms_bo_credit.domain.entity.TypeCredit;
import bank.cbao.ms_bo_credit.dto.request.TypeCreditRequestDTO;
import bank.cbao.ms_bo_credit.dto.response.TypeCreditResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class TypeCreditMapper {

    public TypeCredit toEntity(TypeCreditRequestDTO dto, Pays pays) {
        return TypeCredit.builder()
                .code(dto.code().toUpperCase().trim())
                .libelle(dto.libelle())
                .description(dto.description())
                .actif(dto.actif() != null ? dto.actif() : true)
                .montantMin(dto.montantMin())
                .montantMax(dto.montantMax())
                .dureeMinMois(dto.dureeMinMois())
                .dureeMaxMois(dto.dureeMaxMois())
                .tauxNominalMin(dto.tauxNominalMin())
                .tauxNominalMax(dto.tauxNominalMax())
                .tauxNominalDefaut(dto.tauxNominalDefaut())
                .coefficientTaxe(dto.coefficientTaxe())
                .pays(pays)
                .build();
    }

    public void updateEntity(TypeCredit tc, TypeCreditRequestDTO dto, Pays pays) {
        tc.setLibelle(dto.libelle());
        tc.setDescription(dto.description());
        tc.setMontantMin(dto.montantMin());
        tc.setMontantMax(dto.montantMax());
        tc.setDureeMinMois(dto.dureeMinMois());
        tc.setDureeMaxMois(dto.dureeMaxMois());
        tc.setTauxNominalMin(dto.tauxNominalMin());
        tc.setTauxNominalMax(dto.tauxNominalMax());
        tc.setTauxNominalDefaut(dto.tauxNominalDefaut());
        tc.setCoefficientTaxe(dto.coefficientTaxe());
        tc.setPays(pays);
        if (dto.actif() != null) {
            tc.setActif(dto.actif());
        }
    }

    public TypeCreditResponseDTO toDto(TypeCredit tc) {
        return new TypeCreditResponseDTO(
                tc.getId(),
                tc.getCode(),
                tc.getPays().getCodePays(),
                tc.getPays().getLibelle(),
                tc.getLibelle(),
                tc.getDescription(),
                tc.getActif(),
                tc.getMontantMin(),
                tc.getMontantMax(),
                tc.getDureeMinMois(),
                tc.getDureeMaxMois(),
                tc.getTauxNominalMin(),
                tc.getTauxNominalMax(),
                tc.getTauxNominalDefaut(),
                tc.getCoefficientTaxe(),
                tc.getCreatedAt(),
                tc.getCreatedBy(),
                tc.getUpdatedAt(),
                tc.getUpdatedBy()
        );
    }
}
