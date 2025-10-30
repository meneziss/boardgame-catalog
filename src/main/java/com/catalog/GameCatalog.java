package com.catalog;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class GameCatalog {
    
    private final List<BoardGame> games;

    public GameCatalog() {
        this.games = new ArrayList<>();
    }

    public boolean addGame(BoardGame game) {
        if (game == null) {
            throw new IllegalArgumentException("Game cannot be null");
        }
        if (findGameByName(game.getName()).isPresent()) {
            return false;
        }
        return this.games.add(game);
    }

    public boolean removeGame(String gameName) {
        if (gameName == null) {
            return false;
        }
        return this.games.removeIf(game -> game.getName().equalsIgnoreCase(gameName));
    }

    public Optional<BoardGame> findGameByName(String name) {
        return this.games.stream()
                .filter(game -> game.getName().equalsIgnoreCase(name))
                .findFirst();
    }

    public List<BoardGame> findGamesByPlayerCount(int playerCount) {
        return this.games.stream()
                .filter(game -> playerCount >= game.getMinPlayers() && playerCount <= game.getMaxPlayers())
                .collect(Collectors.toList());
    }

    public int getTotalGames() {
        return this.games.size();
    }
}