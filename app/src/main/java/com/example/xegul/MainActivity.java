package com.example.xegul;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private tictactoe tic = new tictactoe();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void move(View view) {
        String move = (String)view.getTag();
        int row = move.charAt(0) - '0';
        int col = move.charAt(1) - '0';
        if(tic.isAvailable(row,col) && !tic.checkWin()){
            int player = tic.GetPlayer();
            tic.makeMove(row,col);
            Button button = findViewById(view.getId());
            if(player == 1){
                button.setText("X");
            }
            if(player == -1){
                button.setText("O");
            }
        }
        if (tic.checkWin())
        {
            String player1 = getIntent().getStringExtra("player1");
            String player2 = getIntent().getStringExtra("player2");
            if(tic.getCurrentPlayer() == 1)

                Toast.makeText(this, "Winner is " + player2, Toast.LENGTH_SHORT).show();
            else
            Toast.makeText(this, "Winner is " + player1, Toast.LENGTH_SHORT).show();


        }
        else if (tic.isTie())
        {
            Toast.makeText(this, "Tie", Toast.LENGTH_SHORT).show();
            tic.reset();
        }

    }

    public void reset(View view) {
        tic.reset();
        Button button = findViewById(R.id.button00);
        button.setText("");
        button = findViewById(R.id.button01);
        button.setText("");
        button = findViewById(R.id.button02);
        button.setText("");
        button = findViewById(R.id.button10);
        button.setText("");
        button = findViewById(R.id.button11);
        button.setText("");
        button = findViewById(R.id.button12);
        button.setText("");
        button = findViewById(R.id.button20);
        button.setText("");
        button = findViewById(R.id.button21);
        button.setText("");
        button = findViewById(R.id.button22);
        button.setText("");

    }
}