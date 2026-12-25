package com.example.a20243006947_assignmenttwo;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

/**
 * Post-game screen.
 * Shows the final score, lets the player enter a name and choose one of six
 * avatar colours, then adds the result to the leaderboard and opens the
 * LeaderboardActivity.
 */
public class PlayerActivity extends AppCompatActivity {

    /** Intent extra used by GameLogic to pass the player's final score here. */
    public static final String EXTRA_FINAL_SCORE =
            "com.example.a20243006947_assignmenttwo.extra.FINAL_SCORE";

    private TextView tv_playerscore;
    private EditText et_playername;
    private RadioGroup rg_avatar;
    private int finalScore;
    private Leaderboard leaderboardInstance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        // Bind the views defined in activity_player.xml.
        tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        rg_avatar = findViewById(R.id.rg_avatar);

        // Retrieve the score passed over by GameLogic when the game ended.
        finalScore = getIntent().getIntExtra(EXTRA_FINAL_SCORE, 0);
        tv_playerscore.setText(getString(R.string.score_format, finalScore));

        leaderboardInstance = Leaderboard.getInstance();
    }

    /**
     * Called by the Submit button (wired up through android:onClick in
     * activity_player.xml).
     *
     * <p>Checks that a name and avatar colour have been provided, creates a
     * {@link Player}, adds it to the leaderboard and moves on to the
     * LeaderboardActivity. This Activity is finished so that pressing Back on
     * the leaderboard returns to MainActivity (as shown in the UML state
     * diagram).</p>
     *
     * @param view the clicked Submit button
     */
    public void onclickSubmit(View view) {
        String playerName = et_playername.getText().toString().trim();
        if (playerName.isEmpty()) {
            Toast.makeText(this, R.string.error_name_required, Toast.LENGTH_SHORT).show();
            et_playername.requestFocus();
            return;
        }

        int avatarResourceId = getSelectedAvatarResource();
        if (avatarResourceId == 0) {
            Toast.makeText(this, R.string.error_avatar_required, Toast.LENGTH_SHORT).show();
            return;
        }

        Drawable avatar = ContextCompat.getDrawable(this, avatarResourceId);
        Player newPlayer = new Player(playerName, avatar, finalScore);
        leaderboardInstance.updateLeaderboard(newPlayer);

        startActivity(new Intent(this, LeaderboardActivity.class));
        // Remove this screen from the back stack: Back from the leaderboard
        // must go straight to MainActivity.
        finish();
    }

    /**
     * Maps the checked radio button in the avatar RadioGroup to its drawable
     * resource.
     *
     * @return the drawable id for the chosen colour, or 0 if nothing is checked
     */
    private int getSelectedAvatarResource() {
        int checkedId = rg_avatar.getCheckedRadioButtonId();
        if (checkedId == R.id.rb_grey) {
            return R.drawable.img_grey_mole;
        } else if (checkedId == R.id.rb_blue) {
            return R.drawable.img_blue_mole;
        } else if (checkedId == R.id.rb_orange) {
            return R.drawable.img_orange_mole;
        } else if (checkedId == R.id.rb_green) {
            return R.drawable.img_green_mole;
        } else if (checkedId == R.id.rb_purple) {
            return R.drawable.img_purple_mole;
        } else if (checkedId == R.id.rb_pink) {
            return R.drawable.img_pink_mole;
        }
        return 0;
    }
}