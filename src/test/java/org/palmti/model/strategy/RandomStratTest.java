package org.palmti.model.strategy;

import org.junit.jupiter.api.Test;
import org.palmti.model.Choices;

import java.util.EnumSet;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class RandomStratTest {

    @Test
    void pickChoice() {
        var strategy = new RandomStrat(new Random(42));

        Set<Choices> seen = new HashSet<>();
        for (int i = 0; i < 100; i++) {
            seen.add(strategy.pickChoice());
        }

        assertEquals(EnumSet.allOf(Choices.class), seen);

    }
}