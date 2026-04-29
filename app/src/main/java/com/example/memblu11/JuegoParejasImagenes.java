package com.example.memblu11;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class JuegoParejasImagenes extends AppCompatActivity {

    private GridLayout gridLayout;
    private List<Integer> cardImages;
    private int[] selectedCards = {-1, -1}; // Índices de las cartas seleccionadas
    private int score = 0;
    private int attempts = 0;
    private int currentLevel = 1; // Nivel inicial
    private TextView levelTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_juego_imagenes);

        gridLayout = findViewById(R.id.gridLayout);
        levelTextView = findViewById(R.id.levelTextView); // Asegúrate de tener este TextView en el XML
        cardImages = loadCardImages();
        setupGame(currentLevel * 2); // Comienza con 2 pares en el nivel 1

        ImageView imageViewBack = findViewById(R.id.imageView7);
        imageViewBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Termina la actividad actual y regresa a la anterior
            }
        });
    }

    private List<Integer> loadCardImages() {
        return Arrays.asList(
                R.drawable.card1, R.drawable.card2,
                R.drawable.card3, R.drawable.card4,
                R.drawable.card5, R.drawable.card6,
                R.drawable.card7, R.drawable.card8
                // Agrega más imágenes según sea necesario
        );
    }

    private void setupGame(int pairs) {
        gridLayout.removeAllViews();
        attempts = 0; // Reinicia los intentos al iniciar un nuevo nivel
        levelTextView.setText("Nivel: " + currentLevel); // Muestra el nivel actual

        int columnCount = (int) Math.ceil(Math.sqrt(pairs * 2));
        gridLayout.setColumnCount(columnCount);

        int rowCount = (int) Math.ceil((pairs * 2) / (float) columnCount);
        gridLayout.setRowCount(rowCount);

        List<Integer> cards = new ArrayList<>();
        for (int i = 0; i < pairs; i++) {
            cards.add(cardImages.get(i % cardImages.size())); // Reutiliza imágenes si son más pares
            cards.add(cardImages.get(i % cardImages.size())); // Duplicar para parejas
        }

        Collections.shuffle(cards); // Barajar

        int screenWidth = getResources().getDisplayMetrics().widthPixels;
        int cardSize = screenWidth / columnCount - 16; // Ajustar tamaño dinámicamente

        List<ImageView> cardViews = new ArrayList<>();
        for (int i = 0; i < cards.size(); i++) {
            ImageView card = new ImageView(this);
            card.setTag(cards.get(i));
            card.setImageResource((int) card.getTag()); // Mostrar la imagen inicialmente

            GridLayout.LayoutParams params = new GridLayout.LayoutParams();
            params.width = cardSize;
            params.height = cardSize;
            params.setMargins(8, 8, 8, 8); // Margen opcional
            card.setLayoutParams(params);

            final int index = i;
            card.setOnClickListener(v -> handleCardClick(card, index));
            gridLayout.addView(card);
            cardViews.add(card);
        }

        // Ocultar las cartas después de 2 segundos
        new Handler().postDelayed(() -> {
            for (ImageView card : cardViews) {
                card.setImageResource(R.drawable.signopregunta); // Cubrir las cartas
            }
        }, 3000); // Tiempo en milisegundos
    }

    private void handleCardClick(ImageView card, int index) {
        if (selectedCards[0] == -1) {
            selectedCards[0] = index;
            card.setImageResource((int) card.getTag());
        } else if (selectedCards[1] == -1 && selectedCards[0] != index) {
            selectedCards[1] = index;
            card.setImageResource((int) card.getTag());
            checkMatch();
        }
    }

    private void checkMatch() {
        new Handler().postDelayed(() -> {
            if (selectedCards[0] == -1 || selectedCards[1] == -1) return;

            ImageView firstCard = (ImageView) gridLayout.getChildAt(selectedCards[0]);
            ImageView secondCard = (ImageView) gridLayout.getChildAt(selectedCards[1]);

            if (firstCard == null || secondCard == null) return;

            if (firstCard.getTag().equals(secondCard.getTag())) {
                score += 10;
                firstCard.setVisibility(View.INVISIBLE);
                secondCard.setVisibility(View.INVISIBLE);

                boolean allMatched = true;
                for (int i = 0; i < gridLayout.getChildCount(); i++) {
                    ImageView card = (ImageView) gridLayout.getChildAt(i);
                    if (card.getVisibility() != View.INVISIBLE) {
                        allMatched = false;
                        break;
                    }
                }

                if (allMatched) {
                    Toast.makeText(this, "¡Nivel completado!", Toast.LENGTH_SHORT).show();
                    currentLevel++; // Incrementar el nivel
                    setupGame(currentLevel * 2); // Incrementar pares
                }
            } else {
                attempts++;
                firstCard.setImageResource(R.drawable.signopregunta);
                secondCard.setImageResource(R.drawable.signopregunta);

                if (attempts >= 5) {
                    Toast.makeText(this, "¡Perdiste!", Toast.LENGTH_SHORT).show();
                    finish(); // Terminar el juego
                }
            }

            selectedCards[0] = -1;
            selectedCards[1] = -1;
        }, 1000);
    }

     /*TextView textView70, textView71;
    ImageView imageView34,imageView35,imageView36,imageView37,imageView24,imageView25,imageView26,imageView27,imageView14,imageView15,imageView16,imageView17;
    Integer[] cardsArray = {101, 102, 103, 104, 105, 106, 201, 202, 203, 204, 205, 206};
    int image101, image102,image103,image104,image105,image106, image201, image202,image203,image204,image205,image206;
    int firstCard, secondCard;
    int clickedFirst, clickedSecond;
    int cardNumber = 1;
    int turn = 1;
    int playerPoints=0, cpuPoints=0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_juego_imagenes);

        textView70 = findViewById(R.id.textView70);
        textView71 = findViewById(R.id.textView71);

        imageView34 = findViewById(R.id.imageView34);
        imageView35 = findViewById(R.id.imageView35);
        imageView36 = findViewById(R.id.imageView36);
        imageView37 = findViewById(R.id.imageView37);
        imageView24 = findViewById(R.id.imageView24);
        imageView25 = findViewById(R.id.imageView25);
        imageView26 = findViewById(R.id.imageView26);
        imageView27 = findViewById(R.id.imageView27);
        imageView14 = findViewById(R.id.imageView14);
        imageView15 = findViewById(R.id.imageView15);
        imageView16 = findViewById(R.id.imageView16);
        imageView17 = findViewById(R.id.imageView17);

        imageView34.setTag("0");
        imageView35.setTag("1");
        imageView36.setTag("2");
        imageView37.setTag("3");
        imageView24.setTag("4");
        imageView25.setTag("5");
        imageView26.setTag("6");
        imageView27.setTag("7");
        imageView14.setTag("8");
        imageView15.setTag("9");
        imageView16.setTag("10");
        imageView17.setTag("11");

        frontOfCardsResources();
    }

    private void frontOfCardsResources(){
    }*/

}
