package com.example.memblu11;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MusicaCuidador extends AppCompatActivity {

    MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_musica_cuidador);

        mediaPlayer = MediaPlayer.create(this, R.raw.audio1); // Reemplaza con tu archivo

        // Referencias a los botones
        ImageView playButton = findViewById(R.id.playButton);
        ImageView pauseButton = findViewById(R.id.pauseButton);
        ImageView stopButton = findViewById(R.id.stopButton);

        // Botón de Reproducir
        playButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!mediaPlayer.isPlaying()) {
                    mediaPlayer.start(); // Inicia el audio
                }
            }
        });

        // Botón de Pausar
        pauseButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.pause(); // Pausa el audio
                }
            }
        });

        // Botón de Detener
        stopButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.stop(); // Detener el audio
                    try {
                        // Necesitamos resetear el MediaPlayer para volver a reproducir
                        mediaPlayer.prepare();
                        mediaPlayer.seekTo(0); // Ir al inicio del archivo
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release(); // Libera los recursos al cerrar la actividad
            mediaPlayer = null;
        }
    }
}
