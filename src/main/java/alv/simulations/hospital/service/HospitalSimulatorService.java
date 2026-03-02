package alv.simulations.hospital.service;

import alv.simulations.hospital.domain.PatientState;
import alv.simulations.hospital.domain.SimulatorInput;
import alv.simulations.hospital.domain.SimulatorOutput;
import alv.simulations.hospital.domain.TreatmentSimulatorInput;
import alv.simulations.hospital.listener.TreatmentListener;
import alv.simulations.hospital.service.treatment.TreatmentSimulatorService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class HospitalSimulatorService {

    private final TreatmentSimulatorService treatmentSimulatorService;
    private final TreatmentListener treatmentListener;
    private final ExecutorService treatmentExecutor =
            Executors.newFixedThreadPool(
                    Runtime.getRuntime().availableProcessors(),
                    r -> {
                        Thread t = new Thread(r);
                        t.setName("treatment-exec-" + t.getId());
                        return t;
                    }
            );

    public SimulatorOutput simulate(final SimulatorInput simulatorInput) {
        log.info("Starting hospital simulation for {}", simulatorInput);

        SimulatorOutput simulatorOutput = new SimulatorOutput(simulatorInput);
        AtomicInteger treatmentIndex = new AtomicInteger(0);

        List<CompletableFuture<TreatmentSimulatorInput>> futures = simulatorInput.getPatientStates()
                .stream()
                .map(patientState -> sendPatientToTreatment(simulatorInput, patientState, treatmentIndex))
                .toList();

        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();

        Map<PatientState, Integer> result = collectTreatmentResults(futures);

        simulatorOutput.setResult(result);
        Duration duration = Duration.between(simulatorInput.getCreatedAt(), LocalDateTime.now());
        log.info("All patients treated and assessed in {} milliseconds", duration.toMillis());

        shutdownSimulation();

        return simulatorOutput;
    }

    private static Map<PatientState, Integer> collectTreatmentResults(List<CompletableFuture<TreatmentSimulatorInput>> futures) {
        return futures.stream()
                .map(CompletableFuture::join)
                .collect(Collectors.groupingBy(
                        TreatmentSimulatorInput::getFinalPatientState,
                        Collectors.collectingAndThen(Collectors.counting(), Long::intValue)
                ));
    }

    private CompletableFuture<TreatmentSimulatorInput> sendPatientToTreatment(SimulatorInput simulatorInput,
                                                                              PatientState initialPatientState,
                                                                              AtomicInteger index) {
        TreatmentSimulatorInput treatmentSimulatorInput =
                new TreatmentSimulatorInput(
                        initialPatientState,
                        simulatorInput.getDrugs(),
                        index.getAndIncrement());

        treatmentSimulatorInput.registerListener(treatmentListener);

        return CompletableFuture.supplyAsync(() -> {
            treatmentSimulatorService.simulatePatientTreatment(treatmentSimulatorInput);
            return treatmentSimulatorInput;
        }, treatmentExecutor);
    }

    private void shutdownSimulation() {
        try {
            if (!treatmentExecutor.awaitTermination(1, TimeUnit.SECONDS)) {
                treatmentExecutor.shutdownNow();
            }
        } catch (InterruptedException e) {
            treatmentExecutor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
