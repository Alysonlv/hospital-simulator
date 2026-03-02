package alv.simulations.hospital.service.treatment.effects;

import alv.simulations.hospital.domain.Drug;
import alv.simulations.hospital.domain.PatientState;
import alv.simulations.hospital.domain.PatientTreatmentState;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import static alv.simulations.hospital.domain.Drug.ANTIBIOTIC;
import static alv.simulations.hospital.domain.Drug.INSULIN;
import static alv.simulations.hospital.domain.PatientState.FEVER;
import static alv.simulations.hospital.domain.PatientState.HEALTHY;
import static alv.simulations.hospital.domain.PatientState.TUBERCULOSIS;

@Component
@Slf4j
public class AntibioticEffect implements DrugEffect {

    @Override
    public PatientState applyEffect(PatientTreatmentState treatmentState) {

        PatientState currentState = treatmentState.getPatientState();

        if (treatmentState.getPatientState() == TUBERCULOSIS) {
            log.debug("Patient was cured of {}", treatmentState.getPatientState());
            currentState = HEALTHY;
        }

        if (currentState == HEALTHY && treatmentState.getAdministeredDrugs().contains(Drug.INSULIN)) {
            log.debug("Healthy patient caught {} after being treated with {} and {}", FEVER, ANTIBIOTIC, INSULIN);
            currentState = FEVER;
        }

        return currentState;
    }
}
