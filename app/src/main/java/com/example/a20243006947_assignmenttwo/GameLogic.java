package com.example.a20243006947_assignmenttwo;

import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

/**
 * Contains all of the Whack-a-Mole gameplay rules.
 *
 * <p>The game runs for {@link #GAME_DURATION} milliseconds. While it is
 * running, a Handler loop shows a mole in a random hole once every
 * {@link #MOLE_DISPLAY_TIME} milliseconds. Tapping the visible mole adds one
 * point; tapping an empty hole does nothing. When the countdown finishes the
 * mole loop is stopped and the player is taken to the PlayerActivity with
 * their final score.</p>
 */
public class GameLogic {

    /** How long, in milliseconds, each mole stays visible (one game-loop tick). */
    private static final long MOLE_DISPLAY_TIME = 1000L;
    /** Total length of a game, in milliseconds. */
    private static final long GAME_DURATION = 30000L;

    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex;
    private Handler moleHandler;
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;
    private Random random;
    private ArrayList<Mole> moles;
    private TextView scoreTextView;
    private TextView timerTextView;
    private boolean isGameRunning;
    private Context context;

    /**
     * Builds the game logic and links the nine hole ImageViews to the model.
     * A click listener is attached to every hole so that tapping the hole
     * holding the visible mole counts as a hit.
     *
     * @param context    the calling Activity, used to load strings and start screens
     * @param moleViews  the nine hole ImageViews in grid order (index 0 to 8)
     * @param scoreText  TextView that displays the score
     * @param timerText  TextView that displays the remaining time
     */
    public GameLogic(Context context, ArrayList<ImageView> moleViews,
                     TextView scoreText, TextView timerText) {
        this.context = context;
        this.scoreTextView = scoreText;
        this.timerTextView = timerText;
        this.random = new Random();
        this.moleHandler = new Handler(Looper.getMainLooper());
        this.currentMoleIndex = -1;
        this.currentScore = 0;
        this.timeRemaining = (int) (GAME_DURATION / 1000);
        this.isGameRunning = false;

        this.moles = new ArrayList<>();
        for (int i = 0; i < moleViews.size(); i++) {
            final int index = i;
            ImageView holeView = moleViews.get(i);
            moles.add(new Mole(index, holeView));
            holeView.setOnClickListener(view -> onMoleTapped(index));
        }
    }

    /**
     * Starts a new game: resets the score and timer text, starts the
     * countdown and begins the mole loop.
     */
    public void startGame() {
        if (isGameRunning) {
            return;
        }
        isGameRunning = true;
        currentScore = 0;
        currentMoleIndex = -1;
        timeRemaining = (int) (GAME_DURATION / 1000);

        updateScoreText();
        updateTimerText();
        startTimer();
        startMoleLoop();
    }

    /**
     * Starts the 30 second countdown, ticking once per second.
     * When it finishes the game ends and the player moves to PlayerActivity.
     */
    public void startTimer() {
        gameTimer = new CountDownTimer(GAME_DURATION, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                // Round up so the timer starts at 30 and reaches 1 before finishing.
                timeRemaining = (int) Math.ceil(millisUntilFinished / 1000.0);
                updateTimerText();
            }

            @Override
            public void onFinish() {
                timeRemaining = 0;
                updateTimerText();
                endGame();
            }
        }.start();
    }

    /**
     * Starts the repeating game loop. On each tick any visible mole is hidden
     * and a new mole is shown in a random hole, then the loop re-posts itself
     * with a delay of MOLE_DISPLAY_TIME milliseconds.
     */
    private void startMoleLoop() {
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                if (!isGameRunning) {
                    return;
                }
                hideMole();
                showMole(pickRandomMoleIndex());
                moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
            }
        };
        moleHandler.post(moleRunnable);
    }

    /**
     * Removes the pending mole loop callbacks so no more moles appear.
     */
    private void stopMoleLoop() {
        if (moleHandler != null && moleRunnable != null) {
            moleHandler.removeCallbacks(moleRunnable);
        }
    }

    /**
     * Picks the index of the hole for the next mole. The same hole is never
     * chosen twice in a row, so the mole always appears to move.
     *
     * @return a random hole index between 0 and 8
     */
    private int pickRandomMoleIndex() {
        int index = random.nextInt(moles.size());
        if (moles.size() > 1 && index == currentMoleIndex) {
            // Shift to one of the other holes.
            index = (index + 1 + random.nextInt(moles.size() - 1)) % moles.size();
        }
        return index;
    }

    /**
     * Shows the mole in the hole with the given index.
     *
     * @param index hole index between 0 and 8
     */
    private void showMole(int index) {
        if (index < 0 || index >= moles.size()) {
            return;
        }
        currentMoleIndex = index;
        Mole mole = moles.get(index);
        mole.setVisible(true);
        mole.getImageView().setImageResource(R.drawable.img_with_mole);
    }

    /**
     * Hides every visible mole and resets the hole images to the empty state.
     */
    private void hideMole() {
        for (Mole mole : moles) {
            if (mole.isVisible()) {
                mole.setVisible(false);
                mole.getImageView().setImageResource(R.drawable.img_without_mole);
            }
        }
        currentMoleIndex = -1;
    }

    /**
     * Refreshes the score TextView from {@link #currentScore}.
     */
    private void updateScoreText() {
        scoreTextView.setText(context.getString(R.string.score_format, currentScore));
    }

    /**
     * Refreshes the timer TextView from {@link #timeRemaining}.
     */
    private void updateTimerText() {
        timerTextView.setText(context.getString(R.string.timer_format, timeRemaining));
    }

    /**
     * Handles a tap on a hole. A point is scored only if the game is still
     * running and the tapped hole is the one currently showing a mole; the
     * mole is then hidden immediately so it cannot be scored twice.
     *
     * @param index the tapped hole index
     */
    private void onMoleTapped(int index) {
        if (!isGameRunning || index != currentMoleIndex) {
            return;
        }
        Mole mole = moles.get(index);
        if (!mole.isVisible()) {
            return;
        }

        currentScore++;
        updateScoreText();

        mole.setVisible(false);
        mole.getImageView().setImageResource(R.drawable.img_without_mole);
        currentMoleIndex = -1;
    }

    /**
     * Ends the game: stops the timer and mole loop, clears the board and opens
     * the PlayerActivity, passing the final score in the Intent.
     */
    private void endGame() {
        isGameRunning = false;
        stopMoleLoop();
        hideMole();

        Intent intent = new Intent(context, PlayerActivity.class);
        intent.putExtra(PlayerActivity.EXTRA_FINAL_SCORE, currentScore);
        context.startActivity(intent);
    }

    /**
     * Stops the timer and the mole loop without navigating anywhere.
     * Called by GameActivity when it is destroyed, so pending callbacks from
     * an abandoned game cannot keep running.
     */
    public void stopGame() {
        isGameRunning = false;
        stopMoleLoop();
        if (gameTimer != null) {
            gameTimer.cancel();
            gameTimer = null;
        }
        hideMole();
    }

    /**
     * Returns the player's score so far (or their final score once the game ends).
     */
    public int getCurrentScore() {
        return currentScore;
    }
}