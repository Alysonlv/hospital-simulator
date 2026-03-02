package alv.simulations.hospital.service;

import alv.simulations.hospital.domain.Drug;
import alv.simulations.hospital.domain.PatientState;
import alv.simulations.hospital.domain.SimulatorInput;
import alv.simulations.hospital.domain.SimulatorOutput;
import alv.simulations.hospital.domain.TreatmentSimulatorInput;
import alv.simulations.hospital.listener.TreatmentListener;
import alv.simulations.hospital.service.treatment.TreatmentSimulatorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doAnswer;

class HospitalSimulatorServiceTest {

    private TreatmentSimulatorService treatmentSimulatorService;
    private TreatmentListener listener;
    private HospitalSimulatorService service;

    @BeforeEach
    void setUp() {
        treatmentSimulatorService = Mockito.mock(TreatmentSimulatorService.class);
        listener = Mockito.mock(TreatmentListener.class);
        service = new HospitalSimulatorService(treatmentSimulatorService, listener);
    }

    @Test
    void simulate() {
        SimulatorInput input = new SimulatorInput(
                List.of(PatientState.HEALTHY),
                List.of(Drug.INSULIN));

        mockTreatment(PatientState.HEALTHY, List.of(Drug.INSULIN));

        SimulatorOutput output = service.simulate(input);

        assertEquals(1, output.getResult().get(PatientState.HEALTHY));
    }

    private void mockTreatment(PatientState finalPatientState, List<Drug> administeredDrugs) {
        doAnswer(invocation -> {
            TreatmentSimulatorInput arg = (TreatmentSimulatorInput) invocation.getArgument(0);
            arg.setFinalPatientState(finalPatientState);
            arg.setAdministeredDrugs(administeredDrugs);
            return null;
        }).when(treatmentSimulatorService).simulatePatientTreatment(any());
    }

}