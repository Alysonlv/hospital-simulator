package alv.simulations.hospital.domain;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

public class PatientTreatmentState {
    @Getter
    @Setter
    private PatientState patientState;
    @Getter
    private List<Drug> administeredDrugs;

    public PatientTreatmentState(PatientState initialPatientState) {
        patientState = initialPatientState;
        administeredDrugs = new ArrayList<>();
    }
}
