package com.example.memblu11;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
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

public class ProgramarActividad extends AppCompatActivity {

    private EditText searchPaciente;
    private ListView listViewPacientes;
    private List<String> nombresPacientes;
    private ArrayAdapter<String> pacientesAdapter;
    private EditText edtNombreActividad, edtDescripcionActividad;
    private Button btnProgramarActividad;
    private EditText btnSeleccionarFecha;
    private EditText btnHoraInicio, btnHoraFin;
    private RequestQueue requestQueue;
    private List<Integer> idsPacientes;
    private int idUsuario;
    private String fechaActividad, horaInicio, horaFin;
    private Calendar calendar;
    private int idPaciente;

    private static final String URL_PACIENTES = "https://orangered-guanaco-980027.hostingersite.com/obtener_pacientes_busqueda_cuidador.php";
    private static final String URL_PROGRAMAR_ACTIVIDAD = "https://orangered-guanaco-980027.hostingersite.com/programar_actividad.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_programar_actividades_cuidador);

        searchPaciente = findViewById(R.id.searchPaciente);
        listViewPacientes = findViewById(R.id.listViewPacientes);
        edtNombreActividad = findViewById(R.id.edtNombreActividad);
        edtDescripcionActividad = findViewById(R.id.edtDescripcionActividad);
        btnProgramarActividad = findViewById(R.id.btnProgramarActividad);
        btnSeleccionarFecha = findViewById(R.id.btnSeleccionarFecha);
        btnHoraInicio = findViewById(R.id.btnHoraInicio);
        btnHoraFin = findViewById(R.id.btnHoraFin);
        requestQueue = Volley.newRequestQueue(this);
        idsPacientes = new ArrayList<>();
        calendar = Calendar.getInstance();

        // Regresar a la actividad anterior
        ImageView imageViewBackCPA = findViewById(R.id.imageViewBackCPA);
        imageViewBackCPA.setOnClickListener(v -> finish());

        idUsuario = obtenerIdUsuario();

        btnSeleccionarFecha.setOnClickListener(v -> mostrarDatePicker());
        btnHoraInicio.setOnClickListener(v -> mostrarTimePicker(true));
        btnHoraFin.setOnClickListener(v -> mostrarTimePicker(false));

        nombresPacientes = new ArrayList<>();
        idsPacientes = new ArrayList<>();
        requestQueue = Volley.newRequestQueue(this);

        pacientesAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, nombresPacientes);
        listViewPacientes.setAdapter(pacientesAdapter);

        searchPaciente.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filtrarPacientes(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        listViewPacientes.setOnItemClickListener((parent, view, position, id) -> {
            idPaciente = idsPacientes.get(position);

            // Resaltar la fila seleccionada
            for (int i = 0; i < parent.getChildCount(); i++) {
                View itemView = parent.getChildAt(i);
                if (i == position) {
                    // Aquí cambias el color o cualquier estilo de la fila seleccionada
                    itemView.setBackgroundColor(Color.parseColor("#D3D3D3")); // Cambiar a un color claro
                } else {
                    itemView.setBackgroundColor(Color.TRANSPARENT); // Restaurar color de las demás filas
                }
            }
        });

        btnProgramarActividad.setOnClickListener(v -> programarActividad());
    }

    private void filtrarPacientes(String query) {
        int idUsuario = obtenerIdUsuario();
        if (idUsuario == -1) return;

        String url = URL_PACIENTES + "?idCuidador=" + idUsuario + "&search=" + query;
        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                response -> {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray pacientesArray = jsonObject.getJSONArray("pacientes");

                        nombresPacientes.clear();
                        idsPacientes.clear();

                        for (int i = 0; i < pacientesArray.length(); i++) {
                            JSONObject paciente = pacientesArray.getJSONObject(i);
                            nombresPacientes.add(paciente.getString("nombreCompleto"));
                            idsPacientes.add(paciente.getInt("idPaciente"));
                        }

                        pacientesAdapter.notifyDataSetChanged();
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Error al procesar la respuesta: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Error de conexión: " + error.getMessage(), Toast.LENGTH_SHORT).show());

        requestQueue.add(stringRequest);
    }

    private void mostrarDatePicker() {
        // Crear un calendario con la fecha actual
        final Calendar calendarActual = Calendar.getInstance();

        // Crear un DatePickerDialog y establecer la fecha mínima
        DatePickerDialog datePickerDialog = new DatePickerDialog(this, R.style.CustomDatePickerDialog,
                (view, year, month, dayOfMonth) -> {
                    calendar.set(Calendar.YEAR, year);
                    calendar.set(Calendar.MONTH, month);
                    calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);

                    // Formato en español
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", new Locale("es", "ES"));
                    fechaActividad = sdf.format(calendar.getTime());
                    btnSeleccionarFecha.setText(fechaActividad);
                },
                calendarActual.get(Calendar.YEAR), calendarActual.get(Calendar.MONTH), calendarActual.get(Calendar.DAY_OF_MONTH));

        // Establecer la fecha mínima seleccionable en el DatePicker (solo fechas actuales o futuras)
        datePickerDialog.getDatePicker().setMinDate(calendarActual.getTimeInMillis());

        // Establecer el idioma del DatePicker a español
        Locale locale = new Locale("es", "ES");
        Locale.setDefault(locale);
        Configuration config = new Configuration();
        config.locale = locale;
        getBaseContext().getResources().updateConfiguration(config, getBaseContext().getResources().getDisplayMetrics());

        // Mostrar el DatePicker
        datePickerDialog.show();
    }


    private void mostrarTimePicker(boolean esHoraInicio) {
        // Obtén la hora y minuto actuales
        final Calendar calendarActual = Calendar.getInstance();
        int horaActual = calendarActual.get(Calendar.HOUR_OF_DAY);
        int minutoActual = calendarActual.get(Calendar.MINUTE);

        // Crea el TimePickerDialog
        TimePickerDialog timePickerDialog = new TimePickerDialog(this,
                (view, hourOfDay, minute) -> {
                    // Compara si la hora seleccionada es mayor o igual a la actual
                    if (hourOfDay < horaActual || (hourOfDay == horaActual && minute < minutoActual)) {
                        // Si la hora seleccionada es anterior a la actual, muestra un mensaje de error
                        Toast.makeText(this, "Por favor selecciona una hora futura", Toast.LENGTH_SHORT).show();
                        return; // No actualizar la hora
                    }

                    // Si la hora es válida, actualiza la hora
                    calendar.set(Calendar.HOUR_OF_DAY, hourOfDay);
                    calendar.set(Calendar.MINUTE, minute);

                    // Formato de 12 horas con AM/PM
                    SimpleDateFormat sdf = new SimpleDateFormat("hh:mm a", new Locale("es", "ES"));
                    if (esHoraInicio) {
                        horaInicio = sdf.format(calendar.getTime());
                        btnHoraInicio.setText(horaInicio);
                    } else {
                        horaFin = sdf.format(calendar.getTime());
                        btnHoraFin.setText(horaFin);
                    }
                },
                horaActual, minutoActual, false); // Cambia a 'false' para formato 12 horas

        // Mostrar el TimePicker
        timePickerDialog.show();
    }



    private void programarActividad() {
        int idPacienteSeleccionado = idPaciente;
        String nombreActividad = edtNombreActividad.getText().toString().trim();
        String descripcionActividad = edtDescripcionActividad.getText().toString().trim();

        if (nombreActividad.isEmpty() || descripcionActividad.isEmpty() || fechaActividad == null) {
            Toast.makeText(this, "Por favor, completa todos los campos.", Toast.LENGTH_SHORT).show();
            return;
        }

        StringRequest stringRequest = new StringRequest(Request.Method.POST, URL_PROGRAMAR_ACTIVIDAD,
                response -> {
                    // Imprime la respuesta en el log
                    Log.d("ServerResponse", response);
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        String status = jsonObject.getString("status");

                        if (status.equals("success")) {
                            Toast.makeText(this, "Actividad programada correctamente.", Toast.LENGTH_SHORT).show();

                            // Limpiar los campos después de programar la actividad
                            edtNombreActividad.setText("");
                            edtDescripcionActividad.setText("");
                            btnSeleccionarFecha.setText("");
                            btnHoraInicio.setText("");
                            btnHoraFin.setText("");

                            // Restablecer valores de las variables
                            fechaActividad = null;
                            horaInicio = null;
                            horaFin = null;
                            idPaciente = 0;
                        } else {
                            Toast.makeText(this, "Error al programar la actividad.", Toast.LENGTH_SHORT).show();
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Error al procesar la respuesta: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Error de conexión: " + error.getMessage(), Toast.LENGTH_SHORT).show()) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("idCuidador", String.valueOf(idUsuario));
                params.put("idPaciente", String.valueOf(idPacienteSeleccionado));
                params.put("nombreActividad", nombreActividad);
                params.put("descripcionActividad", descripcionActividad);
                params.put("fechaActividad", fechaActividad);
                params.put("horaInicio", horaInicio);
                params.put("horaFin", horaFin);

                return params;
            }
        };

        requestQueue.add(stringRequest);
    }


    private int obtenerIdUsuario() {
        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);
        int idUsuario = sharedPreferences.getInt("idUsuario", -1);
        if (idUsuario == -1) {
            Toast.makeText(this, "Error: ID del usuario no encontrado.", Toast.LENGTH_SHORT).show();
        }
        return idUsuario;
    }
}

