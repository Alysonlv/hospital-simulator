package alv.simulations.hospital.util.validator;

import alv.simulations.hospital.domain.PatientState;
import alv.simulations.hospital.domain.Drug;
import alv.simulations.hospital.exceptions.SimulationException;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.stream.Collectors;

@Slf4j
public class InputValidator {

    private static final String PATIENT_REGEX;
    private static final String DRUG_REGEX;

    private InputValidator() {
    }

    static {
        String patientCodes = Arrays.stream(PatientState.values())
                .map(state -> String.valueOf(state.getCode()))
                .collect(Collectors.joining("|"));
        PATIENT_REGEX = "^(" + patientCodes + ")(,(" + patientCodes + "))*$";

        String drugCodes = Arrays.stream(Drug.values())
                .map(Drug::getCode)
                .collect(Collectors.joining("|"));
        DRUG_REGEX = "^(" + drugCodes + ")(,(" + drugCodes + "))*$";
    }

    public static void validateInput(final String[] input) {
        if (input == null || input.length == 0) {
            log.error("Input for simulation not provided");
            throw new SimulationException("No input provided");
        }

        validatePatientStates(input[0]);

        if (input.length > 1) {
            validateDrugs(input[1]);
        }
    }

    private static void validatePatientStates(String input) {
        if (StringUtils.isBlank(input) || input.matches(PATIENT_REGEX)) {
            return;
        }

        log.error("Invalid input provided for Patient State: {}. The known states are {}", input, PatientState.getCodes());
        throw new SimulationException(String.format("Patient State input is invalid: %s", input));
    }

    private static void validateDrugs(String input) {
        if (StringUtils.isBlank(input) || input.matches(DRUG_REGEX)) {
            return;
        }

        log.error("Invalid input provided for Drugs: {}. The known drugs are {}", input, Drug.getCodes());
        throw new SimulationException(String.format("Drugs input is invalid: %s", input));
    }
}
