package alv.simulations.hospital.domain;

import java.util.Arrays;
import java.util.List;

public enum PatientState {
    FEVER("F"),
    HEALTHY("H"),
    DIABETES("D"),
    TUBERCULOSIS("T"),
    DEAD("X");

    private final String code;

    PatientState(String code) { this.code = code; }
    public String getCode() { return code; }

    public static PatientState fromCode(String code) {
        for (PatientState state : PatientState.values()) {
            if (code.equals(state.code)) return state;
        }
        throw new IllegalArgumentException("Unknown code: " + code);
    }

    public static List<String> getCodes() {
        return Arrays.stream(PatientState.values()).map(ps -> ps.code).toList();
    }
}

