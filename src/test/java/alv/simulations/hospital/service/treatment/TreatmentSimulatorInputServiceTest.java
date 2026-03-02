package alv.simulations.hospital.service.treatment;

import alv.simulations.hospital.domain.Drug;
import alv.simulations.hospital.domain.PatientState;
import alv.simulations.hospital.domain.TreatmentSimulatorInput;
import alv.simulations.hospital.listener.OnPatientStateListener;
import alv.simulations.hospital.listener.TreatmentListener;
import alv.simulations.hospital.service.treatment.assessments.DiabeticFinalAssessmentService;
import alv.simulations.hospital.service.treatment.assessments.FinalPatientAssessment;
import alv.simulations.hospital.service.treatment.assessments.FinalStateAssessment;
import alv.simulations.hospital.service.treatment.effects.AntibioticEffect;
import alv.simulations.hospital.service.treatment.effects.AspirinEffect;
import alv.simulations.hospital.service.treatment.effects.InsulinEffect;
import alv.simulations.hospital.service.treatment.effects.ParacetamolEffect;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

class TreatmentSimulatorInputServiceTest {

    private AntibioticEffect antibioticEffect;
    private AspirinEffect aspirinEffect;
    private InsulinEffect insulinEffect;
    private ParacetamolEffect paracetamolEffect;
    private TreatmentSelector treatmentSelector;

    private FinalStateAssessment diabeticFinalAssessmentService;
    private FinalPatientAssessment finalPatientAssessment;;
    private FinalAssessmentService finalAssessmentService;
    private TreatmentSimulatorService treatmentSimulatorService;

    private TreatmentListener onPatientStateListener;

    @BeforeEach
    void setUpService() {
        antibioticEffect = new AntibioticEffect();
        aspirinEffect = new AspirinEffect();
        insulinEffect = new InsulinEffect();
        paracetamolEffect = new ParacetamolEffect();

        treatmentSelector = new TreatmentSelector(antibioticEffect, aspirinEffect, insulinEffect, paracetamolEffect);

        onPatientStateListener = Mockito.mock(OnPatientStateListener.class);
        finalPatientAssessment = new FinalPatientAssessment();
        diabeticFinalAssessmentService = new DiabeticFinalAssessmentService();
        finalAssessmentService = new FinalAssessmentService(finalPatientAssessment, diabeticFinalAssessmentService);
        treatmentSimulatorService = new TreatmentSimulatorService(treatmentSelector, finalAssessmentService);
    }

    @Test
    void simulateTreatment_WhenFeverIsCuredWithAspirin() {
        TreatmentSimulatorInput treatmentSimulatorInput = new TreatmentSimulatorInput(PatientState.FEVER, List.of(Drug.ASPIRIN), 1);

        treatmentSimulatorService.simulatePatientTreatment(treatmentSimulatorInput);

        assertEquals(PatientState.HEALTHY, treatmentSimulatorInput.getFinalPatientState());
        assertEquals(1, treatmentSimulatorInput.getAdministeredDrugs().size());
        assertTrue(treatmentSimulatorInput.getAdministeredDrugs().contains(Drug.ASPIRIN));
    }

    @Test
    void simulateTreatment_WhenFeverIsCuredWithParacetamol() {
        TreatmentSimulatorInput treatmentSimulatorInput = new TreatmentSimulatorInput(PatientState.FEVER, List.of(Drug.PARACETAMOL), 1);

        treatmentSimulatorService.simulatePatientTreatment(treatmentSimulatorInput);

        assertEquals(PatientState.HEALTHY, treatmentSimulatorInput.getFinalPatientState());
        assertEquals(1, treatmentSimulatorInput.getAdministeredDrugs().size());
        assertTrue(treatmentSimulatorInput.getAdministeredDrugs().contains(Drug.PARACETAMOL));
    }

    @Test
    void simulateTreatment_WhenTuberculosisIsCured() {
        TreatmentSimulatorInput treatmentSimulatorInput = new TreatmentSimulatorInput(PatientState.TUBERCULOSIS, List.of(Drug.ANTIBIOTIC), 1);

        treatmentSimulatorService.simulatePatientTreatment(treatmentSimulatorInput);

        assertEquals(PatientState.HEALTHY, treatmentSimulatorInput.getFinalPatientState());
        assertEquals(1, treatmentSimulatorInput.getAdministeredDrugs().size());
        assertTrue(treatmentSimulatorInput.getAdministeredDrugs().contains(Drug.ANTIBIOTIC));
    }

