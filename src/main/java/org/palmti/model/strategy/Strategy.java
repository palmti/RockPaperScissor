package org.palmti.model.strategy;

import org.palmti.model.Choices;


public  interface Strategy {
    Choices pickChoice();

    StrategyType getStrategyType();
}
