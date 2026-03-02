package alv.simulations.hospital.service.treatment.effects;

import alv.simulations.hospital.domain.Drug;
import alv.simulations.hospital.domain.PatientState;
import alv.simulations.hospital.domain.PatientTreatmentState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ParacetamolEffectTest {

    private DrugEffect paracetamolEffect;

    @BeforeEach
    void setUp() {
        paracetamolEffect = new ParacetamolEffect();
    }

    @Test
    void whenPatientStateFever_ShouldReturnHealthy() {
        PatientTreatmentState patientTreatmentState = new PatientTreatmentState(PatientState.FEVER);

        PatientState state = paracetamolEffect.applyEffect(patientTreatmentState);

        assertEquals(PatientState.HEALTHY, state);
    }

    @Test
    void whenPatientFeverTreatedWithParacetamolAndAspiring_ShouldReturnDead() {
        PatientTreatmentState patientTreatmentState = new PatientTreatmentState(PatientState.FEVER);
        patientTreatmentState.getAdministeredDrugs().add(Drug.ASPIRIN);

        PatientState state = paracetamolEffect.applyEffect(patientTreatmentState);

        assertEquals(PatientState.DEAD, state);
    }

    @Test
    void whenPatientStateTuberculosis_ShouldReturnSame() {
        PatientTreatmentState patientTreatmentState = new PatientTreatmentState(PatientState.TUBERCULOSIS);

        PatientState state = paracetamolEffect.applyEffect(patientTreatmentState);

        assertEquals(PatientState.TUBERCULOSIS, state);
    }

}