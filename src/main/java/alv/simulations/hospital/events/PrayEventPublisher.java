package alv.simulations.hospital.events;

import alv.simulations.mysteriousentity.domain.Pray;
import alv.simulations.mysteriousentity.event.PrayEvent;
import alv.simulations.mysteriousentity.listerners.PrayEventListener;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.NoSuchBeanDefinitionException;
import org.springframework.context.ApplicationContext;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
@Slf4j
public class PrayEventPublisher implements PrayPublisher {

    private final ApplicationContext applicationContext;

    @Async
    public CompletableFuture<Boolean> publishAsync(String listenerBeanName, String message) {
        try {
            PrayEventListener listener = applicationContext.getBean(listenerBeanName, PrayEventListener.class);
            Pray pray = new Pray(message);
            PrayEvent event = new PrayEvent(this, pray);
            return listener.onPray(event);
        } catch (NoSuchBeanDefinitionException e) {
            log.error("Bean named {} does not exist", listenerBeanName);
            return CompletableFuture.supplyAsync(() -> false);
        }
    }
}
