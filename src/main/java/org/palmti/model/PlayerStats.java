package org.palmti.model;

public record PlayerStats(int wins, int losses, int draws) {

    public PlayerStats addWin() {
        return new PlayerStats(wins + 1, losses, draws);
    }

    public PlayerStats addLoss() {
        return new PlayerStats(wins, losses + 1, draws);
    }

    public PlayerStats addDraw() {
        return new PlayerStats(wins, losses, draws + 1);
    }

    @Override
    public String toString() {
        return "Wins: %d , Losses: %d , Draws: %d".formatted(wins, losses, draws);
    }
}