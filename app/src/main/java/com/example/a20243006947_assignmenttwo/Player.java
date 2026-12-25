package com.example.a20243006947_assignmenttwo;

import android.graphics.drawable.Drawable;

/**
 * Immutable record of one player's result: their name, chosen avatar and score.
 */
public class Player {

    private final String playerName;
    private final Drawable playerAvatar;
    private final int playerScore;

    /**
     * Creates a player entry for the leaderboard.
     *
     * @param name   the name entered by the player
     * @param avatar the avatar image chosen by the player
     * @param score  the player's final score
     */
    public Player(String name, Drawable avatar, int score) {
        this.playerName = name;
        this.playerAvatar = avatar;
        this.playerScore = score;
    }

    public String getPlayerName() {
        return playerName;
    }

    public Drawable getPlayerAvatar() {
        return playerAvatar;
    }

    public int getPlayerScore() {
        return playerScore;
    }
}