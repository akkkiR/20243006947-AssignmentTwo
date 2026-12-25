package com.example.a20243006947_assignmenttwo;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Post-game screen where the player sees their score and submits a name
 * and avatar colour. The submission logic is added in a later step.
 */
public class PlayerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);
    }
}