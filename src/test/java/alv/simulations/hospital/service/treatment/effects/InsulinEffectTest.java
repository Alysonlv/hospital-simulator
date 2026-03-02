package alv.simulations.hospital.service.treatment.effects;

import alv.simulations.hospital.domain.Drug;
import alv.simulations.hospital.domain.PatientState;
import alv.simulations.hospital.domain.PatientTreatmentState;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class InsulinEffectTest {

    private DrugEffect effect = new InsulinEffect();

    @Test
    void whenPatientStateDiabetic_ShouldReturnSame() {
        PatientTreatmentState patientTreatmentState = new PatientTreatmentState(PatientState.DIABETES);

        PatientState response = effect.applyEffect(patientTreatmentState);
        assertEquals(PatientState.DIABETES, response);
    }

    @Test
    void whenPatientStateHealthy_ShouldReturnSame() {
        PatientTreatmentState patientTreatmentState = new PatientTreatmentState(PatientState.HEALTHY);

        PatientState response = effect.applyEffect(patientTreatmentState);
        assertEquals(PatientState.HEALTHY, response);
    }

    @Test
    void whenPatientStateHealthyAndAntibiotic_ShouldReturnFever() {
        PatientTreatmentState patientTreatmentState = new PatientTreatmentState(PatientState.HEALTHY);
        patientTreatmentState.getAdministeredDrugs().add(Drug.ANTIBIOTIC);

        PatientState response = effect.applyEffect(patientTreatmentState);
        assertEquals(PatientState.FEVER, response);
    }

}