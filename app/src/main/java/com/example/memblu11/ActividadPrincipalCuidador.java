package com.example.memblu11;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class ActividadPrincipalCuidador extends AppCompatActivity {
    private TextView tvBienvenida;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_principal_cuidador);

        // Enlaza los ImageViews por sus IDs

        ImageView imageViewMisPacientes = findViewById(R.id.mispacientes);
        ImageView imageViewCrearActividad = findViewById(R.id.actividad);
        ImageView imageViewMas = findViewById(R.id.mas);

        /*ImageView imageViewActualizarInf = findViewById(R.id.imageViewActualizarInf);
        ImageView imageViewJuegos= findViewById(R.id.imageViewJuegos);
        ImageView imageViewHistorico=findViewById(R.id.imageViewHistorico);
        ImageView  imageViewEditInfPaci = findViewById(R.id.imageViewEditInfPaci);*/

        ImageView imageViewLogOut = findViewById(R.id.imageViewLogOut);


        tvBienvenida = findViewById(R.id.textView11);


        // Mostrar la ventana emergente de encuesta después de cierto tiempo
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                mostrarEncuesta();
            }
        }, 5000); // 5000 ms = 5 segundos

        // Recuperar la información de la sesión del usuario
        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);
        String nombreUsuario = sharedPreferences.getString("nombre", "Usuario");
        int idUsuario = sharedPreferences.getInt("idUsuario", -1); // Cambiar a idUsuario

        // Mostrar el nombre del usuario en el TextView
        tvBienvenida.setText("¡Hola cuidador, " + nombreUsuario + "!");

        // *******************************************************************************************************
        //             OnClickListener para manejar el clic en la imagen de pacientes - MisPacientesCuidador
        //********************************************************************************************************

        imageViewMisPacientes.setOnClickListener(v -> {
            // Crear un Intent para navegar a la actividad de pacientes
            Intent intent = new Intent(ActividadPrincipalCuidador.this, MisPacientesCuidador.class);
            intent.putExtra("idUsuario", idUsuario); // Usar idUsuario en lugar de idCuidador
            startActivity(intent);
        });

        // Configura el OnClickListener para manejar el clic en la imagen de pausas activas
        imageViewMas.setOnClickListener(v -> {
            // Crear un Intent para navegar a la actividad de pausas activas
            Intent intent = new Intent(ActividadPrincipalCuidador.this,MasActividades.class);
            startActivity(intent);
        });

        /*// Configura el OnClickListener para manejar el clic en la imagen de juegos
        imageViewActualizarInf.setOnClickListener(v -> {
            // Crear un Intent para navegar a la actividad de juegos
            Intent intent = new Intent(ActividadPrincipalCuidador.this, EditarInfCuidador.class);
            startActivity(intent);
        });*/

        imageViewCrearActividad.setOnClickListener(v -> {
            // Crear un Intent para navegar a la actividad de juegos
            Intent intent = new Intent(ActividadPrincipalCuidador.this, ProgramarActividad.class);
            startActivity(intent);
        });/*

        imageViewJuegos.setOnClickListener(v -> {
            // Crear un Intent para navegar a la actividad de juegos
            Intent intent = new Intent(ActividadPrincipalCuidador.this, JuegoCuidador1.class);
            startActivity(intent);
        });

        imageViewHistorico.setOnClickListener(v -> {
            // Crear un Intent para navegar a la actividad de juegos
            Intent intent = new Intent(ActividadPrincipalCuidador.this, EditarActividades.class);
            startActivity(intent);
        });

        imageViewEditInfPaci.setOnClickListener(v -> {
            // Crear un Intent para navegar a la actividad de juegos
            Intent intent = new Intent(ActividadPrincipalCuidador.this, EditarInfPaciente.class);
            startActivity(intent);
        });
*/

        //***************************************************************
        //                       Cerrar sesion
        //***************************************************************

        imageViewLogOut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Aquí eliminas los datos de sesión
                SharedPreferences sharedPreferences = getSharedPreferences("UserSession", MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.clear(); // Esto elimina los datos de la sesión
                editor.apply();

                // Redirigir al usuario a la pantalla de inicio de sesión
                Intent intent = new Intent(ActividadPrincipalCuidador.this, Login.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK); // Elimina la pila de actividades
                startActivity(intent);
                finish(); // Finaliza la actividad actual
            }
        });


    }

//****************************************************************************************************************
//                                                      METODO ENCUESTA
//****************************************************************************************************************
    private void mostrarEncuesta() {
        // Inflar la vista del diálogo (puedes personalizarla con tu diseño)
        View encuestaView = getLayoutInflater().inflate(R.layout.dialog_encuesta, null);

        // Crear el AlertDialog
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Tu opinion es clave para mejorar nuestra aplicación")
                .setView(encuestaView)
                .setCancelable(true) // Permite que el diálogo se cierre al tocar fuera
                .setNegativeButton("Cerrar", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        // Cierra el diálogo si el usuario no quiere responder
                        dialog.dismiss();
                    }
                })
                .setPositiveButton("Enviar", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        // Obtener la respuesta seleccionada
                        RadioGroup radioGroup = encuestaView.findViewById(R.id.radioGroup);
                        int selectedId = radioGroup.getCheckedRadioButtonId();
                        RadioButton selectedButton = encuestaView.findViewById(selectedId);
                        String respuesta = selectedButton != null ? selectedButton.getText().toString() : "No respondido";

                        // Procesar la respuesta (puedes guardarla o enviarla a un servidor)
                        // Ejemplo: guardarRespuesta(respuesta);

                        dialog.dismiss(); // Cierra el diálogo
                    }
                })
                .create()
                .show();
    }
}
