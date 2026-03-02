package alv.simulations.hospital.util;

import alv.simulations.hospital.exceptions.SimulationException;
import alv.simulations.hospital.util.validator.InputValidator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InputValidatorTest {

    @Test
    void validatePatientStates_PatientStateAndDrugsAreValid_ShouldNotThrowException() {
        String patientStates = "D,D,T,X";
        String drugs = "As,An";
        String[] input = new String[] {patientStates, drugs};

        assertDoesNotThrow(() -> InputValidator.validateInput(input));
    }

    @Test
    void validatePatientStates_PatientStateIsValidAndDrugsIsBlank_ShouldNotThrowException() {
        String patientStates = "D,D,T,X";
        String drugs = "";
        String[] input = new String[] {patientStates, drugs};

        assertDoesNotThrow(() -> InputValidator.validateInput(input));
    }

    @Test
    void validatePatientStates_PatientStateIsBlankAndDrugsAreValid_ShouldNotThrowException() {
        String patientStates = "";
        String drugs = "As,An";
        String[] input = new String[] {patientStates, drugs};

        assertDoesNotThrow(() -> InputValidator.validateInput(input));
    }

    @Test
    void validatePatientStates_PatientStateIsInvalidAndDrugsAreValid_ShouldThrowException() {
        String patientStates = "D,D,T,X,V";
        String drugs = "As,An";
        String[] input = new String[] {patientStates, drugs};

        Exception exception = assertThrows(SimulationException.class, () -> InputValidator.validateInput(input));
        assertTrue(exception.getMessage().contains("Patient State input is invalid"));
    }

    @Test
    void validatePatientStates_PatientStateIsValidAndDrugsIsInvalid_ShouldThrowException() {
        String patientStates = "D,D,T,X";
        String drugs = "As,An,M";
        String[] input = new String[] {patientStates, drugs};

        Exception exception = assertThrows(SimulationException.class, () -> InputValidator.validateInput(input));
        assertTrue(exception.getMessage().contains("Drugs input is invalid"));
    }

    @Test
    void whenInputIsNull_ShouldThrowException() {
        Exception exception = assertThrows(SimulationException.class, () -> InputValidator.validateInput(null));
        assertTrue(exception.getMessage().contains("No input provided"));
    }

    @Test
    void whenInputIsEmpty_ShouldThrowException() {
        String[] input = new String[] {};
        Exception exception = assertThrows(SimulationException.class, () -> InputValidator.validateInput(input));
        assertTrue(exception.getMessage().contains("No input provided"));
    }

    @Test
    void validatePatientStates_NoDrugsAreValid_ShouldNotThrowException() {
        String patientStates = "D,D,T,X";
        String[] input = new String[] {patientStates};

        assertDoesNotThrow(() -> InputValidator.validateInput(input));
    }
}