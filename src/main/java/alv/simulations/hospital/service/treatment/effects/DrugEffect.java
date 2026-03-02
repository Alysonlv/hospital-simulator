package alv.simulations.hospital.service.treatment.effects;

import alv.simulations.hospital.domain.PatientState;
import alv.simulations.hospital.domain.PatientTreatmentState;

public interface DrugEffect {
    PatientState applyEffect(PatientTreatmentState treatmentState);
}
