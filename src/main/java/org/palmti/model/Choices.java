package org.palmti.model;

import java.util.Arrays;

public enum Choices {
    ROCK(1),
    PAPER(2),
    SCISSOR(3);

    private final int num;


    Choices(int num) {
        this.num = num;
    }

    public static Choices getByNum(int num) {
        return Arrays.stream(values())
                .filter(Choice -> Choice.num == num)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No choice for int %d".formatted(num)));
    }


    public boolean beats(Choices opponentChoice) {
        return switch (this) {
            case ROCK -> opponentChoice == SCISSOR;
            case SCISSOR -> opponentChoice == PAPER;
            case PAPER -> opponentChoice == ROCK;
        };
    }

    public Choices beatenBy() {
        return switch (this) {
            case ROCK -> PAPER;
            case PAPER -> SCISSOR;
            case SCISSOR -> ROCK;
        };
    }
}
