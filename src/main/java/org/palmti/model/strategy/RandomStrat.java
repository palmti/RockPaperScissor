package org.palmti.model.strategy;

import org.palmti.model.Choices;

import java.util.Random;

public class RandomStrat implements Strategy {

    private final Random random;

    public RandomStrat(Random random) {
        this.random = random;
    }

    @Override
    public Choices pickChoice() {
        return Choices.getByNum(random.nextInt(1, 4));
    }

    @Override
    public StrategyType getStrategyType() {
        return StrategyType.RANDOM;
    }
}
