package alv.simulations.hospital.service.treatment.assessments;

import alv.simulations.hospital.domain.Drug;
import alv.simulations.hospital.domain.PatientState;
import alv.simulations.hospital.domain.TreatmentSimulatorInput;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DiabeticFinalAssessmentServiceTest {

    private FinalStateAssessment service;

    @BeforeEach
    void setUp() {
        service = new DiabeticFinalAssessmentService();
    }

    @Test
    void assessPatient_WhenDiabeticAndReceivedInsulin_ShouldHaveFinalStateDiabetic() {
        List<Drug> drugs = List.of(Drug.INSULIN);
        TreatmentSimulatorInput treatmentSimulatorInput = new TreatmentSimulatorInput(PatientState.DIABETES, drugs, 1);
        treatmentSimulatorInput.setAdministeredDrugs(drugs);
        treatmentSimulatorInput.setFinalPatientState(PatientState.DIABETES);

        service.assessPatient(treatmentSimulatorInput);

        assertEquals(PatientState.DIABETES, treatmentSimulatorInput.getFinalPatientState());
    }

    @Test
    void assessPatient_WhenDiabeticAndReceivedInsulinAndAspirin_ShouldHaveFinalStateDiabetic() {
        List<Drug> drugs = List.of(Drug.ASPIRIN, Drug.INSULIN);
        TreatmentSimulatorInput treatmentSimulatorInput = new TreatmentSimulatorInput(PatientState.DIABETES, drugs, 1);
        treatmentSimulatorInput.setAdministeredDrugs(drugs);
        treatmentSimulatorInput.setFinalPatientState(PatientState.DIABETES);

        service.assessPatient(treatmentSimulatorInput);

        assertEquals(PatientState.DIABETES, treatmentSimulatorInput.getFinalPatientState());
    }

    @Test
    void assessPatient_WhenDiabeticAndReceivedAspirin_ShouldHaveFinalStateDead() {
        List<Drug> drugs = List.of(Drug.ASPIRIN);
        TreatmentSimulatorInput treatmentSimulatorInput = new TreatmentSimulatorInput(PatientState.DIABETES, drugs, 1);
        treatmentSimulatorInput.setAdministeredDrugs(drugs);
        treatmentSimulatorInput.setFinalPatientState(PatientState.DIABETES);

        service.assessPatient(treatmentSimulatorInput);

        assertEquals(PatientState.DEAD, treatmentSimulatorInput.getFinalPatientState());
    }

    /*
     * This case should not occur. The FinalAssessmentService should send just Diabetic patients
     */
    @Test
    void whenPatientStateNotDiabetic_ShouldReturnSameState() {
        List<Drug> drugs = List.of(Drug.INSULIN);
        TreatmentSimulatorInput treatmentSimulatorInput = new TreatmentSimulatorInput(PatientState.HEALTHY, drugs, 1);
        treatmentSimulatorInput.setAdministeredDrugs(drugs);
        treatmentSimulatorInput.setFinalPatientState(PatientState.HEALTHY);

        service.assessPatient(treatmentSimulatorInput);

        assertEquals(PatientState.HEALTHY, treatmentSimulatorInput.getFinalPatientState());
    }

}