package alv.simulations.hospital.listener;

import alv.simulations.hospital.domain.TreatmentSimulatorInput;

public interface TreatmentListener {
    void onChange(TreatmentSimulatorInput simulator);
}
