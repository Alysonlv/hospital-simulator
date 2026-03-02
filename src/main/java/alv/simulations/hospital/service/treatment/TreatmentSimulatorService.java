package alv.simulations.hospital.service.treatment;

import alv.simulations.hospital.domain.Drug;
import alv.simulations.hospital.domain.PatientState;
import alv.simulations.hospital.domain.PatientTreatmentState;
import alv.simulations.hospital.domain.TreatmentSimulatorInput;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class TreatmentSimulatorService {

    private final TreatmentSelector treatmentSelector;
    private final FinalAssessmentService finalAssessmentService;

    public void simulatePatientTreatment(final TreatmentSimulatorInput treatmentSimulatorInput) {
        PatientTreatmentState treatmentState = new PatientTreatmentState(treatmentSimulatorInput.getInitialPatientState());

        if (treatmentSimulatorInput.getInitialPatientState() != PatientState.DEAD) {
            for (Drug drug : treatmentSimulatorInput.getDrugs()) {
                log.debug("Treating patient {} with {}", treatmentSimulatorInput.getPatientId(), drug);
                PatientState stateAfterTreatment = treatmentSelector.getDrugEffect(drug).applyEffect(treatmentState);
                treatmentState.setPatientState(stateAfterTreatment);
                treatmentState.getAdministeredDrugs().add(drug);

                if (stateAfterTreatment == PatientState.DEAD) {
                    log.debug("Patient {} died, stopping treatment after {}", treatmentSimulatorInput.getPatientId(), drug);
                    break;
                }
            }
        }

        treatmentSimulatorInput.setAdministeredDrugs(treatmentState.getAdministeredDrugs());
        treatmentSimulatorInput.setFinalPatientState(treatmentState.getPatientState());

        finalAssessmentService.assessPatient(treatmentSimulatorInput);
    }
}
