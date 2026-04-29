package com.example.memblu11;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class informacion_usuario extends AppCompatActivity {

    private EditText editTextNom;
    private EditText editTextApellido;
    private EditText editTextDateFecNac;
    private EditText editTextGenero;
    private EditText editTextCorreo;
    private EditText editTextTelefono;
    private Spinner spinnerRelPac;
    private EditText editTextNumberExp;
    private Button buttonGuardarInfCui;
    private ImageView imageViewRegresar1;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_informacion_usuario);

        //**************************************************************
        //          CAMPOS DONDE SE INSERTAN DATOS OBTENIDOS
        //**************************************************************

        editTextNom = findViewById(R.id.editTextNom);
        editTextApellido = findViewById(R.id.editTextApellido);
        editTextDateFecNac = findViewById(R.id.editTextDateFecNac);
        editTextGenero = findViewById(R.id.editTextGenero);
        editTextCorreo = findViewById(R.id.editTextCorreo);
        ImageView imageViewRegresar1 = findViewById(R.id.imageViewRegresar1);

        //**************************************************************

        //**************************************************************
        //         CAMPOS DE DONDE SE OBTIENEN DATOS PARA INSERTAR
        //**************************************************************

        editTextTelefono = findViewById(R.id.editTextTelefono);
        editTextNumberExp = findViewById(R.id.editTextNumberExp);
        spinnerRelPac = findViewById(R.id.spinnerRelPac);
        buttonGuardarInfCui = findViewById(R.id.buttonGuardarInfCui);

        //**************************************************************

        //*********************************************************************************
        //                              CONFIGURACION SPINNER
        //*********************************************************************************
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.relaciones_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerRelPac.setAdapter(adapter);

        // ***********************************************************************************************
        //                               OBTENER IDUSUARIO DESDE SHARE REFERENCES
        //***********************************************************************************************


        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);
        int idUsuario = sharedPreferences.getInt("idUsuario", -1);

        if (idUsuario != -1) {
            obtenerDatosUsuario(idUsuario);
        } else {
            Toast.makeText(this, "Usuario no encontrado", Toast.LENGTH_SHORT).show();
        }; // Valor por defecto si no se encuentra el idUsuario
        //**************************************************************************************************

        // *************************************************************************************************
        //                               METODO ONCLIC BOTON
        //**************************************************************************************************

        buttonGuardarInfCui.setOnClickListener(view -> {
            // Obtener los valores de los EditText
            String telefono = editTextTelefono.getText().toString();
            // Obtener la opción seleccionada del Spinner
            String relacionPaciente = spinnerRelPac.getSelectedItem().toString();
            String experiencia = editTextNumberExp.getText().toString();

            // Validar que todos los campos estén llenos
            if (telefono.isEmpty() || experiencia.isEmpty()) {
                Toast.makeText(this, "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show();
            } else {
                // Llamar al método para insertar los datos
                guardarInformacionCuidador(idUsuario, telefono, relacionPaciente, experiencia);
            }
        });
        //****************************************************************************************************

        imageViewRegresar1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed(); // Este método regresa a la actividad anterior
            }
        });


    }

    // ***********************************************************************************************
    //                               METODO OBTENER DATOS USUARIO
    //***********************************************************************************************

    private void obtenerDatosUsuario(int idUsuario) {
        String url = "https://orangered-guanaco-980027.hostingersite.com/obtenerinformacioncuidador.php"; // Reemplaza con tu URL

        // Crear el JSON para enviar el idUsuario
        JSONObject requestObject = new JSONObject();
        try {
            requestObject.put("idUsuario", idUsuario);
        } catch (JSONException e) {
            e.printStackTrace();
        }

        // Configurar la solicitud
        RequestQueue queue = Volley.newRequestQueue(this);
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, url, requestObject,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            // Obtener los datos del JSON
                            String nombre = response.getString("nombre");
                            String nombre2 = response.getString("nombre2");
                            String apellido = response.getString("apellido");
                            String apellido2 = response.getString("apellido2");
                            String fechaNacimiento = response.getString("fechaNacimiento");
                            String genero = response.getString("genero");
                            String correo = response.getString("correo");

                            // Completar los EditText
                            editTextNom.setText(nombre + " " + nombre2);
                            editTextApellido.setText(apellido + " " + apellido2);
                            editTextDateFecNac.setText(fechaNacimiento);
                            editTextGenero.setText(genero);
                            editTextCorreo.setText(correo);

                        } catch (JSONException e) {
                            e.printStackTrace();
                            Toast.makeText(informacion_usuario.this, "Error al procesar la respuesta", Toast.LENGTH_SHORT).show();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Volley", "Error en la solicitud", error);
                        Toast.makeText(informacion_usuario.this, "Error al obtener datos del usuario", Toast.LENGTH_SHORT).show();
                    }
                });

        // Añadir la solicitud a la cola
        queue.add(jsonObjectRequest);
    }
    // ***********************************************************************************************
    //                               METODO GUARDAR DATOS CUIDADOR
    //***********************************************************************************************
private void guardarInformacionCuidador(int idUsuario, String telefono, String relacionPaciente, String experiencia) {
    String url = "https://orangered-guanaco-980027.hostingersite.com/insertarinformacioncomplecuidador.php"; // Cambia con la URL correcta

    // Crear un objeto JSON con los datos a enviar
    JSONObject requestObject = new JSONObject();
    try {
        requestObject.put("idUsuario", idUsuario);
        requestObject.put("telefono", telefono);
        requestObject.put("relacionPaciente", relacionPaciente);
        requestObject.put("experiencia", Integer.parseInt(experiencia));
    } catch (JSONException e) {
        e.printStackTrace();
    }

    // Configurar la solicitud POST
    RequestQueue queue = Volley.newRequestQueue(this);
    JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, url, requestObject,
            new Response.Listener<JSONObject>() {
                @Override
                public void onResponse(JSONObject response) {
                    try {
                        // Verificar la respuesta del servidor
                        String message = response.getString("message");
                        Toast.makeText(informacion_usuario.this, message, Toast.LENGTH_SHORT).show();
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(informacion_usuario.this, "Error en la respuesta del servidor", Toast.LENGTH_SHORT).show();
                    }
                }
            },
            new Response.ErrorListener() {
                @Override
                public void onErrorResponse(VolleyError error) {
                    Log.e("Volley", "Error en la solicitud", error);
                    Toast.makeText(informacion_usuario.this, "Error al guardar la información", Toast.LENGTH_SHORT).show();
                }
            });

    // Añadir la solicitud a la cola
    queue.add(jsonObjectRequest);
}

}