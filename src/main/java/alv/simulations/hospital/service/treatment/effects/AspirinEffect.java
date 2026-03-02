package alv.simulations.hospital.service.treatment.effects;

import alv.simulations.hospital.domain.PatientState;
import alv.simulations.hospital.domain.PatientTreatmentState;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import static alv.simulations.hospital.domain.Drug.ASPIRIN;
import static alv.simulations.hospital.domain.Drug.PARACETAMOL;

@Component
@Slf4j
public class AspirinEffect implements DrugEffect {

    @Override
    public PatientState applyEffect(PatientTreatmentState patientTreatmentState) {
        boolean hasParacetamol = patientTreatmentState.getAdministeredDrugs().contains(PARACETAMOL);

        if (hasParacetamol) {
            log.info("Patient has died after being treated with {} and {}", PARACETAMOL, ASPIRIN);
            return PatientState.DEAD;
        }

        PatientState currentState = patientTreatmentState.getPatientState();
        if (currentState == PatientState.FEVER) {
            log.debug("Patient was cured of {} with {}", PatientState.FEVER, ASPIRIN);
            currentState = PatientState.HEALTHY;
        }

        return currentState;
    }
}
