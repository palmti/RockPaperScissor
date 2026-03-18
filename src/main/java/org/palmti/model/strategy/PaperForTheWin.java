package org.palmti.model.strategy;

import org.palmti.model.Choices;

public class PaperForTheWin implements Strategy {
    @Override
    public Choices pickChoice() {
        return Choices.PAPER;
    }

    @Override
    public StrategyType getStrategyType() {
        return StrategyType.PAPER;
    }
}
