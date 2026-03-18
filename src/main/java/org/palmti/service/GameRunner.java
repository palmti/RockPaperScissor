package org.palmti.service;

import org.palmti.model.Player;
import org.palmti.model.PlayerStats;
import org.palmti.model.Choices;
import org.palmti.model.strategy.Strategy;
import org.palmti.model.strategy.StrategyRepo;
import org.palmti.model.strategy.StrategyType;

import java.util.*;
import java.util.stream.Collectors;

public class GameRunner {
    private final StrategyRepo strategyRepo = new StrategyRepo();

    public void runSimulation() {
        Map<Player, Strategy> playersWithStrategies = initializePlayerStrategyMap();
        Map<Player, PlayerStats> playersWithResultsMap = initializeEvaluationMap(playersWithStrategies);

        for (int i = 0; i < 100; i++) {
            Optional<Player> winner = playMatch(playersWithStrategies);


            playersWithStrategies.keySet().forEach(player -> {
                PlayerStats current = playersWithResultsMap.get(player);
                if (winner.isEmpty()) {
                    playersWithResultsMap.put(player, current.addDraw());
                } else if (winner.get().equals(player)) {
                    playersWithResultsMap.put(player, current.addWin());
                } else {
                    playersWithResultsMap.put(player, current.addLoss());
                }
            });
        }
        playersWithResultsMap.forEach((player, playerStats)
                -> System.out.printf("Player  %s : %s%n", player.name(), playerStats));
    }

    private Map<Player, PlayerStats> initializeEvaluationMap(Map<Player, Strategy> playerStrategies) {
        return playerStrategies.keySet().stream()
                .collect(Collectors.toMap(p -> p, p -> new PlayerStats(0, 0, 0)));
    }

    /**
     * hardcoded extend with player repo f.e.
     */
    private Map<Player, Strategy> initializePlayerStrategyMap() {
        Map<Player, Strategy> playerStrategies = new HashMap<>();
        Player player1 = new Player("A");
        Strategy strat1 = strategyRepo.get(StrategyType.PAPER);
        playerStrategies.put(player1, strat1);

        Player player2 = new Player("B");
        Strategy strat2 = strategyRepo.get(StrategyType.RANDOM);
        playerStrategies.put(player2, strat2);
        return playerStrategies;
    }

    private Optional<Player> playMatch(Map<Player, Strategy> playerStrategies) {
        Map<Player, Choices> choices = new HashMap<>();
        playerStrategies.forEach((player, strategy) ->
                choices.put(player, strategy.pickChoice())
        );
        return resolveTwoPlayerMatch(choices);
    }

    private Optional<Player> resolveTwoPlayerMatch(Map<Player, Choices> playerChoices) {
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

