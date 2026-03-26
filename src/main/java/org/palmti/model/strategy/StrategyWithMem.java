package org.palmti.model.strategy;

import org.palmti.model.Choices;


public  interface StrategyWithMem extends Strategy {
   void rememberChoice(Choices choice);
}
