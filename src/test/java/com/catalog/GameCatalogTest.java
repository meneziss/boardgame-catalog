package com.catalog;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

public class GameCatalogTest {

    private GameCatalog catalog;
    private BoardGame catan;
    private BoardGame wingspan;

    @BeforeEach
    void setUp() {
        catalog = new GameCatalog();
        catan = new BoardGame("Catan", "Devir", 3, 4);
        wingspan = new BoardGame("Wingspan", "Stonemaier", 1, 5);
    }

    @Test
    void testAddGameSuccessfully() {
        assertTrue(catalog.addGame(catan));
        assertEquals(1, catalog.getTotalGames());
    }

    @Test
    void testAddNullGame() {
        assertThrows(IllegalArgumentException.class, () -> {
            catalog.addGame(null);
        });
    }

    @Test
    void testAddDuplicateGame() {
        assertTrue(catalog.addGame(catan));
        assertFalse(catalog.addGame(catan));
        assertEquals(1, catalog.getTotalGames());
    }

    @Test
    void testRemoveGame() {
        catalog.addGame(catan);
        assertTrue(catalog.removeGame("Catan"));
        assertEquals(0, catalog.getTotalGames());
    }

    @Test
    void testFindGameByName() {
        catalog.addGame(catan);
        Optional<BoardGame> found = catalog.findGameByName("catan");
        assertTrue(found.isPresent());
        assertEquals("Catan", found.get().getName());
    }

    @Test
    void testFindGameByPlayerCount() {
        catalog.addGame(catan);    // 3-4 players
        catalog.addGame(wingspan); // 1-5 players

        List<BoardGame> gamesForFourPlayers = catalog.findGamesByPlayerCount(4);
        assertEquals(2, gamesForFourPlayers.size());

        List<BoardGame> gamesForTenPlayers = catalog.findGamesByPlayerCount(10);
        assertEquals(0, gamesForTenPlayers.size());
    }
}