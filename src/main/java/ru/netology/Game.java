package ru.netology;

import java.util.HashMap;
import java.util.Map;

public class Game {
    private final Map<String, Player> players = new HashMap<>();

    public void register(Player player) {
        players.put(player.getName(), player);
    }

    public int round(String playerName1, String playerName2) {
        Player player1 = players.get(playerName1);
        Player player2 = players.get(playerName2);

        if (player1 == null) {
            return -1;  // -1 означает, что первый игрок не зарегистрирован
        }
        if (player2 == null) {
            return -2;  // -2 означает, что второй игрок не зарегистрирован
        }

        int strength1 = player1.getStrength();
        int strength2 = player2.getStrength();

        if (strength1 > strength2) {
            return 1;
        } else if (strength1 < strength2) {
            return 2;
        } else {
            return 0;
        }
    }
}