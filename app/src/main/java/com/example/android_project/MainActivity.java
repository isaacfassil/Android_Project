package com.example.android_project;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private TextView textViewResult;
    private Button buttonRock, buttonPaper, buttonScissors;
    private String[] choices = {"Rock", "Paper", "Scissors"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // links to your layout

        // Link views from content_main.xml
        textViewResult = findViewById(R.id.textViewResult);
        buttonRock = findViewById(R.id.buttonRock);
        buttonPaper = findViewById(R.id.buttonPaper);
        buttonScissors = findViewById(R.id.buttonScissors);

        // Set click listeners
        buttonRock.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                play("Rock");
            }
        });

        buttonPaper.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                play("Paper");
            }
        });

        buttonScissors.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                play("Scissors");
            }
        });
    }

    private void play(String userChoice) {
        // Pick computer choice randomly
        String computerChoice = choices[new java.util.Random().nextInt(choices.length)];

        // Use GameLogic to get the result
        String result = GameLogic.getResult(userChoice, computerChoice);

        // Display result
        textViewResult.setText(result);
    }
}
