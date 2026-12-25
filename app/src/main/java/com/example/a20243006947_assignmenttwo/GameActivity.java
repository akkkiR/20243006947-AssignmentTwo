package com.example.a20243006947_assignmenttwo;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/**
 * Game screen of Whack-a-Mole.
 * Collects the nine hole ImageViews and the two TextViews from
 * activity_game.xml, hands them to a {@link GameLogic} instance and starts
 * a new 30 second game.
 */
public class GameActivity extends AppCompatActivity {

    private GameLogic gameLogic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        TextView timerTextView = findViewById(R.id.tv_timer_text);
        TextView scoreTextView = findViewById(R.id.tv_score_text);

        // Collect the nine mole holes in grid order: 01 (top-left) to 09 (bottom-right).
        ArrayList<ImageView> moleViews = new ArrayList<>();
        moleViews.add(findViewById(R.id.iv_without_mole_01));
        moleViews.add(findViewById(R.id.iv_without_mole_02));
        moleViews.add(findViewById(R.id.iv_without_mole_03));
        moleViews.add(findViewById(R.id.iv_without_mole_04));
        moleViews.add(findViewById(R.id.iv_without_mole_05));
        moleViews.add(findViewById(R.id.iv_without_mole_06));
        moleViews.add(findViewById(R.id.iv_without_mole_07));
        moleViews.add(findViewById(R.id.iv_without_mole_08));
        moleViews.add(findViewById(R.id.iv_without_mole_09));

        gameLogic = new GameLogic(this, moleViews, scoreTextView, timerTextView);
        gameLogic.startGame();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (gameLogic != null) {
            // Cancel the timer and mole loop so nothing continues after the
            // screen has been left (e.g. the player pressed Back mid-game).
            gameLogic.stopGame();
        }
    }
}