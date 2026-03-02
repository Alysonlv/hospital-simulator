package alv.simulations.hospital.service.treatment.effects;

import alv.simulations.hospital.domain.Drug;
import alv.simulations.hospital.domain.PatientState;
import alv.simulations.hospital.domain.PatientTreatmentState;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AspirinEffectTest {

    private DrugEffect effect = new AspirinEffect();

    @Test
    void applyEffect_WhenPatientStateIsFever() {
        PatientTreatmentState patientTreatmentState = new PatientTreatmentState(PatientState.FEVER);

        PatientState response = effect.applyEffect(patientTreatmentState);
        assertEquals(PatientState.HEALTHY, response);
    }

    @Test
    void applyEffect_WhenPatientStateIsFeverAndParacetamol() {
        PatientTreatmentState patientTreatmentState = new PatientTreatmentState(PatientState.FEVER);
        patientTreatmentState.getAdministeredDrugs().add(Drug.PARACETAMOL);

        PatientState response = effect.applyEffect(patientTreatmentState);
        assertEquals(PatientState.DEAD, response);
    }

}