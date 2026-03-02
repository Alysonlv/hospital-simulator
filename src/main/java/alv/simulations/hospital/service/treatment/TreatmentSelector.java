package alv.simulations.hospital.service.treatment;

import alv.simulations.hospital.domain.Drug;
import alv.simulations.hospital.exceptions.SimulationException;
import alv.simulations.hospital.service.treatment.effects.AntibioticEffect;
import alv.simulations.hospital.service.treatment.effects.AspirinEffect;
import alv.simulations.hospital.service.treatment.effects.DrugEffect;
import alv.simulations.hospital.service.treatment.effects.InsulinEffect;
import alv.simulations.hospital.service.treatment.effects.ParacetamolEffect;
import org.springframework.stereotype.Component;

import java.util.EnumMap;
import java.util.Map;

@Component
class TreatmentSelector {


    private final Map<Drug, DrugEffect> drugEffectMap;

    public TreatmentSelector(AntibioticEffect antibioticEffect,
                             AspirinEffect aspirinEffect,
                             InsulinEffect insulinEffect,
                             ParacetamolEffect paracetamolEffect) {
        this.drugEffectMap = new EnumMap<>(Drug.class);

        drugEffectMap.put(Drug.ANTIBIOTIC, antibioticEffect);
        drugEffectMap.put(Drug.ASPIRIN, aspirinEffect);
        drugEffectMap.put(Drug.INSULIN, insulinEffect);
        drugEffectMap.put(Drug.PARACETAMOL, paracetamolEffect);
    }

    public DrugEffect getDrugEffect(Drug drug) {
        if (!drugEffectMap.containsKey(drug)) {
            throw new SimulationException(String.format("Unknown drug used: %s", drug));
        }
        return drugEffectMap.get(drug);
    }
}
