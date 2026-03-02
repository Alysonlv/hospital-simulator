package alv.simulations.hospital.events;

import alv.simulations.mysteriousentity.domain.Pray;
import alv.simulations.mysteriousentity.event.PrayEvent;
import alv.simulations.mysteriousentity.listerners.PrayEventListener;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.NoSuchBeanDefinitionException;
import org.springframework.context.ApplicationContext;

import java.util.concurrent.CompletableFuture;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class PrayEventPublisherTest {

    private PrayEventPublisher publisher;
    private ApplicationContext ctx;
    private PrayEventListener listener;

    @BeforeEach
    void setup() {
        ctx = mock(ApplicationContext.class);
        listener = mock( PrayEventListener.class );

        // When asked for the specific listener bean by name, return the mocked listener
        when(ctx.getBean(eq("FlyingSpaghettiMonster"), eq(PrayEventListener.class)))
                .thenReturn(listener);

        publisher = new PrayEventPublisher(ctx);
    }

    @Test
    void publishesAndReturnsFuture() {
        // Prepare a fake PrayEvent and a future return value
        String message = "test pray";
        PrayEvent prayEvent = new PrayEvent(this, new Pray(message)); // adjust Pray ctor if needed
        CompletableFuture<Boolean> expected = CompletableFuture.completedFuture(true);
        when(listener.onPray(any( PrayEvent.class )))
                .thenReturn(expected);

        CompletableFuture<Boolean> result = publisher.publishAsync("FlyingSpaghettiMonster", message);

        assertNotNull(result);
        // Optionally wait for result to complete in test
        Boolean value = result.join();
        assertTrue(value);

        // Verify interactions
        verify(ctx).getBean("FlyingSpaghettiMonster", PrayEventListener.class);
        verify(listener).onPray(any( PrayEvent.class ));
    }

    @Test
    void whenDeityDoesNotExist() {
        when(ctx.getBean(anyString(), eq(PrayEventListener.class)))
                .thenThrow(new NoSuchBeanDefinitionException("error"));


        String message = "test pray";
        PrayEvent prayEvent = new PrayEvent(this, new Pray(message)); // adjust Pray ctor if needed
        CompletableFuture<Boolean> expected = CompletableFuture.completedFuture(true);
        when(listener.onPray(any( PrayEvent.class )))
                .thenReturn(expected);

        CompletableFuture<Boolean> result = publisher.publishAsync("The Redundant Oracle of the Obvious", message);
        assertFalse(result.join());
    }

}