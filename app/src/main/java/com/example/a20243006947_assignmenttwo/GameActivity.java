package com.example.a20243006947_assignmenttwo;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Game screen. For now it only inflates the layout; the gameplay logic
 * (GameLogic) is wired up in a later step.
 */
public class GameActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);
    }
}