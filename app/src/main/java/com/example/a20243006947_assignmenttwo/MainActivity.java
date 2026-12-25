package com.example.a20243006947_assignmenttwo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Entry point of the Whack-a-Mole application.
 * Lets the player start a game or open the leaderboard.
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    /**
     * Called by the "Play Game" button (wired up through android:onClick
     * in activity_main.xml). Opens the game screen.
     */
    public void onClickPlay(View view) {
        startActivity(new Intent(this, GameActivity.class));
    }

    /**
     * Called by the "Leaderboard" button (wired up through android:onClick
     * in activity_main.xml). Opens the leaderboard screen.
     */
    public void onClickLeaderboard(View view) {
        startActivity(new Intent(this, LeaderboardActivity.class));
    }
}