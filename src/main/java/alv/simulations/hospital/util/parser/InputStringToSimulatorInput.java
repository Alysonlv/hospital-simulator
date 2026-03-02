package alv.simulations.hospital.util.parser;

import alv.simulations.hospital.domain.Drug;
import alv.simulations.hospital.domain.PatientState;
import alv.simulations.hospital.domain.SimulatorInput;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class InputStringToSimulatorInput {

    private InputStringToSimulatorInput() {}

    public static final String INPUT_LIST_SEPARATOR = ",";

    public static SimulatorInput parse(final String[] input) {
        String patientStateString = input[0];
        String drugs = input.length > 1 ? input[1] : "";

        return new SimulatorInput(parseStringToPatientStateList(patientStateString), parseStringToDrugList(drugs));
    }

    private static List<PatientState> parseStringToPatientStateList(final String stringInput) {
        String[] patientStateCodes = stringInput.split(INPUT_LIST_SEPARATOR);
        return Arrays.stream(patientStateCodes).map(PatientState::fromCode).toList();
    }

    private static List<Drug> parseStringToDrugList(final String stringInput) {
        if (stringInput.isBlank()) {
            return Collections.emptyList();
        }

        String[] drugsCode = stringInput.split(INPUT_LIST_SEPARATOR);
        return Arrays.stream(drugsCode).map(Drug::fromCode).toList();
    }
}
