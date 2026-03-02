package alv.simulations.hospital.service.treatment.assessments;

import alv.simulations.hospital.domain.PatientState;
import alv.simulations.hospital.domain.TreatmentSimulatorInput;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component("finalPatientAssessment")
@Slf4j
public class FinalPatientAssessment implements FinalStateAssessment {

    @Override
    public void assessPatient(TreatmentSimulatorInput treatmentSimulatorInput) {
        if (treatmentSimulatorInput.getInitialPatientState() == PatientState.DEAD) {
            log.info("Patient {} has arrived {}. No treatment administered",
                    treatmentSimulatorInput.getPatientId(),
                    treatmentSimulatorInput.getInitialPatientState());
        } else {
            log.warn("Patient {} with Initial State {} is now {}. Treated with {}",
                    treatmentSimulatorInput.getPatientId(),
                    treatmentSimulatorInput.getInitialPatientState(),
                    treatmentSimulatorInput.getFinalPatientState(),
                    treatmentSimulatorInput.getAdministeredDrugs());
        }
    }
}