    @Test
    void simulateTreatment_WhenDiabeticDoesNotDie_ShouldReceiveInsulin() {
        TreatmentSimulatorInput treatmentSimulatorInput = new TreatmentSimulatorInput(PatientState.DIABETES, List.of(Drug.INSULIN), 1);

        treatmentSimulatorService.simulatePatientTreatment(treatmentSimulatorInput);

        assertEquals(PatientState.DIABETES, treatmentSimulatorInput.getFinalPatientState());
        assertEquals(1, treatmentSimulatorInput.getAdministeredDrugs().size());
        assertTrue(treatmentSimulatorInput.getAdministeredDrugs().contains(Drug.INSULIN));
    }

    @Test
    void simulateTreatment_WhenDiabeticDoesNotReceivesInsulin_PatientShouldDie() {
        TreatmentSimulatorInput treatmentSimulatorInput = new TreatmentSimulatorInput(PatientState.DIABETES, List.of(Drug.ASPIRIN), 1);
        treatmentSimulatorInput.registerListener(onPatientStateListener);
        treatmentSimulatorService.simulatePatientTreatment(treatmentSimulatorInput);

        assertEquals(PatientState.DEAD, treatmentSimulatorInput.getFinalPatientState());
        assertEquals(1, treatmentSimulatorInput.getAdministeredDrugs().size());
        assertTrue(treatmentSimulatorInput.getAdministeredDrugs().contains(Drug.ASPIRIN));
        verify(onPatientStateListener, times(1)).onChange(any());
    }

    @Test
    void simulateTreatment_WhenParacetamolAndAspiringMixed_PatientShouldDie() {
        TreatmentSimulatorInput treatmentSimulatorInput = new TreatmentSimulatorInput(PatientState.HEALTHY, List.of(Drug.ASPIRIN, Drug.PARACETAMOL), 1);
        treatmentSimulatorInput.registerListener(onPatientStateListener);

        treatmentSimulatorService.simulatePatientTreatment(treatmentSimulatorInput);

        assertEquals(PatientState.DEAD, treatmentSimulatorInput.getFinalPatientState());
        assertEquals(2, treatmentSimulatorInput.getAdministeredDrugs().size());
        assertTrue(treatmentSimulatorInput.getAdministeredDrugs().contains(Drug.ASPIRIN));
        assertTrue(treatmentSimulatorInput.getAdministeredDrugs().contains(Drug.PARACETAMOL));
        verify(onPatientStateListener, times(1)).onChange(any());
    }

    @Test
    void simulateTreatment_WhenPatientDies_NoFurtherTreatment() {
        TreatmentSimulatorInput treatmentSimulatorInput = new TreatmentSimulatorInput(PatientState.HEALTHY, List.of(Drug.ASPIRIN, Drug.PARACETAMOL, Drug.INSULIN), 1);
        treatmentSimulatorInput.registerListener(onPatientStateListener);
        treatmentSimulatorService.simulatePatientTreatment(treatmentSimulatorInput);

        assertEquals(PatientState.DEAD, treatmentSimulatorInput.getFinalPatientState());
        assertEquals(2, treatmentSimulatorInput.getAdministeredDrugs().size());
        assertTrue(treatmentSimulatorInput.getAdministeredDrugs().contains(Drug.ASPIRIN));
        assertTrue(treatmentSimulatorInput.getAdministeredDrugs().contains(Drug.PARACETAMOL));
        assertFalse(treatmentSimulatorInput.getAdministeredDrugs().contains(Drug.INSULIN));
        verify(onPatientStateListener, times(1)).onChange(any());
    }

    @Test
    void simulateTreatment_WhenPatientStateIsDead_NoFurtherTreatment() {
        TreatmentSimulatorInput treatmentSimulatorInput = new TreatmentSimulatorInput(PatientState.DEAD, List.of(Drug.ASPIRIN, Drug.PARACETAMOL, Drug.INSULIN), 1);
        treatmentSimulatorInput.registerListener(onPatientStateListener);

        treatmentSimulatorService.simulatePatientTreatment(treatmentSimulatorInput);

        assertEquals(PatientState.DEAD, treatmentSimulatorInput.getFinalPatientState());
        assertTrue(treatmentSimulatorInput.getAdministeredDrugs().isEmpty());
        verify(onPatientStateListener, times(1)).onChange(any());
    }

}