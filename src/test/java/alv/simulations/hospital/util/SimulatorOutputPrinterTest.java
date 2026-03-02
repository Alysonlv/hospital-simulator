package alv.simulations.hospital.util;

import alv.simulations.hospital.domain.PatientState;
import alv.simulations.hospital.domain.SimulatorOutput;
import org.junit.jupiter.api.Test;

import java.util.EnumMap;
import java.util.Map;

class SimulatorOutputPrinterTest {

    @Test
    void printOutput_Success() {
        Map<PatientState, Integer> output = new EnumMap<>(PatientState.class);
        output.put(PatientState.HEALTHY, 2);
        output.put(PatientState.DIABETES, 1);

        SimulatorOutput simulatorOutput = new SimulatorOutput(null);
        simulatorOutput.setResult(output);

        SimulatorOutputPrinter.print(simulatorOutput);
    }

}