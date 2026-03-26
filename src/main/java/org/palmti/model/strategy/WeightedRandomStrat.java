package org.palmti.model.strategy;

import org.palmti.model.Choices;

import java.util.EnumMap;
import java.util.Map;
import java.util.Random;

public class WeightedRandomStrat implements Strategy {

    private final Random random;
    private final EnumMap<Choices, Integer> weights;
    private final double temperature;

    //trueRandom
    public WeightedRandomStrat(Random random, double temperature) {
        if (temperature <= 0.0) {
            throw new IllegalArgumentException("temperature must be > 0");
        }

        this.random = random;
        this.temperature = temperature;
        this.weights = new EnumMap<>(Choices.class);

        for (Choices choice : Choices.values()) {
            weights.put(choice, 0);
        }
    }

    public WeightedRandomStrat(Random random, Map<Choices, Integer> initialWeights, double temperature) {
        this(random, temperature);

        for (Choices choice : Choices.values()) {
            weights.put(choice, initialWeights.getOrDefault(choice, 0));
        }
    }

    @Override
    public Choices pickChoice() {
        double z = 0.0;

        for (int weight : weights.values()) {
            z += Math.exp(weight / temperature);
        }

        double r = random.nextDouble();
        double cumulative = 0.0;

        for (Choices choice : Choices.values()) {
            double p = Math.exp(weights.get(choice) / temperature) / z;
            cumulative += p;

            if (r < cumulative) {
                return choice;
            }
        }

        // fallback (floating point safety)
        return Choices.values()[Choices.values().length - 1];
    }

    @Override
    public StrategyType getStrategyType() {
        return StrategyType.WEIGHTED;
    }

    public void updateWeight(Choices choice, int delta) {
        weights.merge(choice, delta, Integer::sum);
    }

    public void setWeight(Choices choice, int newWeight) {
        weights.put(choice, newWeight);
    }

    public Map<Choices, Integer> getWeights() {
        return Map.copyOf(weights);
    }
}