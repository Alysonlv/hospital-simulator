package alv.simulations.hospital.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PatientStateTest {

    @Test
    void whenCodeIsCorrect() {
        assertEquals(PatientState.FEVER, PatientState.fromCode("F"));
    }

    @Test
    void whenCodeIsIncorrect_ShouldThrowException() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> PatientState.fromCode("Z"));
        assertEquals("Unknown code: Z", exception.getMessage());
    }
}