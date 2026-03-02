package alv.simulations.mysteriousentity.listerners;

import alv.simulations.mysteriousentity.event.PrayEvent;

import java.util.concurrent.CompletableFuture;

public interface PrayEventListener {
    CompletableFuture<Boolean> onPray(PrayEvent pray);
}
