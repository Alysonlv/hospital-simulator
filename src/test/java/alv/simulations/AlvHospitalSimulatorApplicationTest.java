package alv.simulations;

import alv.simulations.hospital.service.HospitalSimulatorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.test.context.SpringBootTest;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

@SpringBootTest
class AlvHospitalSimulatorApplicationTest {

    @Autowired
    private CommandLineRunner commandLineRunner;

    private HospitalSimulatorService hospitalSimulatorService;

    @BeforeEach
    void setUp() {
        hospitalSimulatorService = mock(HospitalSimulatorService.class);
    }

    @Test
    void contextLoads() {
    }

    @Test
    void testCommandLineRunnerHandlesException() throws Exception {
        String[] args = {"F", "As"};

        doThrow(new IllegalArgumentException("Invalid input"))
                .when(hospitalSimulatorService).simulate(any());

        commandLineRunner.run(args);

        verify(hospitalSimulatorService, never()).simulate(any());
    }
}