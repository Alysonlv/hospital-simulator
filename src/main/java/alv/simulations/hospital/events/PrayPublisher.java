package alv.simulations.hospital.events;

import java.util.concurrent.CompletableFuture;

public interface PrayPublisher {
    CompletableFuture<Boolean> publishAsync(String listenerBeanName, String message);
}
