package com.example.a20243006947_assignmenttwo;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/**
 * Displays the top five scores from the {@link Leaderboard}.
 * Each of the five rows in activity_leaderboard.xml shows the player's avatar,
 * name and score; unused rows are hidden.
 */
public class LeaderboardActivity extends AppCompatActivity {

    // Resource ids of the five rows defined in activity_leaderboard.xml.
    private static final int[] AVATAR_IDS = {
            R.id.iv_leaderboard_avatar1, R.id.iv_leaderboard_avatar2,
            R.id.iv_leaderboard_avatar3, R.id.iv_leaderboard_avatar4,
            R.id.iv_leaderboard_avatar5
    };
    private static final int[] NAME_IDS = {
            R.id.tv_leaderboard_name1, R.id.tv_leaderboard_name2,
            R.id.tv_leaderboard_name3, R.id.tv_leaderboard_name4,
            R.id.tv_leaderboard_name5
    };
    private static final int[] SCORE_IDS = {
            R.id.tv_leaderboard_score1, R.id.tv_leaderboard_score2,
            R.id.tv_leaderboard_score3, R.id.tv_leaderboard_score4,
            R.id.tv_leaderboard_score5
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);
        displayLeaderboard();
    }

    /**
     * Fills the five rows with the players currently stored in the
     * Leaderboard singleton, hiding rows that have no player yet.
     */
    private void displayLeaderboard() {
        ArrayList<Player> players = Leaderboard.getInstance().getLeaderboard();

        for (int i = 0; i < AVATAR_IDS.length; i++) {
            ImageView avatarView = findViewById(AVATAR_IDS[i]);
            TextView nameView = findViewById(NAME_IDS[i]);
            TextView scoreView = findViewById(SCORE_IDS[i]);
            View row = (View) avatarView.getParent();

            if (i < players.size()) {
                Player player = players.get(i);
                Drawable avatar = player.getPlayerAvatar();

                row.setVisibility(View.VISIBLE);
                avatarView.setImageDrawable(avatar);
                nameView.setText(getString(R.string.leaderboard_player_format,
                        player.getPlayerName()));
                scoreView.setText(String.valueOf(player.getPlayerScore()));
            } else {
                row.setVisibility(View.GONE);
            }
        }
    }
}