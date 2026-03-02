package alv.simulations.hospital.domain;

import alv.simulations.hospital.listener.TreatmentListener;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Getter
@ToString
public class TreatmentSimulatorInput {
    private final PatientState initialPatientState;
    private final List<Drug> drugs;
    private final int patientId;
    @ToString.Exclude
    private final List<TreatmentListener> listeners = new ArrayList<>();
    private PatientState finalPatientState;
    @Setter
    List<Drug> administeredDrugs;

    public void setFinalPatientState(PatientState finalPatientState) {
        this.finalPatientState = finalPatientState;
        if (finalPatientState == PatientState.DEAD) {
            notifyStateChange();
        }
    }

    public void registerListener(TreatmentListener listener) {
        listeners.add(listener);
    }

    private void notifyStateChange() {
        listeners.forEach(listener -> listener.onChange(this));
    }
}
