package alv.simulations.hospital.service.treatment.effects;

import alv.simulations.hospital.domain.Drug;
import alv.simulations.hospital.domain.PatientState;
import alv.simulations.hospital.domain.PatientTreatmentState;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import static alv.simulations.hospital.domain.Drug.ASPIRIN;
import static alv.simulations.hospital.domain.Drug.PARACETAMOL;

@Component
@Slf4j
public class ParacetamolEffect implements DrugEffect {

    @Override
    public PatientState applyEffect(PatientTreatmentState treatmentState) {
        boolean hasAspirin = treatmentState.getAdministeredDrugs().contains(Drug.ASPIRIN);

        if (hasAspirin) {
            log.info("Patient has died after being treated with {} and {}", ASPIRIN, PARACETAMOL);
            return PatientState.DEAD;
        }

        PatientState currentState = treatmentState.getPatientState();
        if (currentState == PatientState.FEVER) {
            log.debug("Patient was cured of {} with {}", PatientState.FEVER, PARACETAMOL);
            currentState = PatientState.HEALTHY;
        }

        return currentState;
    }
}
