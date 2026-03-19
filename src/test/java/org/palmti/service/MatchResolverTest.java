package org.palmti.service;

import org.junit.jupiter.api.Test;
import org.palmti.model.Choices;
import org.palmti.model.Player;

import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class MatchResolverTest {

    public static final Player PLAYER_1 = new Player("A");
    public static final Player PLAYER_2 = new Player("B");

    @Test
    void resolveTwoPlayerMatch_ForPlayer1WinningChoice() {
        var choices = Map.of(PLAYER_1, Choices.ROCK, PLAYER_2, Choices.SCISSOR);
        assertEquals(Optional.of(PLAYER_1), MatchResolver.resolveTwoPlayerMatch(choices));
    }


    @Test
    void resolveTwoPlayerMatch_ForPlayer2WinningChoice() {
        var choices = Map.of(PLAYER_1, Choices.SCISSOR, PLAYER_2, Choices.ROCK);
        assertEquals(Optional.of(PLAYER_2), MatchResolver.resolveTwoPlayerMatch(choices));
    }


    @Test
    void resolveTwoPlayerMatch_ForSameChoice() {
        var choices = Map.of(PLAYER_1, Choices.ROCK, PLAYER_2, Choices.ROCK);
        assertEquals(Optional.empty(), MatchResolver.resolveTwoPlayerMatch(choices));
    }
}