package com.example.memblu11;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.format.DateFormat;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EditarActividades extends AppCompatActivity {

    private EditText searchPaciente;
    private LinearLayout linearActividadesMes;
    private ListView listViewPacientes, listViewActividades;
    private List<String> nombresPacientes;
    private List<Integer> idsPacientes;
    private RequestQueue requestQueue;
    private ArrayAdapter<String> pacientesAdapter;
    private int idPaciente;

    private static final String URL_PACIENTES = "https://orangered-guanaco-980027.hostingersite.com/obtener_pacientes_busqueda_cuidador.php";
    private static final String URL_ACTIVIDADES = "https://orangered-guanaco-980027.hostingersite.com/ver_todas_actividades.php";
    private static final String URL_ACTUALIZAR_ACTIVIDAD = "https://orangered-guanaco-980027.hostingersite.com/actualizar_actividad.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_actividades_programadas_cuidador);

        searchPaciente = findViewById(R.id.searchPaciente);
        listViewPacientes = findViewById(R.id.listViewPacientes);
        linearActividadesMes = findViewById(R.id.linearActividadesMes);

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

            cargarActividadesMesActual(idPaciente);
        });


        ImageView imageViewBackCPA = findViewById(R.id.imageViewBack);
        imageViewBackCPA.setOnClickListener(v -> finish());
    }

    private void showCustomToast(String message) {
        // Inflar el diseño del toast personalizado
        View toastView = getLayoutInflater().inflate(R.layout.custom_toast, null);
        TextView toastText = toastView.findViewById(R.id.toast_text);;

        // Configurar el mensaje y el icono del toast
        toastText.setText(message);

        // Crear y mostrar el toast personalizado
        Toast toast = new Toast(getApplicationContext());
        toast.setDuration(Toast.LENGTH_SHORT);
        toast.setView(toastView);
        toast.show();
    }

    private int obtenerIdUsuario() {
        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);
        return sharedPreferences.getInt("idUsuario", -1);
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
                        showCustomToast("No tienes pacientes asignados con el nombre que acabas de ingresar");
                    }
                },
                error -> Toast.makeText(this, "Error de conexión: " + error.getMessage(), Toast.LENGTH_SHORT).show());

        requestQueue.add(stringRequest);
    }

    private void cargarActividadesMesActual(int idPaciente) {
        String url = URL_ACTIVIDADES + "?idPaciente=" + idPaciente;

        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                response -> {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        String status = jsonObject.getString("status");

                        if (status.equals("success")) {
                            JSONArray actividadesArray = jsonObject.getJSONArray("actividades");

                            linearActividadesMes.removeAllViews();

                            for (int i = 0; i < actividadesArray.length(); i++) {
                                JSONObject actividad = actividadesArray.getJSONObject(i);
                                crearCardView(actividad);
                            }
                        } else {
                            Toast.makeText(this, "No se encontraron actividades para este mes.", Toast.LENGTH_SHORT).show();
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Error al procesar la respuesta: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Error de conexión: " + error.getMessage(), Toast.LENGTH_SHORT).show());

        requestQueue.add(stringRequest);
    }

    private void crearCardView(JSONObject actividad) throws JSONException {
        CardView cardView = new CardView(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        layoutParams.setMargins(16, 16, 16, 16);
        cardView.setLayoutParams(layoutParams);
        cardView.setRadius(16);
        cardView.setCardBackgroundColor(Color.parseColor("#939d9d"));
        cardView.setPadding(24, 24, 24, 24);
        cardView.setCardElevation(8);

        LinearLayout actividadLayout = new LinearLayout(this);
        actividadLayout.setOrientation(LinearLayout.VERTICAL);

        TextView textViewActividad = new TextView(this);
        textViewActividad.setText("Actividad: " + actividad.getString("nombreActividad"));
        textViewActividad.setTextSize(22);
        textViewActividad.setTextColor(Color.parseColor("#000000"));
        textViewActividad.setTypeface(Typeface.create("sans-serif-black", Typeface.NORMAL));
        actividadLayout.addView(textViewActividad);

        TextView textViewDescripcionActividad = new TextView(this);
        textViewDescripcionActividad.setText("Descripción: " + actividad.getString("descripcionActividad"));
        textViewDescripcionActividad.setTextSize(20);
        textViewDescripcionActividad.setTextColor(Color.parseColor("#000000"));
        textViewDescripcionActividad.setTypeface(Typeface.create("sans-serif-black", Typeface.NORMAL));
        actividadLayout.addView(textViewDescripcionActividad);

        TextView textViewFecha = new TextView(this);
        textViewFecha.setText("Fecha: " + actividad.getString("fechaActividad"));
        textViewFecha.setTextSize(20);
        textViewFecha.setTextColor(Color.parseColor("#000000"));
        textViewFecha.setTypeface(Typeface.create("sans-serif-black", Typeface.NORMAL));
        actividadLayout.addView(textViewFecha);

        TextView textViewHora = new TextView(this);
        textViewHora.setText("Desde " + actividad.getString("horainicio") + " hasta " + actividad.getString("horafin"));
        textViewHora.setTextColor(Color.BLACK);
        textViewHora.setTextSize(20);
        textViewHora.setTypeface(Typeface.create("sans-serif-medium", Typeface.NORMAL));
        actividadLayout.addView(textViewHora);

        Button buttonEditar = new Button(this);
        buttonEditar.setText("Editar");
        buttonEditar.setOnClickListener(v -> {
            try {
                mostrarDialogoEditar(actividad);
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        });
        actividadLayout.addView(buttonEditar);

        cardView.addView(actividadLayout);
        linearActividadesMes.addView(cardView);
    }
    private void mostrarDialogoEditar(JSONObject actividad) throws JSONException {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = this.getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_editar_actividad, null);
        builder.setView(dialogView);

        EditText editTextNombre = dialogView.findViewById(R.id.editTextNombre);
        EditText editTextFecha = dialogView.findViewById(R.id.editTextFecha);
        EditText editTextHoraInicio = dialogView.findViewById(R.id.editTextHoraInicio);
        EditText editTextHoraFin = dialogView.findViewById(R.id.editTextHoraFin);
        EditText editTextDescripcion = dialogView.findViewById(R.id.editTextDescripcion);
        Button buttonGuardar = dialogView.findViewById(R.id.buttonGuardar);

        // Rellenar los campos con los datos de la actividad
        editTextNombre.setText(actividad.getString("nombreActividad"));
        editTextFecha.setText(actividad.getString("fechaActividad"));
        editTextHoraInicio.setText(actividad.getString("horainicio"));
        editTextHoraFin.setText(actividad.getString("horafin"));
        editTextDescripcion.setText(actividad.getString("descripcionActividad"));

        // Obtener la fecha y hora actuales
        Calendar calendar = Calendar.getInstance();

        // Configurar la selección de fecha sin permitir fechas pasadas
        editTextFecha.setOnClickListener(v -> {
            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    this,
                    (view, year, month, dayOfMonth) -> {
                        calendar.set(Calendar.YEAR, year);
                        calendar.set(Calendar.MONTH, month);
                        calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                        editTextFecha.setText(dayOfMonth + "/" + (month + 1) + "/" + year);
                    },
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH)
            );
            datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis() - 1000);
            datePickerDialog.show();
        });

        // Configurar la selección de hora de inicio con restricción de horas pasadas en el día actual
        editTextHoraInicio.setOnClickListener(v -> {
            int hour = calendar.get(Calendar.HOUR_OF_DAY);
            int minute = calendar.get(Calendar.MINUTE);

            TimePickerDialog timePickerDialog = new TimePickerDialog(
                    this,
                    (view, selectedHour, selectedMinute) -> {
                        Calendar selectedTime = Calendar.getInstance();
                        selectedTime.set(Calendar.HOUR_OF_DAY, selectedHour);
                        selectedTime.set(Calendar.MINUTE, selectedMinute);

                        Calendar now = Calendar.getInstance();
                        // Si la fecha es hoy y la hora seleccionada es anterior a la actual, mostramos un mensaje de error
                        if (calendar.get(Calendar.YEAR) == now.get(Calendar.YEAR) &&
                                calendar.get(Calendar.DAY_OF_YEAR) == now.get(Calendar.DAY_OF_YEAR) &&
                                selectedTime.before(now)) {
                            Toast.makeText(this, "No puedes seleccionar una hora pasada", Toast.LENGTH_SHORT).show();
                        } else {
                            editTextHoraInicio.setText(String.format("%02d:%02d", selectedHour, selectedMinute));
                        }
                    },
                    hour,
                    minute,
                    DateFormat.is24HourFormat(this)
            );
            timePickerDialog.show();
        });

        // Configurar la selección de hora de fin con restricción de horas pasadas en el día actual
        editTextHoraFin.setOnClickListener(v -> {
            int hour = calendar.get(Calendar.HOUR_OF_DAY);
            int minute = calendar.get(Calendar.MINUTE);

            TimePickerDialog timePickerDialog = new TimePickerDialog(
                    this,
                    (view, selectedHour, selectedMinute) -> {
                        Calendar selectedTime = Calendar.getInstance();
                        selectedTime.set(Calendar.HOUR_OF_DAY, selectedHour);
                        selectedTime.set(Calendar.MINUTE, selectedMinute);

                        Calendar now = Calendar.getInstance();
                        // Si la fecha es hoy y la hora seleccionada es anterior a la actual, mostramos un mensaje de error
                        if (calendar.get(Calendar.YEAR) == now.get(Calendar.YEAR) &&
                                calendar.get(Calendar.DAY_OF_YEAR) == now.get(Calendar.DAY_OF_YEAR) &&
                                selectedTime.before(now)) {
                            Toast.makeText(this, "No puedes seleccionar una hora pasada", Toast.LENGTH_SHORT).show();
                        } else {
                            editTextHoraFin.setText(String.format("%02d:%02d", selectedHour, selectedMinute));
                        }
                    },
                    hour,
                    minute,
                    DateFormat.is24HourFormat(this)
            );
            timePickerDialog.show();
        });

        AlertDialog dialog = builder.create();

        buttonGuardar.setOnClickListener(v -> {
            String nuevoNombre = editTextNombre.getText().toString().trim();
            String nuevaFecha = editTextFecha.getText().toString().trim();
            String nuevaHoraInicio = editTextHoraInicio.getText().toString().trim();
            String nuevaHoraFin = editTextHoraFin.getText().toString().trim();
            String nuevaDescripcion = editTextDescripcion.getText().toString().trim();

            int idActividad;
            try {
                idActividad = actividad.getInt("idActividad");
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }

            actualizarActividad(idActividad, nuevoNombre, nuevaFecha, nuevaHoraInicio, nuevaHoraFin, nuevaDescripcion);
            dialog.dismiss();
        });

        dialog.show();
    }


    // Método para actualizar la actividad en el servidor
    private void actualizarActividad(int idActividad, String nuevoNombre, String nuevaFecha, String nuevaHoraInicio, String nuevaHoraFin, String nuevaDescripcion) {
        StringRequest stringRequest = new StringRequest(Request.Method.POST, URL_ACTUALIZAR_ACTIVIDAD,
                response -> {
                    // Registrar la respuesta en el log
                    Log.d("RespuestaServidor", "Respuesta: " + response);

                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        String status = jsonObject.getString("status");

                        if (status.equals("success")) {
                            Toast.makeText(this, "Actividad actualizada con éxito.", Toast.LENGTH_SHORT).show();
                            cargarActividadesMesActual(idPaciente);
                        } else {
                            Toast.makeText(this, "Error al actualizar la actividad.", Toast.LENGTH_SHORT).show();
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
                params.put("idActividad", String.valueOf(idActividad));
                params.put("nombreActividad", nuevoNombre);
                params.put("fechaActividad", nuevaFecha);
                params.put("horainicio", nuevaHoraInicio);
                params.put("horafin", nuevaHoraFin);
                params.put("descripcionActividad", nuevaDescripcion); // Añadir la descripción a los parámetros
                return params;
            }
        };

        requestQueue.add(stringRequest);
    }


}
