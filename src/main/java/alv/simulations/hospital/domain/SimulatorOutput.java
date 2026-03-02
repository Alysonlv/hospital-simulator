package alv.simulations.hospital.domain;

import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Getter
public class SimulatorOutput {
    private SimulatorInput input;
    @Setter
    private Map<PatientState, Integer> result;

    public SimulatorOutput(SimulatorInput input) {
        this.input = input;
    }
}
