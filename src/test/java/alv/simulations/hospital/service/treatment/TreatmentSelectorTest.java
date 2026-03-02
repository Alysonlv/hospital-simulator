package alv.simulations.hospital.service.treatment;


import alv.simulations.hospital.domain.Drug;
import alv.simulations.hospital.exceptions.SimulationException;

import alv.simulations.hospital.service.treatment.effects.AntibioticEffect;
import alv.simulations.hospital.service.treatment.effects.AspirinEffect;
import alv.simulations.hospital.service.treatment.effects.DrugEffect;
import alv.simulations.hospital.service.treatment.effects.InsulinEffect;
import alv.simulations.hospital.service.treatment.effects.ParacetamolEffect;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TreatmentSelectorTest {

    private AntibioticEffect antibioticEffect;
    private AspirinEffect aspirinEffect;
    private InsulinEffect insulinEffect;
    private ParacetamolEffect paracetamolEffect;
    private TreatmentSelector treatmentSelector;

    @BeforeEach
    void setUpService() {
        antibioticEffect = new AntibioticEffect();
        aspirinEffect = new AspirinEffect();
        insulinEffect = new InsulinEffect();
        paracetamolEffect = new ParacetamolEffect();

        treatmentSelector = new TreatmentSelector(antibioticEffect, aspirinEffect, insulinEffect, paracetamolEffect);
    }

    @Test
    void getDrugEffect_Correctly() {
        DrugEffect antibiotic = treatmentSelector.getDrugEffect(Drug.ANTIBIOTIC);
        assertTrue(antibiotic instanceof AntibioticEffect);

        DrugEffect aspirin = treatmentSelector.getDrugEffect(Drug.ASPIRIN);
        assertTrue(aspirin instanceof AspirinEffect);

        DrugEffect insulin = treatmentSelector.getDrugEffect(Drug.INSULIN);
        assertTrue(insulin instanceof InsulinEffect);

        DrugEffect parecetamol = treatmentSelector.getDrugEffect(Drug.PARACETAMOL);
        assertTrue(parecetamol instanceof ParacetamolEffect);
    }

    @Test
    void getDrugEffect_UnknowNullDrug_ShouldThrownException() {
        assertThrows(SimulationException.class, () -> treatmentSelector.getDrugEffect(null));
    }

}