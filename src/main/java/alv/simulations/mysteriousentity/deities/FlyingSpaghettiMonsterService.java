package alv.simulations.mysteriousentity.deities;

import alv.simulations.mysteriousentity.domain.Pray;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service("flyingSpaghettiMonsterService")
@Slf4j
public class FlyingSpaghettiMonsterService implements DeityService {

    private final int frequency;

    private final Random random;

    public FlyingSpaghettiMonsterService(
            @Value("${deities.flying-spaghetti-monster.answer-frequency:1000000}")
            int frequency
    ) {
        this.frequency = frequency;
        this.random = new Random();
    }

    @Override
    public boolean handlePray(Pray pray) {
        boolean shouldAnswer = random.nextDouble() < (1.0 / frequency);;

        if (shouldAnswer) {
            log.info("\n\n\n \uD83D\uDD25 The cosmic pot boils! The Flying Spaghetti Monster stirs reality and answers your pray!: {} \n\n\n", pray.pray());
            return shouldAnswer;
        }

        return false;
    }
}
