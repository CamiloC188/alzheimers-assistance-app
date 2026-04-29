package com.example.memblu11;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class ListaJuegos  extends AppCompatActivity {

    ImageView imageView9,imageView23, imageView7, imageView4, imageView3, imageView11, imageView13, imageView14;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_juegos);

        // Obtener el ImageView
        imageView9 = findViewById(R.id.imageView9);
        imageView11 = findViewById(R.id.imageView11);
        imageView23 = findViewById(R.id.homeicon);
        imageView7 = findViewById(R.id.imageView7);
        imageView4 = findViewById(R.id.galleryicon);
        imageView3 = findViewById(R.id.taskicon);
        imageView13 = findViewById(R.id.imageView13);
        imageView14 = findViewById(R.id.imageView14);

        // Configurar el listener para el evento de clic en el ImageView
        imageView9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Crear un Intent para iniciar la nueva actividad
                Intent intent = new Intent(ListaJuegos.this, JuegoParejas.class);
                startActivity(intent); // Iniciar la nueva actividad
            }
        });

        imageView11.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Crear un Intent para iniciar la nueva actividad
                Intent intent = new Intent(ListaJuegos.this, EncontrarImagenJuego.class);
                startActivity(intent); // Iniciar la nueva actividad
            }
        });

        imageView13.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Crear un Intent para iniciar la nueva actividad
                Intent intent = new Intent(ListaJuegos.this, MemoriaNumeros.class);
                startActivity(intent); // Iniciar la nueva actividad
            }
        });

        imageView14.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Crear un Intent para iniciar la nueva actividad
                Intent intent = new Intent(ListaJuegos.this, JuegoParejasImagenes.class);
                startActivity(intent); // Iniciar la nueva actividad
            }
        });

        imageView23.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Crear un Intent para iniciar la nueva actividad
                Intent intent = new Intent(ListaJuegos.this, ActividadPrincipalPaciente.class);
                startActivity(intent); // Iniciar la nueva actividad
            }
        });

        imageView7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Crear un Intent para iniciar la nueva actividad
                Intent intent = new Intent(ListaJuegos.this, ActividadPrincipalPaciente.class);
                startActivity(intent); // Iniciar la nueva actividad
            }
        });

        imageView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Crear un Intent para iniciar la nueva actividad
                Intent intent = new Intent(ListaJuegos.this, Galeria.class);
                startActivity(intent); // Iniciar la nueva actividad
            }
        });

        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Crear un Intent para iniciar la nueva actividad
                Intent intent = new Intent(ListaJuegos.this, MenuActividades.class);
                startActivity(intent); // Iniciar la nueva actividad
            }
        });
    }
}
