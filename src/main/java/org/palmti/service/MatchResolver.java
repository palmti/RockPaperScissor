package org.palmti.service;

import org.palmti.model.Choices;
import org.palmti.model.ChoicesExt;
import org.palmti.model.Player;

import java.util.ArrayList;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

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



    public static Optional<ChoicesExt> resolveFreeForAllWinningMask(Set<ChoicesExt> chosenChoices) {

        int chosenMask = 0;
        for (ChoicesExt choice : chosenChoices) {
            chosenMask |= choice.selfMask();
        }

        int beatenMask = 0;
        for (ChoicesExt choice : chosenChoices) {
            beatenMask |= choice.beatsMask();
        }

        int winnerMask = chosenMask & ~beatenMask;

        if (winnerMask == 0) {
            return Optional.empty();
        }

        if (!hasExactlyOneBit(winnerMask)) {
            throw new IllegalStateException(
                    "Rules inconsistent: winnerMask has more than one bit set: " + Integer.toBinaryString(winnerMask)
            );
        }

        return maskToChoice(winnerMask);
    }

    private static boolean hasExactlyOneBit(int mask) {
        return mask != 0 && (mask & (mask - 1)) == 0;
    }

    public static Optional<ChoicesExt> maskToChoice(int mask) {
        if (!hasExactlyOneBit(mask)) {
            return Optional.empty();
        }

        for (ChoicesExt choice : ChoicesExt.values()) {
            if (choice.selfMask() == mask) {
                return Optional.of(choice);
            }
        }

        return Optional.empty();
    }

}
