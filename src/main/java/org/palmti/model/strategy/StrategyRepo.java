package org.palmti.model.strategy;

import java.util.EnumMap;
import java.util.Random;

public class StrategyRepo {

    private final EnumMap<StrategyType, Strategy> strategies = new EnumMap<>(StrategyType.class);

    public StrategyRepo() {
        register( new PaperForTheWin());
        register( new RandomStrat(new Random()));
    }

    public void register( Strategy strat) {
        strategies.put(strat.getStrategyType(), strat);
    }

    public Strategy get(StrategyType type) {
        if (type == null) {
            throw new IllegalArgumentException("No Strategy provided: " + type );
        }
        Strategy strategy = strategies.get(type);
        if (strategy == null) {
            throw new IllegalArgumentException("Unknown strategy type: " + type );
        }
        return strategy;
    }
}
