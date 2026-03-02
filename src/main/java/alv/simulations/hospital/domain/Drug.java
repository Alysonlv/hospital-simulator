package alv.simulations.hospital.domain;

import java.util.Arrays;
import java.util.List;

public enum Drug {
    ASPIRIN("As"),
    ANTIBIOTIC("An"),
    INSULIN("I"),
    PARACETAMOL("P");

    private final String code;

    Drug(String code) { this.code = code; }
    public String getCode() { return code; }

    public static Drug fromCode(String code) {
        for (Drug drug : Drug.values()) {
            if (drug.code.equalsIgnoreCase(code)) {
                return drug;
            }
        }
        throw new IllegalArgumentException("Unknown drug code: " + code);
    }

    public static List<String> getCodes() {
        return Arrays.stream(Drug.values()).map(drug -> drug.code).toList();
    }
}

