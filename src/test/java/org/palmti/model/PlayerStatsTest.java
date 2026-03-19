package org.palmti.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlayerStatsTest {

    private PlayerStats stats;

    @BeforeEach
    void setUp() {
        stats = new PlayerStats(0, 0, 0);
    }

    @Test
    void addWin() {
        assertEquals(new PlayerStats(1, 0, 0), stats.addWin());

    }

    @Test
    void addLoss() {
        assertEquals(new PlayerStats(0, 1, 0), stats.addLoss());

    }

    @Test
    void addDraw() {
        assertEquals(new PlayerStats(0, 0, 1), stats.addDraw());

    }
}