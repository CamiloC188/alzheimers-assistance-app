package com.example.memblu11;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Collections;

public class JuegoParejas extends AppCompatActivity {

    private ArrayList<Integer> cardValues;
    private Button firstSelectedCard;
    private int firstCardValue;
    private boolean isFlipping = false;
    private int pairsFound = 0;
    private int score = 0;
    private int failedAttempts = 0;
    private int level = 1;
    private int pairsPerLevel = 2;

    private TextView scoreTextView, levelTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_juego_parejas);

        scoreTextView = findViewById(R.id.scoreTextView);
        levelTextView = findViewById(R.id.levelTextView);

        initializeGame();

        Button restartButton = findViewById(R.id.restartButton);
        restartButton.setOnClickListener(view -> resetGame());

        ImageView imageViewBack = findViewById(R.id.imageView7);
        imageViewBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Termina la actividad actual y regresa a la anterior
            }
        });
    }

    private void initializeGame() {
        GridLayout gridLayout = findViewById(R.id.gridLayout);
        gridLayout.removeAllViews();
        cardValues = new ArrayList<>();
        firstSelectedCard = null;
        isFlipping = false;
        pairsFound = 0;
        failedAttempts = 0;

        int totalCards = pairsPerLevel * 2;
        gridLayout.setColumnCount((int) Math.sqrt(totalCards));

        for (int i = 1; i <= pairsPerLevel; i++) {
            cardValues.add(i);
            cardValues.add(i);
        }
        Collections.shuffle(cardValues);

        final ArrayList<Button> allCards = new ArrayList<>();
        for (int i = 0; i < totalCards; i++) {
            Button cardButton = new Button(this);
            cardButton.setTag(cardValues.get(i));
            cardButton.setText("?");
            cardButton.setTextSize(40);
            cardButton.setTextColor(Color.WHITE);

            // Fondo redondeado y color
            GradientDrawable drawable = new GradientDrawable();
            drawable.setShape(GradientDrawable.RECTANGLE);
            drawable.setColor(Color.parseColor("#567e66"));
            drawable.setCornerRadius(20f);
            cardButton.setBackground(drawable);

            cardButton.setOnClickListener(view -> onCardClick((Button) view));

            GridLayout.LayoutParams params = new GridLayout.LayoutParams();
            params.width = 0;
            params.height = 0;
            params.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
            params.rowSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
            params.setMargins(8, 8, 8, 8);
            cardButton.setLayoutParams(params);

            gridLayout.addView(cardButton);
            allCards.add(cardButton);
        }

        for (Button card : allCards) {
            int cardValue = (int) card.getTag();
            card.setText(String.valueOf(cardValue));
        }

        Handler handler = new Handler();
        handler.postDelayed(() -> {
            for (Button card : allCards) {
                card.setText("?");
            }
        }, 4000);

        updateScoreAndLevel();
    }

    private void onCardClick(Button card) {
        if (isFlipping || card == firstSelectedCard || card.getText().toString().matches("\\d+")) return;

        int cardValue = (int) card.getTag();
        card.setText(String.valueOf(cardValue));

        if (firstSelectedCard == null) {
            firstSelectedCard = card;
            firstCardValue = cardValue;
        } else {
            isFlipping = true;
            if (firstCardValue == cardValue) {
                firstSelectedCard.setEnabled(false);
                card.setEnabled(false);
                pairsFound++;
                score += 10;
                resetTurn();
                if (pairsFound == pairsPerLevel) {
                    level++;
                    pairsPerLevel += 2;
                    Toast.makeText(this, "¡Nivel completado!", Toast.LENGTH_SHORT).show();
                    initializeGame();
                }
            } else {
                score -= 5;
                failedAttempts++;
                if (failedAttempts >= 5) {
                    Toast.makeText(this, "¡Has perdido!", Toast.LENGTH_LONG).show();
                    finish();
                    return;
                }
                Handler handler = new Handler();
                handler.postDelayed(() -> {
                    firstSelectedCard.setText("?");
                    card.setText("?");
                    resetTurn();
                }, 1000);
            }
        }
        updateScoreAndLevel();
    }

    private void updateScoreAndLevel() {
        scoreTextView.setText("Puntaje: " + score);
        levelTextView.setText("Nivel: " + level);
    }

    private void resetTurn() {
        firstSelectedCard = null;
        isFlipping = false;
    }

    private void resetGame() {
        score = 0;
        failedAttempts = 0;
        level = 1;
        pairsPerLevel = 2;
        initializeGame();
    }
}
