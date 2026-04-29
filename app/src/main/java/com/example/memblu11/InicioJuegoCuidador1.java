package com.example.memblu11;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;

public class InicioJuegoCuidador1 extends AppCompatActivity {
    private Button buttonInicioJuegoC1;
    private ImageView imageViewGifLogoCui1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_inicio_juego_cuidador1);

        // Configurar el ImageView para el GIF
        imageViewGifLogoCui1 = findViewById(R.id.imageViewGifLogoCui1);

        // Cargar el GIF con Glide
        Glide.with(this).asGif().load(R.drawable.logojuegocuidador1).into(imageViewGifLogoCui1);

        buttonInicioJuegoC1 = findViewById(R.id.buttonInicioJuegoC1);
        buttonInicioJuegoC1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(InicioJuegoCuidador1.this, JuegoCuidador1.class));
            }
        });

        ImageView imageViewBack = findViewById(R.id.imageViewRegresar);
        imageViewBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Termina la actividad actual y regresa a la anterior
            }
        });
    }
}