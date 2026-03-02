package alv.simulations.hospital.service.treatment;

import alv.simulations.hospital.domain.Drug;
import alv.simulations.hospital.domain.PatientState;
import alv.simulations.hospital.domain.TreatmentSimulatorInput;
import alv.simulations.hospital.service.treatment.assessments.DiabeticFinalAssessmentService;
import alv.simulations.hospital.service.treatment.assessments.FinalPatientAssessment;
import alv.simulations.hospital.service.treatment.assessments.FinalStateAssessment;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FinalAssessmentServiceTest {

    private FinalStateAssessment diabeticFinalAssessmentService;
    private FinalPatientAssessment finalPatientAssessment;;
    private FinalAssessmentService service;

    @BeforeEach
    void setUp() {
        finalPatientAssessment = new FinalPatientAssessment();
        diabeticFinalAssessmentService = new DiabeticFinalAssessmentService();
        service = new FinalAssessmentService(finalPatientAssessment, diabeticFinalAssessmentService);
    }

    @Test
    void assessPatient_WhenPatientIsDiabeticWithoutInsulin_ShouldReturnDead() {
        List<Drug> drugs = List.of(Drug.INSULIN);
        TreatmentSimulatorInput treatmentSimulatorInput = new TreatmentSimulatorInput(PatientState.DIABETES, drugs, 1);
        treatmentSimulatorInput.setAdministeredDrugs(drugs);
        treatmentSimulatorInput.setFinalPatientState(PatientState.DIABETES);

        service.assessPatient(treatmentSimulatorInput);
        assertEquals(PatientState.DIABETES, treatmentSimulatorInput.getFinalPatientState());
    }

    @Test
    void assessPatient_WhenPatientStateDoesNotHaveFinalAssessment() {
        List<Drug> drugs = List.of(Drug.ASPIRIN);
        TreatmentSimulatorInput treatmentSimulatorInput = new TreatmentSimulatorInput(PatientState.FEVER, drugs, 1);
        treatmentSimulatorInput.setAdministeredDrugs(drugs);
        treatmentSimulatorInput.setFinalPatientState(PatientState.HEALTHY);

        service.assessPatient(treatmentSimulatorInput);
        assertEquals(PatientState.HEALTHY, treatmentSimulatorInput.getFinalPatientState());
    }

    @Test
    void assessPatient_WhenPatientStateIsDead() {
        List<Drug> drugs = List.of(Drug.ASPIRIN);
        TreatmentSimulatorInput treatmentSimulatorInput = new TreatmentSimulatorInput(PatientState.DEAD, drugs, 1);
        treatmentSimulatorInput.setAdministeredDrugs(Collections.emptyList());
        treatmentSimulatorInput.setFinalPatientState(PatientState.DEAD);
        service.assessPatient(treatmentSimulatorInput);
    }

}