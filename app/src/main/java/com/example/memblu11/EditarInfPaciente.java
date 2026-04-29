package com.example.memblu11;

import android.app.DatePickerDialog;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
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
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class EditarInfPaciente extends AppCompatActivity {

    private Spinner spinnerPacientesAsignados;
    private EditText editTextNomPac, editTextNomDosPac, editTextApePac, editTextApeDosPac, editTextDateFecNacPac, editTextCorreoPac;
    private Spinner spinnerGeneroPac;
    private RequestQueue requestQueue;
    private List<String> listaPacientes;
    private List<Integer> listaIdPacientes;
    private Button buttonActualizarDatosPac;
    private Calendar calendar;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar_inf_paciente);

        spinnerPacientesAsignados = findViewById(R.id.spinnerPacientesAsignados);
        editTextNomPac = findViewById(R.id.editTextNomPac);
        editTextNomDosPac = findViewById(R.id.editTextNomDosPac);
        editTextApePac = findViewById(R.id.editTextApePac);
        editTextApeDosPac = findViewById(R.id.editTextApeDosPac);
        editTextDateFecNacPac = findViewById(R.id.editTextDateFecNacPac);
        spinnerGeneroPac = findViewById(R.id.spinnerGeneroPac);
        editTextCorreoPac = findViewById(R.id.editTextCorreoPac);
        buttonActualizarDatosPac = findViewById(R.id.buttonActualizarDatosPac);
        calendar = Calendar.getInstance();



        requestQueue = Volley.newRequestQueue(this);
        listaPacientes = new ArrayList<>();
        listaIdPacientes = new ArrayList<>();



        //************************************************************************************************
        //                                  ADAPTER PARA EL MENU DE GENERO
        //************************************************************************************************

        // Inicializar el Spinner de género
        spinnerGeneroPac = findViewById(R.id.spinnerGeneroPac);
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.genero_opciones, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerGeneroPac.setAdapter(adapter);


        ImageView imageViewBack = findViewById(R.id.imageViewRegresar);
        imageViewBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Termina la actividad actual y regresa a la anterior
            }
        });


        // **********************************************************************************************
        //                               OBTENER IDUSUARIO DESDE SHARE REFERENCES
        //***********************************************************************************************

        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);
        int idCuidador = sharedPreferences.getInt("idUsuario", -1);

        if (idCuidador != -1) {
            obtenerPacientesAsignados(idCuidador);
        } else {
            Toast.makeText(this, "No se pudo obtener el ID del cuidador.", Toast.LENGTH_SHORT).show();
        }

        // **********************************************************************************************
        //                               LISTENER PACIENTES ASIGNADOS
        //***********************************************************************************************


        spinnerPacientesAsignados.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position >= 0 && position < listaIdPacientes.size()) {
                    int idPacienteSeleccionado = listaIdPacientes.get(position);
                    obtenerDatosPaciente(idPacienteSeleccionado);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        // Mostrar el DatePickerDialog en español al hacer clic en editTextDateFecNacPac
        editTextDateFecNacPac.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePickerDialog();
            }
        });


        // Configurar el botón de actualización de datos
        buttonActualizarDatosPac.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                actualizarDatosPaciente();
            }
        });

    }
    private void showDatePickerDialog() {
        // Establece la localización a español
        Locale locale = new Locale("es", "ES"); // Español de España
        Locale.setDefault(locale);
        Configuration config = new Configuration();
        config.setLocale(locale);
        getResources().updateConfiguration(config, null);

        // Inicializa el DatePickerDialog con la fecha actual
        DatePickerDialog datePickerDialog = new DatePickerDialog(this, R.style.CustomDatePickerDialog,
                new DatePickerDialog.OnDateSetListener() {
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
                        editTextDateFecNacPac.setText(formattedDate);
                    }
                },
                calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));

        // Establece el rango de fechas permitidas
        Calendar minDate = Calendar.getInstance();
        minDate.set(1924, Calendar.JANUARY, 1); // Año mínimo (100 años atrás desde 2024)
        Calendar maxDate = Calendar.getInstance();
        maxDate.set(2006, Calendar.DECEMBER, 31); // Año máximo

        datePickerDialog.getDatePicker().setMinDate(minDate.getTimeInMillis());
        datePickerDialog.getDatePicker().setMaxDate(maxDate.getTimeInMillis());

        datePickerDialog.show();
    }




    private void obtenerPacientesAsignados(int idCuidador) {
        String url = "https://orangered-guanaco-980027.hostingersite.com/obtenerpacientesdelcuidador.php?idCuidador=" + idCuidador;

        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(Request.Method.GET, url, null,
                response -> {
                    try {
                        listaPacientes.clear();
                        listaIdPacientes.clear();
                        for (int i = 0; i < response.length(); i++) {
                            JSONObject paciente = response.getJSONObject(i);

                            String nombre = paciente.getString("nombre");
                            String nombre2 = paciente.getString("nombre2");
                            String apellido = paciente.getString("apellido");
                            String apellido2 = paciente.getString("apellido2");
                            int idPaciente = paciente.getInt("idPaciente");

                            String nombreCompleto = nombre + " " + nombre2 + " " + apellido + " " + apellido2;
                            listaPacientes.add(nombreCompleto);
                            listaIdPacientes.add(idPaciente);
                        }

                        ArrayAdapter<String> adapter = new ArrayAdapter<>(EditarInfPaciente.this, android.R.layout.simple_spinner_item, listaPacientes);
                        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                        spinnerPacientesAsignados.setAdapter(adapter);

                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(EditarInfPaciente.this, "Error en la respuesta del servidor.", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(EditarInfPaciente.this, "Error de conexión: " + error.getMessage(), Toast.LENGTH_SHORT).show());

        requestQueue.add(jsonArrayRequest);
    }

    private void obtenerDatosPaciente(int idPaciente) {
        String url = "https://orangered-guanaco-980027.hostingersite.com/obtenerdatospaciente.php?idPaciente=" + idPaciente;

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.GET, url, null,
                response -> {
                    try {
                        editTextNomPac.setText(response.getString("nombre"));
                        editTextNomDosPac.setText(response.getString("nombre2"));
                        editTextApePac.setText(response.getString("apellido"));
                        editTextApeDosPac.setText(response.getString("apellido2"));
                        editTextDateFecNacPac.setText(response.getString("fechaNacimiento"));
                        editTextCorreoPac.setText(response.getString("correo"));
                        // Obtener el valor de género y asignarlo al Spinner
                        String genero = response.getString("genero");
                        if (genero.equals("F")) {
                            spinnerGeneroPac.setSelection(0); // Femenino
                        } else if (genero.equals("M")) {
                            spinnerGeneroPac.setSelection(1); // Masculino
                        } else if (genero.equals("O")) {
                            spinnerGeneroPac.setSelection(2); // Otro
                        }


                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(EditarInfPaciente.this, "Error en los datos recibidos del servidor.", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(EditarInfPaciente.this, "Error de conexión: " + error.getMessage(), Toast.LENGTH_SHORT).show());

        requestQueue.add(jsonObjectRequest);
    }


    private void actualizarDatosPaciente() {
        // Obtener los datos del paciente
        String nombre = editTextNomPac.getText().toString().trim();
        String nombre2 = editTextNomDosPac.getText().toString().trim();
        String apellido = editTextApePac.getText().toString().trim();
        String apellido2 = editTextApeDosPac.getText().toString().trim();
        String fechaNacimiento = editTextDateFecNacPac.getText().toString().trim();
        String correo = editTextCorreoPac.getText().toString().trim();

        String generoSeleccionado = spinnerGeneroPac.getSelectedItem().toString();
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



        // Obtener el ID del paciente seleccionado
        int idPacienteSeleccionado = listaIdPacientes.get(spinnerPacientesAsignados.getSelectedItemPosition());

        // Crear la URL de la solicitud
        String url = "https://orangered-guanaco-980027.hostingersite.com/actualizarinfpaciente.php"; // Cambia esto a tu URL real

        // Crear el objeto JSON para enviar
        JSONObject jsonObject = new JSONObject();
        try {
            jsonObject.put("idPaciente", idPacienteSeleccionado);
            jsonObject.put("nombre", nombre);
            jsonObject.put("nombre2", nombre2);
            jsonObject.put("apellido", apellido);
            jsonObject.put("apellido2", apellido2);
            jsonObject.put("fechaNacimiento", fechaNacimiento);
            jsonObject.put("genero", generoSeleccionado);
            jsonObject.put("correo", correo);
        } catch (JSONException e) {
            e.printStackTrace();
        }

        // Crear la solicitud
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                Request.Method.POST,
                url,
                jsonObject,
                response -> {
                    // Manejar la respuesta aquí
                    Toast.makeText(EditarInfPaciente.this, "Datos actualizados correctamente", Toast.LENGTH_SHORT).show();
                },
                error -> {
                    // Manejar el error
                    Toast.makeText(EditarInfPaciente.this, "Error al actualizar los datos", Toast.LENGTH_SHORT).show();
                });

        // Agregar la solicitud a la cola
        requestQueue.add(jsonObjectRequest);
    }






}