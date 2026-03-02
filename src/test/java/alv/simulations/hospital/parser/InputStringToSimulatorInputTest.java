package alv.simulations.hospital.parser;

import alv.simulations.hospital.domain.SimulatorInput;
import alv.simulations.hospital.util.parser.InputStringToSimulatorInput;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class InputStringToSimulatorInputTest {

    @Test
    void parse_ValidPatientStateAndDrugInput_ShouldReturnInput() {
        String patientStates = "F,H,D";
        String drugs = "As,I";
        String[] stringInput = new String[] {patientStates, drugs};

        SimulatorInput simulatorInput = InputStringToSimulatorInput.parse(stringInput);

        assertNotNull(simulatorInput);
        assertNotNull(simulatorInput.getCreatedAt());
        assertEquals(3, simulatorInput.getPatientStates().size());
        assertEquals(2, simulatorInput.getDrugs().size());

        simulatorInput.getPatientStates()
                .forEach(patientState -> assertTrue(patientStates.contains(patientState.getCode())));

        simulatorInput.getDrugs()
                .forEach(drug -> assertTrue(drugs.contains(drug.getCode())));
    }

    @Test
    void parse_ValidPatientStateAndEmptyDrugs_ShouldReturnInput() {
        String patientStates = "F,H,D";
        String drugs = "";
        String[] stringInput = new String[] {patientStates, drugs};

        SimulatorInput simulatorInput = InputStringToSimulatorInput.parse(stringInput);

        assertNotNull(simulatorInput);
        assertNotNull(simulatorInput.getCreatedAt());
        assertEquals(3, simulatorInput.getPatientStates().size());
        assertTrue(simulatorInput.getDrugs().isEmpty());
    }

    @Test
    void parse_ValidPatientStateAndNoDrugs_ShouldReturnInput() {
        String patientStates = "F,H,D";
        String[] stringInput = new String[] {patientStates};

        SimulatorInput simulatorInput = InputStringToSimulatorInput.parse(stringInput);

        assertNotNull(simulatorInput);
        assertNotNull(simulatorInput.getCreatedAt());
        assertEquals(3, simulatorInput.getPatientStates().size());
        assertTrue(simulatorInput.getDrugs().isEmpty());
    }

}