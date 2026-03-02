package alv.simulations.mysteriousentity.deities;

import alv.simulations.mysteriousentity.domain.Pray;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FlyingSpaghettiMonsterServiceTest {

    private FlyingSpaghettiMonsterService service;

    @BeforeEach
    void setUp() {
        service = new FlyingSpaghettiMonsterService(100);
    }

    @Test
    void testHandlePrayReturnsBoolean() {
        Pray pray = Mockito.mock(Pray.class);
        // Test multiple times due to randomness
        boolean atLeastOneTrue = false;
        int iterations = 10000;
        for (int i = 0; i < iterations; i++) {
            boolean result = service.handlePray(pray);
            if (result) {
                atLeastOneTrue = true;
                break;
            }
        }
        assertTrue(atLeastOneTrue, "handlePray should return true at least once in 10k tries based on frequency");
    }

    @Test
    void testHandlePrayReturnsFalseIfFrequencyIsHigh() {
        // Set frequency to a very high number so that shouldAnswer almost never true
        ReflectionTestUtils.setField(service, "frequency", Integer.MAX_VALUE);
        Pray pray = Mockito.mock(Pray.class);
        assertFalse(service.handlePray(pray));
    }
}
