package org.palmti.model.strategy;

import org.palmti.model.Choices;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.Random;

public class WeightedRandomStratWithMem extends WeightedRandomStrat implements StrategyWithMem {

    private final int memorySize;
    private final Deque<Choices> memory;

    public WeightedRandomStratWithMem(Random random, double temperature, int memorySize) {
        super(random, temperature);

        if (memorySize <= 0) {
            throw new IllegalArgumentException("memorySize must be > 0");
        }

        this.memorySize = memorySize;
        this.memory = new ArrayDeque<>(memorySize);
    }

    public WeightedRandomStratWithMem(Random random,
                                      Map<Choices, Integer> initialWeights,
                                      double temperature,
                                      int memorySize) {
        super(random, initialWeights, temperature);

        if (memorySize <= 0) {
            throw new IllegalArgumentException("memorySize must be > 0");
        }

        this.memorySize = memorySize;
        this.memory = new ArrayDeque<>(memorySize);
    }

    @Override
    public void rememberChoice(Choices opponentChoice) {
        if (opponentChoice == null) {
            return;
        }

        if (memory.size() == memorySize) {
            memory.removeFirst();
        }
        memory.addLast(opponentChoice);

        recomputeWeightsFromMemory();
    }

    private void recomputeWeightsFromMemory() {
        for (Choices mine : Choices.values()) {
            int score = 0;

            for (Choices opponent : memory) {
                if (mine.beats(opponent)) {
                    score += 1;
                } else if (opponent.beats(mine)) {
                    score -= 1;
                }
            }

            setWeight(mine, score);
        }
    }

    @Override
    public StrategyType getStrategyType() {
        return StrategyType.WEIGHTED_MEMORY;
    }

    public Deque<Choices> getMemory() {
        return new ArrayDeque<>(memory);
    }
}