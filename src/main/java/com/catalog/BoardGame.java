package com.catalog;

public class BoardGame {
    private String name;
    private String publisher;
    private int minPlayers;
    private int maxPlayers;

    public BoardGame(String name, String publisher, int minPlayers, int maxPlayers) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        if (minPlayers <= 0 || maxPlayers < minPlayers) {
            throw new IllegalArgumentException("Invalid player count");
        }
        
        this.name = name;
        this.publisher = publisher;
        this.minPlayers = minPlayers;
        this.maxPlayers = maxPlayers;
    }

    // Getters
    public String getName() { return name; }
    public String getPublisher() { return publisher; }
    public int getMinPlayers() { return minPlayers; }
    public int getMaxPlayers() { return maxPlayers; }
}