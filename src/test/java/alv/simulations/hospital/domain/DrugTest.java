package alv.simulations.hospital.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DrugTest {

    @Test
    void whenCodeIsCorrect() {
        assertEquals(Drug.ASPIRIN, Drug.fromCode("As"));
    }

    @Test
    void whenCodeIsIncorrect_ShouldThrowException() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Drug.fromCode("Z"));
        assertEquals("Unknown drug code: Z", exception.getMessage());
    }

}