package org.palmti.service;

import org.palmti.model.Choices;
import org.palmti.model.Player;

import java.util.ArrayList;
import java.util.Map;
import java.util.Optional;

public class MatchResolver {

    public static Optional<Player> resolveTwoPlayerMatch(Map<Player, Choices> playerChoices) {
        var entries = new ArrayList<>(playerChoices.entrySet());
        var entryPlayer1 = entries.get(0);
        var entryPlayer2 = entries.get(1);

        if (entryPlayer1.getValue().equals(entryPlayer2.getValue())) {
            return Optional.empty();
        }
        if (entryPlayer1.getValue().beats(entryPlayer2.getValue())) {
            return Optional.of(entryPlayer1.getKey());
        } else {
            return Optional.of(entryPlayer2.getKey());
        }
    }
}
