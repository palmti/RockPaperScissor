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

    private Optional<Player> playMatch(Map<Player, Strategy> playerStrategies) {
        Map<Player, Choices> choices = new HashMap<>();
        playerStrategies.forEach((player, strategy) ->
                choices.put(player, strategy.pickChoice())
        );
        return MatchResolver.resolveTwoPlayerMatch(choices);
    }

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
}

