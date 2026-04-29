package com.example.memblu11;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class MasActividades extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mas_actividades_cuidador);

        ImageView imageViewMiInformacion = findViewById(R.id.imageViewMiInformacion);
        ImageView imageViewActualizarInf = findViewById(R.id.imageViewActualizarInf);
        ImageView imageViewJuegos= findViewById(R.id.imageViewJuegos);
        ImageView imageViewHistorico=findViewById(R.id.imageViewHistorico);
        ImageView imageViewEditInfPaci = findViewById(R.id.imageViewEditInfPaci);
        ImageView imageView5 = findViewById(R.id.imageView5);
        ImageView imageEdit = findViewById(R.id.imageViewEditar);
        ImageView imageView33=findViewById(R.id.imageView33);
        ImageView imageView23=findViewById(R.id.imageView23);
        ImageView mispacientes = findViewById(R.id.mispacientes);
        ImageView actividad  = findViewById(R.id.actividad);

        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);
        String nombreUsuario = sharedPreferences.getString("nombre", "Usuario");
        int idUsuario = sharedPreferences.getInt("idUsuario", -1); // Cambiar a idUsuario



        // Configura el OnClickListener para manejar el clic en la imagen de pausas activas
        imageViewMiInformacion.setOnClickListener(v -> {
            // Crear un Intent para navegar a la actividad de pausas activas
            Intent intent = new Intent(MasActividades.this,informacion_usuario.class);
            startActivity(intent);
        });

        // Configura el OnClickListener para manejar el clic en la imagen de juegos
        imageViewActualizarInf.setOnClickListener(v -> {
            // Crear un Intent para navegar a la actividad de juegos
            Intent intent = new Intent(MasActividades.this, EditarInfCuidador.class);
            startActivity(intent);
        });

        imageViewJuegos.setOnClickListener(v -> {
            // Crear un Intent para navegar a la actividad de juegos
            Intent intent = new Intent(MasActividades.this, InicioJuegoCuidador1.class);
            startActivity(intent);
        });

        imageViewHistorico.setOnClickListener(v -> {
            // Crear un Intent para navegar a la actividad de juegos
            Intent intent = new Intent(MasActividades.this, HistoricoPaciente.class);
            startActivity(intent);
        });

        imageViewEditInfPaci.setOnClickListener(v -> {
            // Crear un Intent para navegar a la actividad de juegos
            Intent intent = new Intent(MasActividades.this, EditarActividades.class);
            startActivity(intent);
        });

        imageView5.setOnClickListener(v -> {
            // Crear un Intent para navegar a la actividad de juegos
            Intent intent = new Intent(MasActividades.this, MusicaCuidador.class);
            startActivity(intent);
        });

        imageEdit.setOnClickListener(v -> {
            // Crear un Intent para navegar a la actividad de juegos
            Intent intent = new Intent(MasActividades.this, EditarInfPaciente.class);
            startActivity(intent);
        });

        imageView33.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed(); // Este método regresa a la actividad anterior
            }
        });

        imageView23.setOnClickListener(v -> {
            // Crear un Intent para navegar a la actividad de juegos
            Intent intent = new Intent(MasActividades.this, ActividadPrincipalCuidador.class);
            startActivity(intent);
        });

        mispacientes.setOnClickListener(v -> {
            // Crear un Intent para navegar a la actividad de pacientes
            Intent intent = new Intent(MasActividades.this, MisPacientesCuidador.class);
            intent.putExtra("idUsuario", idUsuario); // Usar idUsuario en lugar de idCuidador
            startActivity(intent);
        });

        actividad.setOnClickListener(v -> {
            // Crear un Intent para navegar a la actividad de juegos
            Intent intent = new Intent(MasActividades.this, ProgramarActividad.class);
            startActivity(intent);
        });
    }
}



