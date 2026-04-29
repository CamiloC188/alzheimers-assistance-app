package com.example.memblu11;

import android.app.DatePickerDialog;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class EditarInfCuidador extends AppCompatActivity {


    private EditText editTextNom1, editTextNom2, editTextApe1, editTextApe2;
    private EditText editTextDateFecNacCui, editTextEmailCui;
    private EditText editTextNumberTelCui, editTextNumberAñoSExpCui;
    private Button buttonActualizarDatCui;
    private Spinner spinnerGeneroCuidador;
    private  Spinner spinnerRelPacCui;
    private Calendar calendar;
    ImageView imageViewRegresar;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar_inf_cuidador);

        //*************************************************************************************
        //                      INICIALIZAR CAMPOS DONDE APARECE LA INFORMACIÓN
        //*************************************************************************************
        editTextNom1 = findViewById(R.id.editTextNom1);
        editTextNom2 = findViewById(R.id.editTextNom2);
        editTextApe1 = findViewById(R.id.editTextApe1);
        editTextApe2 = findViewById(R.id.editTextApe2);
        editTextDateFecNacCui = findViewById(R.id.editTextDateFecNacCui);
        editTextEmailCui = findViewById(R.id.editTextEmailCui);
        editTextNumberTelCui = findViewById(R.id.editTextNumberTelCui);
        editTextNumberAñoSExpCui = findViewById(R.id.editTextNumberAñoSExpCui);
        buttonActualizarDatCui = findViewById(R.id.buttonActualizarDatCui);
        calendar = Calendar.getInstance();
       imageViewRegresar = findViewById(R.id.imageViewRegresar);

        // Configura el DatePickerDialog para la fecha de nacimiento
        editTextDateFecNacCui.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePickerDialog();
            }
        });
        imageViewRegresar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed(); // Este método regresa a la actividad anterior
            }
        });



        // **********************************************************************************************
        //                               OBTENER IDUSUARIO DESDE SHARE REFERENCES
        //***********************************************************************************************

        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);
        int idUsuario = sharedPreferences.getInt("idUsuario", -1);

        if (idUsuario != -1) {
            obtenerDatosUsuario(idUsuario);
        } else {
            Toast.makeText(this, "Usuario no encontrado", Toast.LENGTH_SHORT).show();
        }
        ; // Valor por defecto si no se encuentra el idUsuario

        //************************************************************************************************
        //                                  ADAPTER PARA EL MENU DE GENERO
        //************************************************************************************************

        // Inicializar el Spinner de género
        spinnerGeneroCuidador = findViewById(R.id.spinnerGeneroCuidador);
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.genero_opciones, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerGeneroCuidador.setAdapter(adapter);

        //*********************************************************************************
        //                         CONFIGURACION SPINNER RELACION PACIENTE
        //*********************************************************************************
        spinnerRelPacCui = findViewById(R.id.spinnerRelPacCui);

        // Configurar el adaptador del Spinner
        ArrayAdapter<CharSequence> adapterRelaciones = ArrayAdapter.createFromResource(this,
                R.array.relaciones_array, android.R.layout.simple_spinner_item);
        adapterRelaciones.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerRelPacCui.setAdapter(adapterRelaciones);




        // **********************************************************************************************
        //                              METODO DEL BOTON ACTUALIZAR
        //***********************************************************************************************
        buttonActualizarDatCui.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                actualizarDatos(idUsuario);
            }
        });

        //*************************************************************************************************
        //
        //**************************************************************************************************


    }

    private void showDatePickerDialog() {
        // Establece la localización a español
        Locale locale = new Locale("es", "ES"); // Español de España
        Locale.setDefault(locale);
        Configuration config = new Configuration();
        config.setLocale(locale);
        getResources().updateConfiguration(config, null);

        // Inicializa el DatePickerDialog con la fecha actual
        DatePickerDialog datePickerDialog = new DatePickerDialog(EditarInfCuidador.this, R.style.CustomDatePickerDialog, new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                // Establece la fecha seleccionada en el Calendar
                calendar.set(Calendar.YEAR, year);
                calendar.set(Calendar.MONTH, month);
                calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);

                // Formatea la fecha en el formato requerido yyyy-MM-dd
                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                String formattedDate = dateFormat.format(calendar.getTime());

                // Muestra la fecha en el EditText
                editTextDateFecNacCui.setText(formattedDate);
            }
        }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));

        // Establece el rango de fechas permitidas
        Calendar minDate = Calendar.getInstance();
        minDate.set(1924, Calendar.JANUARY, 1); // Año mínimo (100 años atrás desde 2024)
        Calendar maxDate = Calendar.getInstance();
        maxDate.set(2006, Calendar.DECEMBER, 31); // Año máximo

        datePickerDialog.getDatePicker().setMinDate(minDate.getTimeInMillis());
        datePickerDialog.getDatePicker().setMaxDate(maxDate.getTimeInMillis());

        datePickerDialog.show();
    }




    private void obtenerDatosUsuario(int idUsuario) {
        RequestQueue queue = Volley.newRequestQueue(this);
        String url = "https://orangered-guanaco-980027.hostingersite.com/obtenertodoslosdatoscuidador.php?idUsuario=" + idUsuario;

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                Request.Method.GET, url, null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            // Asigna los valores a los EditTexts
                            editTextNom1.setText(response.getString("nombre"));
                            editTextNom2.setText(response.getString("nombre2"));
                            editTextApe1.setText(response.getString("apellido"));
                            editTextApe2.setText(response.getString("apellido2"));
                            editTextDateFecNacCui.setText(response.getString("fechaNacimiento"));
                            editTextEmailCui.setText(response.getString("correo"));

                            // Asigna los valores del cuidador a los EditTexts
                            editTextNumberTelCui.setText(response.optString("telefono", ""));
                            //editTextRelPacCui.setText(response.optString("relacionPaciente", ""));

                            // Obtener el valor de la relación paciente y asignarlo al Spinner
                            String relacionPaciente = response.getString("relacionPaciente");
                            ArrayAdapter<CharSequence> adapterRelaciones = (ArrayAdapter<CharSequence>) spinnerRelPacCui.getAdapter();
                            int position = adapterRelaciones.getPosition(relacionPaciente);
                            spinnerRelPacCui.setSelection(position);

                            editTextNumberAñoSExpCui.setText(String.valueOf(response.optInt("experiencia", 0)));

                            // Obtener el valor de género y asignarlo al Spinner
                            String genero = response.getString("genero");
                            if (genero.equals("F")) {
                                spinnerGeneroCuidador.setSelection(0); // Femenino
                            } else if (genero.equals("M")) {
                                spinnerGeneroCuidador.setSelection(1); // Masculino
                            } else if (genero.equals("O")) {
                                spinnerGeneroCuidador.setSelection(2); // Otro
                            }

                        } catch (JSONException e) {
                            e.printStackTrace();
                            Toast.makeText(EditarInfCuidador.this, "Error al obtener datos", Toast.LENGTH_SHORT).show();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(EditarInfCuidador.this, "Error en la solicitud", Toast.LENGTH_SHORT).show();
                    }
                });

        // Agrega la solicitud a la cola
        queue.add(jsonObjectRequest);
    }

    private void actualizarDatos(int idUsuario) {
        RequestQueue queue = Volley.newRequestQueue(this);
        String url = "https://orangered-guanaco-980027.hostingersite.com/actualizar_datos.php";

        // Crear el objeto JSON para enviar los datos
        StringRequest stringRequest = new StringRequest(Request.Method.POST, url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            JSONObject jsonResponse = new JSONObject(response);
                            if (jsonResponse.has("success")) {
                                Toast.makeText(EditarInfCuidador.this, jsonResponse.getString("success"), Toast.LENGTH_SHORT).show();
                            } else if (jsonResponse.has("error")) {
                                Toast.makeText(EditarInfCuidador.this, jsonResponse.getString("error"), Toast.LENGTH_SHORT).show();
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                            Toast.makeText(EditarInfCuidador.this, "Error en la respuesta del servidor", Toast.LENGTH_SHORT).show();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(EditarInfCuidador.this, "Error en la solicitud", Toast.LENGTH_SHORT).show();
                    }
                }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("idUsuario", String.valueOf(idUsuario));
                params.put("nombre", editTextNom1.getText().toString());
                params.put("nombre2", editTextNom2.getText().toString());
                params.put("apellido", editTextApe1.getText().toString());
                params.put("apellido2", editTextApe2.getText().toString());
                params.put("fechaNacimiento", editTextDateFecNacCui.getText().toString());
                // Conversión de género a código
                String generoSeleccionado = spinnerGeneroCuidador.getSelectedItem().toString();
                String codigoGenero;
                switch (generoSeleccionado) {
                    case "Femenino":
                        codigoGenero = "F";
                        break;
                    case "Masculino":
                        codigoGenero = "M";
                        break;
                    case "Otro":
                        codigoGenero = "O";
                        break;
                    default:
                        codigoGenero = "O"; // Valor por defecto si no coincide
                        break;
                }

                params.put("genero", codigoGenero); // Usar el código en lugar del texto
                params.put("correo", editTextEmailCui.getText().toString());
                params.put("telefono", editTextNumberTelCui.getText().toString());

                String relacionSeleccionada = spinnerRelPacCui.getSelectedItem().toString();
                params.put("relacionPaciente", relacionSeleccionada);
                params.put("experiencia", editTextNumberAñoSExpCui.getText().toString());

                return params;
            }
        };

        // Agrega la solicitud a la cola
        queue.add(stringRequest);

    }


}
