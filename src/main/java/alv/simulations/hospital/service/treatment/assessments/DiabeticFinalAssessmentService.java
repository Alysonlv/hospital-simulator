package alv.simulations.hospital.service.treatment.assessments;

import alv.simulations.hospital.domain.Drug;
import alv.simulations.hospital.domain.PatientState;
import alv.simulations.hospital.domain.TreatmentSimulatorInput;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component("diabeticFinalAssessmentService")
@Slf4j
public class DiabeticFinalAssessmentService implements FinalStateAssessment {

    @Override
    public void assessPatient(TreatmentSimulatorInput treatmentSimulatorInput) {
        boolean isPatientDiabetic = treatmentSimulatorInput.getInitialPatientState() == PatientState.DIABETES;

        if (!isPatientDiabetic) {
            return;
        }

        boolean hasPatientReceivedInsulin = treatmentSimulatorInput.getAdministeredDrugs().contains(Drug.INSULIN);

        if (!hasPatientReceivedInsulin) {
            treatmentSimulatorInput.setFinalPatientState(PatientState.DEAD);
            log.info("Patient {} with Initial State {} is now {}. Treated with {}",
                    treatmentSimulatorInput.getPatientId(),
                    treatmentSimulatorInput.getInitialPatientState(),
                    treatmentSimulatorInput.getFinalPatientState(),
                    treatmentSimulatorInput.getAdministeredDrugs());
        }
    }
}
