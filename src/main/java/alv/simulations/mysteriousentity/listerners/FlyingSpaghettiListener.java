package alv.simulations.mysteriousentity.listerners;

import alv.simulations.mysteriousentity.deities.DeityService;
import alv.simulations.mysteriousentity.event.PrayEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

@Component("FlyingSpaghettiMonster")
@Slf4j
public class FlyingSpaghettiListener implements PrayEventListener {

    private final DeityService flyingSpaghettiMonsterService;

    public FlyingSpaghettiListener(@Qualifier("flyingSpaghettiMonsterService") DeityService flyingSpaghettiMonsterService) {
        this.flyingSpaghettiMonsterService = flyingSpaghettiMonsterService;
    }

    @Override
    @EventListener
    public CompletableFuture<Boolean> onPray(PrayEvent pray) {
        return CompletableFuture.supplyAsync(() -> flyingSpaghettiMonsterService.handlePray(pray.getPray()));
    }
}
