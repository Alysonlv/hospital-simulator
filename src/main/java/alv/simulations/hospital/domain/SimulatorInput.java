package alv.simulations.hospital.domain;

import lombok.Getter;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@ToString
public class SimulatorInput {

    private final LocalDateTime createdAt;
    private final List<PatientState> patientStates;
    private final List<Drug> drugs;

    public SimulatorInput(List<PatientState> patientStates, List<Drug> drugs) {
        this.createdAt = LocalDateTime.now();
        this.patientStates = patientStates;
        this.drugs = drugs;
    }
}
