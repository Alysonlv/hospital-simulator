package alv.simulations.hospital.util;

import alv.simulations.hospital.domain.PatientState;
import alv.simulations.hospital.domain.SimulatorOutput;

public class SimulatorOutputPrinter {

    private SimulatorOutputPrinter() {
    }

    public static void print(SimulatorOutput output) {
        String[] keys = {"F", "H", "D", "T", "X"};
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < keys.length; i++) {
            PatientState state = PatientState.fromCode(keys[i]);
            int count = output.getResult().getOrDefault(state, 0);
            sb.append(keys[i])
                    .append(":")
                    .append(count);
            if (i < keys.length - 1) {
                sb.append(",");
            }
        }

        System.out.println(sb);
    }
}
