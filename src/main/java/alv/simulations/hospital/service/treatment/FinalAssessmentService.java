package alv.simulations.hospital.service.treatment;

import alv.simulations.hospital.domain.PatientState;
import alv.simulations.hospital.domain.TreatmentSimulatorInput;
import alv.simulations.hospital.service.treatment.assessments.FinalPatientAssessment;
import alv.simulations.hospital.service.treatment.assessments.FinalStateAssessment;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class FinalAssessmentService {

    private final FinalPatientAssessment finalPatientAssessment;
    private final Map<PatientState, FinalStateAssessment> assessmentServices;

    public FinalAssessmentService(@Qualifier("finalPatientAssessment") FinalPatientAssessment finalPatientAssessment,
            @Qualifier("diabeticFinalAssessmentService") FinalStateAssessment diabeticFinalAssessmentService) {
        this.finalPatientAssessment = finalPatientAssessment;
        this.assessmentServices = new EnumMap<>(PatientState.class);
        this.assessmentServices.put(PatientState.DIABETES, diabeticFinalAssessmentService);

    }

    public void assessPatient(TreatmentSimulatorInput treatmentSimulatorInput) {
        finalPatientAssessment.assessPatient(treatmentSimulatorInput);

        log.info("Final assessment of patient {}", treatmentSimulatorInput.getPatientId());
        if (PatientState.DIABETES == treatmentSimulatorInput.getFinalPatientState()) {
            assessPatientStateDiabetes(treatmentSimulatorInput);
        }
    }

    private void assessPatientStateDiabetes(TreatmentSimulatorInput treatmentSimulatorInput) {
        log.debug("Final assessment of patient {} has {}", treatmentSimulatorInput.getPatientId(), PatientState.DIABETES);
        FinalStateAssessment assessment = assessmentServices.get(treatmentSimulatorInput.getFinalPatientState());
        assessment.assessPatient(treatmentSimulatorInput);
    }
}
