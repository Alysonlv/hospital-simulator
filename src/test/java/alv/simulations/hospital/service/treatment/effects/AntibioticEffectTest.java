package alv.simulations.hospital.service.treatment.effects;

import alv.simulations.hospital.domain.Drug;
import alv.simulations.hospital.domain.PatientState;
import alv.simulations.hospital.domain.PatientTreatmentState;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AntibioticEffectTest {

    private AntibioticEffect antibioticEffect = new AntibioticEffect();

    @Test
    void applyEffect_WhenPatientStateTuberculosis() {
        PatientTreatmentState patientTreatmentState = new PatientTreatmentState(PatientState.TUBERCULOSIS);

        PatientState patientState = antibioticEffect.applyEffect(patientTreatmentState);
        assertEquals(PatientState.HEALTHY, patientState);
    }

    @Test
    void applyEffect_WhenPatientStateTuberculosisAndExtraInsulin() {
        PatientTreatmentState patientTreatmentState = new PatientTreatmentState(PatientState.TUBERCULOSIS);
        patientTreatmentState.getAdministeredDrugs().add(Drug.INSULIN);

        PatientState patientState = antibioticEffect.applyEffect(patientTreatmentState);
        assertEquals(PatientState.FEVER, patientState);
    }
    
    @Test
    void applyEffect_WhenPatientStateFever() {
        PatientTreatmentState patientTreatmentState = new PatientTreatmentState(PatientState.FEVER);

        PatientState patientState = antibioticEffect.applyEffect(patientTreatmentState);
        assertEquals(PatientState.FEVER, patientState);
    }

}