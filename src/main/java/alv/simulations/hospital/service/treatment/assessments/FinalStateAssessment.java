package alv.simulations.hospital.service.treatment.assessments;

import alv.simulations.hospital.domain.TreatmentSimulatorInput;

public interface FinalStateAssessment {

    void assessPatient(TreatmentSimulatorInput treatmentSimulatorInput);
}
