package alv.simulations.mysteriousentity.event;

import alv.simulations.mysteriousentity.domain.Pray;
import org.springframework.context.ApplicationEvent;

public class PrayEvent extends ApplicationEvent {
    private final Pray pray;

    public PrayEvent(Object source, Pray pray) {
        super(source);
        this.pray = pray;
    }

    public Pray getPray() {
        return pray;
    }
}
