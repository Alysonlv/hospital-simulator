package alv.simulations.hospital.listener;

import alv.simulations.hospital.domain.Drug;
import alv.simulations.hospital.domain.PatientState;
import alv.simulations.hospital.domain.TreatmentSimulatorInput;
import alv.simulations.hospital.events.PrayPublisher;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class OnPatientStateListenerTest {

    private final String DEITY = "FlyingSpaghettiMonster";
    private TreatmentListener listener;
    private PrayPublisher publisher;

    private List<Drug> drugList = List.of(Drug.PARACETAMOL, Drug.ASPIRIN);
    private TreatmentSimulatorInput treatmentSimulatorInput = new TreatmentSimulatorInput(
            PatientState.TUBERCULOSIS, drugList, 1
    );

    @BeforeEach
    void setUp() {
        publisher = mock(PrayPublisher.class);
        listener = new OnPatientStateListener(DEITY, publisher);

        treatmentSimulatorInput.setAdministeredDrugs(drugList);
        treatmentSimulatorInput.setFinalPatientState(PatientState.DEAD);
    }

    @Test
    void whenPatientStateIsChangedToDead_EventIsPublished_PatientStateChangeToHealthy() {
        when(publisher.publishAsync(anyString(), anyString())).thenReturn(CompletableFuture.supplyAsync(() -> true));

        listener.onChange(treatmentSimulatorInput);

        verify(publisher, times(1)).publishAsync(anyString(), anyString());
        assertEquals(PatientState.HEALTHY, treatmentSimulatorInput.getFinalPatientState());
    }

    @Test
    void whenPatientStateIsChangedToDead_EventIsPublished_PatientStateChangeDoNotChange() {
        when(publisher.publishAsync(anyString(), anyString())).thenReturn(CompletableFuture.supplyAsync(() -> false));

        listener.onChange(treatmentSimulatorInput);

        verify(publisher, times(1)).publishAsync(anyString(), anyString());
        assertEquals(PatientState.DEAD, treatmentSimulatorInput.getFinalPatientState());
    }

    @Test
    void whenPatientStateIsChangedToHealthy_EventIsNotPublished_PatientStateChangeDoNotChange() {
        when(publisher.publishAsync(anyString(), anyString())).thenReturn(CompletableFuture.supplyAsync(() -> false));
        treatmentSimulatorInput.setFinalPatientState(PatientState.HEALTHY);

        listener.onChange(treatmentSimulatorInput);

        verify(publisher, times(0)).publishAsync(anyString(), anyString());
        assertEquals(PatientState.HEALTHY, treatmentSimulatorInput.getFinalPatientState());
    }

    @Test
    void whenPatientStateIsChangedToDead_NoDeityToPrayFor_NoMessageShouldBePublished() {
        listener = new OnPatientStateListener(null, publisher);

        listener.onChange(treatmentSimulatorInput);

        verify(publisher, times(0)).publishAsync(anyString(), anyString());
        assertEquals(PatientState.DEAD, treatmentSimulatorInput.getFinalPatientState());
    }

    @Test
    void whenPatientStateIsChangedToDead_DeityIsBlankToPrayFor_NoMessageShouldBePublished() {
        listener = new OnPatientStateListener("", publisher);

        listener.onChange(treatmentSimulatorInput);

        verify(publisher, times(0)).publishAsync(anyString(), anyString());
        assertEquals(PatientState.DEAD, treatmentSimulatorInput.getFinalPatientState());
    }

    @Test
    void whenPatientStateIsChangedToDead_DeityDoesNotExist_NoMessageShouldBePublished() {
        when(publisher.publishAsync(anyString(), anyString())).thenReturn(CompletableFuture.supplyAsync(() -> false));
        listener = new OnPatientStateListener("The Mostly Harmless Overseer", publisher);

        listener.onChange(treatmentSimulatorInput);

        verify(publisher, times(1)).publishAsync(anyString(), anyString());
        assertEquals(PatientState.DEAD, treatmentSimulatorInput.getFinalPatientState());
    }

    @Test
    void testOnChange_handlesInterruptedException() throws Exception {
        TreatmentSimulatorInput input = mock(TreatmentSimulatorInput.class);
        when(input.getFinalPatientState()).thenReturn(PatientState.DEAD);
        when(input.getPatientId()).thenReturn(1);
        when(input.getInitialPatientState()).thenReturn(PatientState.DEAD);
        when(input.getAdministeredDrugs()).thenReturn(List.of());

        CompletableFuture<Boolean> future = mock(CompletableFuture.class);

        when(publisher.publishAsync(anyString(), anyString())).thenReturn(future);
        when(future.get()).thenThrow(new InterruptedException("Simulated interrupt"));

        listener.onChange(input);

        verify(publisher).publishAsync(anyString(), anyString());
        verify(input, never()).setFinalPatientState(PatientState.HEALTHY);
    }

}