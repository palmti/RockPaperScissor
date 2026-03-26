package org.palmti.model;

import java.util.Set;

public enum ChoicesExt {
    ROCK,
    PAPER,
    SCISSOR,
    LIZARD,
    SPOCK;

    private final int selfMask;
    private int beatsMask;

    ChoicesExt() {
        this.selfMask = 1 << ordinal();
    }

    static {
        calculateBeatsMask();
    }

    private static void calculateBeatsMask() {
        for (ChoicesExt choice : values()) {
            int mask = 0;
            for (ChoicesExt beaten : choice.beats()) {
                mask |= beaten.selfMask;
            }
            choice.beatsMask = mask;
        }
    }

    public Set<ChoicesExt> beats() {
        return switch (this) {
            case ROCK -> Set.of(SCISSOR, LIZARD);
            case PAPER -> Set.of(ROCK, SPOCK);
            case SCISSOR -> Set.of(PAPER, LIZARD);
            case LIZARD -> Set.of(PAPER, SPOCK);
            case SPOCK -> Set.of(ROCK, SCISSOR);
        };
    }

    public int selfMask() {
        return selfMask;
    }

    public int beatsMask() {
        return beatsMask;
    }

    public boolean beats(ChoicesExt other) {
        return (beatsMask & other.selfMask) != 0;
    }
}