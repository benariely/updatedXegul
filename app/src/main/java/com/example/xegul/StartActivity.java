package com.example.xegul;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class StartActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_start);

        EditText etPlayer1 = findViewById(R.id.etPlayer1Name);
        EditText etPlayer2 = findViewById(R.id.etPlayer2Name);
        Button btnStartGame = findViewById(R.id.button);

        btnStartGame.setOnClickListener(v -> {
            String player1 = etPlayer1.getText().toString();
            String player2 = etPlayer2.getText().toString();

            Intent intent = new Intent(StartActivity.this, MainActivity.class);
            intent.putExtra("player1", player1);
            intent.putExtra("player2", player2);
            startActivity(intent);
        });


        }
    private void startTimer() {
        ThreadExample threadExample = new ThreadExample();
        threadExample.start();
    }

}