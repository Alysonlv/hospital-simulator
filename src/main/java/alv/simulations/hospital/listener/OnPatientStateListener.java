package alv.simulations.hospital.listener;

import alv.simulations.hospital.domain.PatientState;
import alv.simulations.hospital.domain.TreatmentSimulatorInput;
import alv.simulations.hospital.events.PrayPublisher;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

@Component
@Slf4j
public class OnPatientStateListener implements TreatmentListener {

    private final String mysteriousEntity;
    private final PrayPublisher publisher;

    public OnPatientStateListener(
            @Value("${hospital.pray-to:}")
            String prayToDeity, PrayPublisher publisher) {
        this.mysteriousEntity = prayToDeity == null || prayToDeity.isBlank()
                ? null
                : prayToDeity;;
        this.publisher = publisher;
    }

    @Override
    public void onChange(TreatmentSimulatorInput simulator) {
        if (PatientState.DEAD == simulator.getFinalPatientState() && mysteriousEntity != null) {
            String pray = String.format("Patient on Treatment %s has died. Initial State %s, administered drugs %s",
                    simulator.getPatientId(),
                    simulator.getInitialPatientState(),
                    simulator.getAdministeredDrugs());

            try {
                CompletableFuture<Boolean> prayAnswer = publisher.publishAsync(mysteriousEntity, pray);

                boolean answer = prayAnswer.get();
                if (answer) {
                    log.info("Your pray was answered, patient shall raise from the death!");
                    simulator.setFinalPatientState(PatientState.HEALTHY);
                }
            } catch (InterruptedException | ExecutionException e) {
                log.error("Error waiting for pray answer", e);
                Thread.currentThread().interrupt();
            }
        }
    }
}
