package alv.simulations;

import alv.simulations.hospital.domain.SimulatorInput;
import alv.simulations.hospital.domain.SimulatorOutput;
import alv.simulations.hospital.service.HospitalSimulatorService;
import alv.simulations.hospital.util.parser.InputStringToSimulatorInput;
import alv.simulations.hospital.util.validator.InputValidator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import static alv.simulations.hospital.util.SimulatorOutputPrinter.print;

@SpringBootApplication
@Slf4j
public class AlvHospitalSimulatorApplication {

    public static void main(String[] args) {
        SpringApplication.run(AlvHospitalSimulatorApplication.class, args);

    }

    @Bean
    public CommandLineRunner commandLineRunner(HospitalSimulatorService service) {
        return args -> {
            try {
                InputValidator.validateInput(args);
                SimulatorInput simulatorInput = InputStringToSimulatorInput.parse(args);

                for (int i = 0; i < 5; i++) {
                    System.out.println(".");
                }
                System.out.println("Starting simulation...");

                SimulatorOutput simulatorOutput = service.simulate(simulatorInput);
                print(simulatorOutput);
            } catch (Exception e) {
                log.error(e.getMessage());
            }
        };
    }
}