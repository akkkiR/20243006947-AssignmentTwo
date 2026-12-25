package com.example.a20243006947_assignmenttwo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Singleton that keeps the top scores for the game.
 * The list is kept sorted from highest to lowest score and is capped at
 * {@link #MAX_LEADERBOARD_SIZE} entries.
 */
public class Leaderboard {

    private static Leaderboard leaderboardInstance;
    private final ArrayList<Player> leaderboard;
    private static final int MAX_LEADERBOARD_SIZE = 5;

    /** Private constructor: instances are obtained through {@link #getInstance()}. */
    private Leaderboard() {
        leaderboard = new ArrayList<>();
    }

    /**
     * Returns the single shared Leaderboard instance, creating it on first use.
     */
    public static Leaderboard getInstance() {
        if (leaderboardInstance == null) {
            leaderboardInstance = new Leaderboard();
        }
        return leaderboardInstance;
    }

    /**
     * Adds a new player to the leaderboard, re-sorts the list by score
     * (highest first) and discards any entries outside the top five.
     *
     * @param newPlayer the player to add
     */
    public void updateLeaderboard(Player newPlayer) {
        leaderboard.add(newPlayer);

        // Collections.sort is stable, so players on the same score keep the
        // order in which they were added (earlier result stays ahead).
        Collections.sort(leaderboard, (first, second) ->
                Integer.compare(second.getPlayerScore(), first.getPlayerScore()));

        while (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard.remove(leaderboard.size() - 1);
        }
    }

    /**
     * Returns the current leaderboard entries, highest score first.
     */
    public ArrayList<Player> getLeaderboard() {
        return leaderboard;
    }
}