package alv.simulations.hospital.service.treatment.effects;

import alv.simulations.hospital.domain.PatientState;
import alv.simulations.hospital.domain.PatientTreatmentState;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import static alv.simulations.hospital.domain.Drug.ANTIBIOTIC;
import static alv.simulations.hospital.domain.Drug.INSULIN;
import static alv.simulations.hospital.domain.PatientState.DIABETES;
import static alv.simulations.hospital.domain.PatientState.FEVER;
import static alv.simulations.hospital.domain.PatientState.HEALTHY;

@Component
@Slf4j
public class InsulinEffect implements DrugEffect {

    @Override
    public PatientState applyEffect(PatientTreatmentState treatmentState) {
        PatientState currentState = treatmentState.getPatientState();

        if (HEALTHY == currentState && treatmentState.getAdministeredDrugs().contains(ANTIBIOTIC)) {
            log.warn("Heathy patient caught {} after being treated with {} and {}", FEVER, INSULIN, ANTIBIOTIC);
            currentState = FEVER;
        }

        return currentState;
    }
}
