package com.example.memblu11;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PausasActivasCuidador extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_pausas_activas_cuidador);

        // Enlaza el ImageView por su ID
        ImageView imageView = findViewById(R.id.imageViewMusicaCuidador);


        // Configura el OnClickListener para manejar el clic en la imagen
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Crear un Intent para navegar a la nueva actividad
                Intent intent = new Intent(PausasActivasCuidador.this, informacion_usuario.class);
                startActivity(intent);
            }
        });


    }
}