package org.palmti.service;

import org.palmti.model.Choices;
import org.palmti.model.ChoicesExt;
import org.palmti.model.Player;
import org.palmti.model.strategy.Strategy;

import java.awt.*;
import java.util.*;
import java.util.List;

public class TournamentHelper {
    public static Optional<Player> getResult1v1(Map<Player, Strategy> playerStrategies) {
        Map<Player, Choices> choices = new HashMap<>();
        if (playerStrategies.size() != 2) {
            throw new IllegalArgumentException("Only 2 players are allowed");
        }
        playerStrategies.forEach((player, strategy) ->
                choices.put(player, strategy.pickChoice())
        );
        return MatchResolver.resolveTwoPlayerMatch(choices);
    }

    public static Player playTournament(Map<Player, Strategy> playerStrategies) {
        List<Player> players = new ArrayList<>(playerStrategies.keySet());
        int playerCount = players.size();
        int exponent = (playerCount <= 1) ? 0 : 32 - Integer.numberOfLeadingZeros(playerCount - 1);
        int bracketSize = 1 << exponent;

        players.addAll(Collections.nCopies(bracketSize - players.size(), null));
        int roundNumber = exponent;


        while (players.size() > 1) {
            System.out.println("=== Runde " + roundNumber + " ===");
            List<Player> nextRound = new ArrayList<>();

            int gamesInRound = players.size() / 2;

            for (int i = 0; i < gamesInRound; i++) {
                Player p1 = players.get(i);
                Player p2 = players.get(i + gamesInRound);
                if (p2 == null) {
                    nextRound.add(p1);
                    System.out.println("Spiel " + (i + 1) + ": "
                            + p1.name() + "proceeds withou match");
                    continue;

                }
                System.out.println("Spiel " + (i + 1) + ": "
                        + p1.name() + " vs " + p2.name());
                var curentMap = new HashMap<Player, Strategy>();
                curentMap.put(p1, playerStrategies.get(p1));
                curentMap.put(p2, playerStrategies.get(p2));
                Optional<Player> winner = Optional.empty();
                while (winner.isEmpty()) {
                    winner = getResult1v1(curentMap);
                }
                nextRound.add(winner.get());
            }

            players = nextRound;
            roundNumber--;

        }
        return players.get(0);
    }


    public static Optional<Player> playFree4All(Map<Player, Strategy> playerStrategies, int maxRounds) {
        if (playerStrategies == null || playerStrategies.isEmpty()) {
            return Optional.empty();
        }
        if (maxRounds <= 0) {
            throw new IllegalArgumentException("maxRounds must be > 0");
        }

        List<Player> remainingPlayers = new ArrayList<>(playerStrategies.keySet());
        int round = 1;

        while (remainingPlayers.size() > 1 && round <= maxRounds) {
            System.out.println("=== Free4All Runde " + round + " ===");

            Map<ChoicesExt, List<Player>> playersByChoice = new EnumMap<>(ChoicesExt.class);

            for (Player player : remainingPlayers) {
                Strategy strategy = playerStrategies.get(player);
                if (strategy == null) {
                    throw new IllegalStateException("No strategy found for player " + player.name());
                }

                ChoicesExt choice = ChoicesExt.LIZARD;// TODO: adjust for ChopicesExt strategy.pickChoice();
                playersByChoice.computeIfAbsent(choice, c -> new ArrayList<>()).add(player);
            }

            for (Map.Entry<ChoicesExt, List<Player>> entry : playersByChoice.entrySet()) {
                System.out.println(entry.getKey() + " -> " + entry.getValue().stream().map(Player::name).toList());
            }

            Optional<ChoicesExt> winningChoice = MatchResolver.resolveFreeForAllWinningMask(playersByChoice.keySet());

            if (winningChoice.isEmpty()) {
                System.out.println("-> Draw: alle bleiben im Spiel");
            } else {
                ChoicesExt winnerChoice = winningChoice.get();
                System.out.println("-> Winning choice: " + winnerChoice);
                remainingPlayers = new ArrayList<>(playersByChoice.get(winnerChoice));
            }

            round++;
        }

        if (remainingPlayers.size() == 1) {
            return Optional.of(remainingPlayers.getFirst());
        }

        return Optional.empty();
    }
}
