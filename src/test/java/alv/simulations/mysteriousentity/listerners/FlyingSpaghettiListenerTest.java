package alv.simulations.mysteriousentity.listerners;

import alv.simulations.mysteriousentity.deities.DeityService;
import alv.simulations.mysteriousentity.deities.FlyingSpaghettiMonsterService;
import alv.simulations.mysteriousentity.domain.Pray;
import alv.simulations.mysteriousentity.event.PrayEvent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class FlyingSpaghettiListenerTest {

    private DeityService flyingSpaghettiMonsterService;
    private FlyingSpaghettiListener listener;

    @BeforeEach
    void setUp() {
        flyingSpaghettiMonsterService = mock(FlyingSpaghettiMonsterService.class);
        listener = new FlyingSpaghettiListener(flyingSpaghettiMonsterService);
    }

    @Test
    void onPray_ReceivePositiveAnswer() throws ExecutionException, InterruptedException {
        when(flyingSpaghettiMonsterService.handlePray(any())).thenReturn(true);

        PrayEvent event = new PrayEvent(this, new Pray("pray"));
        CompletableFuture<Boolean> prayEventResponse = listener.onPray(event);
        assertTrue(prayEventResponse.get().booleanValue());
    }

    @Test
    void onPray_ReceiveNegativeAnswer() throws ExecutionException, InterruptedException {
        when(flyingSpaghettiMonsterService.handlePray(any())).thenReturn(false);

        PrayEvent event = new PrayEvent(this, new Pray("pray"));
        CompletableFuture<Boolean> prayEventResponse = listener.onPray(event);
        assertFalse(prayEventResponse.get().booleanValue());
    }

}