package ru.netology;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GameTest {
    private Game game;
    private Player alice;
    private Player bob;
    private Player charlie;

    @BeforeEach
    void setUp() {
        game = new Game();
        alice = new Player(1, "Alice", 100);
        bob = new Player(2, "Bob", 80);
        charlie = new Player(3, "Charlie", 100);
    }

    @Test
    void registrationWorks() {
        game.register(alice);
        game.register(bob);

        int result = game.round("Alice", "Bob");
        assertEquals(1, result);  // Алиса сильнее, значит победа
    }

    @Test
    void firstNotRegistered() {
        game.register(bob);

        int result = game.round("Alice", "Bob");
        assertEquals(-1, result);  // -1 означает, что первый игрок не зарегистрирован
    }

    @Test
    void secondNotRegistered() {
        game.register(alice);

        int result = game.round("Alice", "Bob");
        assertEquals(-2, result);  // -2 означает, что второй игрок не зарегистрирован
    }

    @Test
    void bothNotRegistered() {
        int result = game.round("Alice", "Bob");
        assertEquals(-1, result);  // -1 означает, что первый игрок не зарегистрирован
    }

    @Test
    void firstWins() {
        game.register(alice);
        game.register(bob);

        int result = game.round("Alice", "Bob");
        assertEquals(1, result);
    }

    @Test
    void secondWins() {
        game.register(alice);
        game.register(bob);

        int result = game.round("Bob", "Alice");
        assertEquals(2, result);
    }

    @Test
    void draw() {
        game.register(alice);
        game.register(charlie);

        int result = game.round("Alice", "Charlie");
        assertEquals(0, result);
    }

    @Test
    void manyPlayers() {
        Player david = new Player(4, "David", 50);

        game.register(alice);
        game.register(bob);
        game.register(charlie);
        game.register(david);

        assertEquals(1, game.round("Alice", "Bob"));
        assertEquals(2, game.round("Bob", "Charlie"));
        assertEquals(0, game.round("Alice", "Charlie"));
        assertEquals(-1, game.round("Eve", "Alice"));
    }
}