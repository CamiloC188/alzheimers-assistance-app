package com.example.memblu11;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.util.Patterns;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.android.volley.toolbox.JsonArrayRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

public class SingUp extends AppCompatActivity {

    private EditText etNombre, etNombre2, etApellido, etApellido2, etFechaNacimiento, etGenero, etCorreo, etPassword, etConfirmPassword;
    private TextView TextViewPasarInicioSesion;
    private Spinner spinnerTipoUsuario, spinnerGenero;
    private RequestQueue requestQueue;
    private ProgressBar progressBar;
    private CheckBox checkboxTratamientoDatos;
    private ImageView imageViewShowPassword, imageViewShowPasswordConfirmed;
    private static final String URL_TIPOS_USUARIO = "https://orangered-guanaco-980027.hostingersite.com/consultarusuarios.php"; // Cambia a tu IP local
    private static final String URL_INSERTAR_USUARIO = "https://orangered-guanaco-980027.hostingersite.com/insert.php"; // Cambia a tu IP local
    private static final String URL_VERIFICAR_CORREO = "https://orangered-guanaco-980027.hostingersite.com/verifycorreo.php"; // Cambia a tu IP local
    private static final Pattern PASSWORD_PATTERN = Pattern.compile("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$");

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sing_up);

        // Inicializar los EditTexts y Spinner
        etNombre = findViewById(R.id.nombre);
        etNombre2 = findViewById(R.id.nombre2);
        etApellido = findViewById(R.id.apellido);
        etApellido2 = findViewById(R.id.apellido2);
        etFechaNacimiento = findViewById(R.id.fechanacimiento);
        TextView textViewDatos = findViewById(R.id.textViewDatos);
        imageViewShowPassword = findViewById(R.id.imageViewShowPassword);
        imageViewShowPasswordConfirmed = findViewById(R.id.imageViewShowPasswordConfirmed);
        etCorreo = findViewById(R.id.correo);
        etPassword = findViewById(R.id.password);
        spinnerTipoUsuario = findViewById(R.id.spinnerOptionsTipoUsuario);
        spinnerGenero = findViewById(R.id.spinnerGenero);
        checkboxTratamientoDatos = findViewById(R.id.checkboxTratamientoDatos);  // Nuevo campo de aceptación de datos
        TextViewPasarInicioSesion = findViewById(R.id.TextViewPasarInicioSesion);
        etConfirmPassword = findViewById(R.id.confirmpassword);

        progressBar = findViewById(R.id.progressBar);

        ArrayAdapter<CharSequence> adapterGenero = ArrayAdapter.createFromResource(
                this,
                R.array.generos_array,
                R.layout.spinner_item // Diseño personalizado para los ítems
        );
        adapterGenero.setDropDownViewResource(R.layout.spinner_item); // Diseño para el desplegable
        spinnerGenero.setAdapter(adapterGenero);

        // Agregar el TextWatcher a los campos
        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // Validar que solo contenga letras
                if (!s.toString().matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]*")) {
                    // Eliminar el último carácter si no es una letra
                    s = s.subSequence(0, s.length() - 1);
                    // Actualizar el EditText
                    ((EditText) ((View) getCurrentFocus()).findViewById(getCurrentFocus().getId())).setText(s);
                    showCustomToast("Solo se permiten letras");
                }
            }


            @Override
            public void afterTextChanged(Editable s) {}
        };

        etNombre.addTextChangedListener(textWatcher);
        etNombre2.addTextChangedListener(textWatcher);
        etApellido.addTextChangedListener(textWatcher);
        etApellido2.addTextChangedListener(textWatcher);

        requestQueue = Volley.newRequestQueue(this);

        // Configurar el evento de clic para mostrar/ocultar contraseña
        imageViewShowPassword.setOnClickListener(v -> {
            if (etPassword.getTransformationMethod() instanceof PasswordTransformationMethod) {
                etPassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                imageViewShowPassword.setImageResource(R.drawable.ic_visibility_icon);
            } else {
                etPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                imageViewShowPassword.setImageResource(R.drawable.ic_off_visibility_icon);
            }
            etPassword.setSelection(etPassword.getText().length());
        });

        imageViewShowPasswordConfirmed.setOnClickListener(v -> {
            if (etConfirmPassword.getTransformationMethod() instanceof PasswordTransformationMethod) {
                etConfirmPassword.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                imageViewShowPasswordConfirmed.setImageResource(R.drawable.ic_visibility_icon);
            } else {
                etConfirmPassword.setTransformationMethod(PasswordTransformationMethod.getInstance());
                imageViewShowPasswordConfirmed.setImageResource(R.drawable.ic_off_visibility_icon);
            }
            etConfirmPassword.setSelection(etConfirmPassword.getText().length());
        });


        TextViewPasarInicioSesion.setOnClickListener(v -> {
            // Crear un Intent para cambiar de actividad
            Intent intent = new Intent(SingUp.this, Login.class);
            startActivity(intent);  // Iniciar la actividad de inicio de sesión
        });

        textViewDatos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String url = "https://orangered-guanaco-980027.hostingersite.com//tratamientodedatos.html"; // URL del HTML
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse(url));
                startActivity(intent);
            }
        });

        // Cargar los tipos de usuario en el Spinner
        cargarTiposDeUsuario();

        // Configurar el botón de registro
        //findViewById(R.id.buttoninsert).setOnClickListener(v -> insertarUsuario());
        findViewById(R.id.buttoninsert).setOnClickListener(v -> verificarCorreoYRegistrar());

        // Configurar el DatePicker para la fecha de nacimiento
        etFechaNacimiento.setOnClickListener(v -> showDatePickerDialog());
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

    /*private void cargarTiposDeUsuario() {
        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(
                Request.Method.GET,
                URL_TIPOS_USUARIO,
                null,
                response -> {
                    ArrayList<String> options = new ArrayList<>();
                    ArrayList<Integer> optionIds = new ArrayList<>();
                    try {
                        for (int i = 0; i < response.length(); i++) {
                            JSONObject jsonObject = response.getJSONObject(i);
                            String option = jsonObject.getString("nombreTipoUsuario");
                            int optionId = jsonObject.getInt("idTipoUsuario");
                            options.add(option);
                            optionIds.add(optionId);
                        }

                        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                                SingUp.this,
                                android.R.layout.simple_spinner_item,
                                options
                        );
                        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                        spinnerTipoUsuario.setAdapter(adapter);
                        spinnerTipoUsuario.setTag(optionIds);

                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                },
                error -> {
                    showCustomToast("Error al obtener tipos de usuario");
                    error.printStackTrace();
                }
        );

        requestQueue.add(jsonArrayRequest);
    }*/

    private void cargarTiposDeUsuario() {
        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(
                Request.Method.GET,
                URL_TIPOS_USUARIO,
                null,
                response -> {
                    // Log para ver la respuesta del servidor como String
                    Log.d("API Response", response.toString());

                    ArrayList<String> options = new ArrayList<>();
                    ArrayList<Integer> optionIds = new ArrayList<>();
                    try {
                        // Verificar si la respuesta es un JSONArray válido
                        if (response instanceof JSONArray) {
                            for (int i = 0; i < response.length(); i++) {
                                JSONObject jsonObject = response.getJSONObject(i);
                                String option = jsonObject.getString("nombreTipoUsuario");
                                int optionId = jsonObject.getInt("idTipoUsuario");
                                options.add(option);
                                optionIds.add(optionId);
                            }

                            // Configurar el adaptador personalizado
                            ArrayAdapter<String> adapter = new ArrayAdapter<>(
                                    SingUp.this,
                                    R.layout.spinner_item, // Tu diseño personalizado
                                    options
                            );
                            adapter.setDropDownViewResource(R.layout.spinner_item); // Diseño para el desplegable
                            spinnerTipoUsuario.setAdapter(adapter);

                            // Guardar los IDs como tag para uso futuro
                            spinnerTipoUsuario.setTag(optionIds);
                        } else {
                            // Si la respuesta no es un JSONArray, mostrar un mensaje
                            showCustomToast("Respuesta inesperada del servidor: " + response.toString());
                        }

                    } catch (JSONException e) {
                        e.printStackTrace();
                        Log.e("API Error", "Error al procesar la respuesta JSON: " + e.getMessage());
                        showCustomToast("Error al procesar la respuesta del servidor");
                    }
                },
                error -> {
                    String errorMessage;
                    if (error.networkResponse != null) {
                        errorMessage = "Error de red: " + error.networkResponse.statusCode;
                    } else {
                        errorMessage = "Error desconocido: " + error.getMessage();
                    }
                    Log.e("API Error", errorMessage);
                    showCustomToast(errorMessage);
                }
        );

        requestQueue.add(jsonArrayRequest);
    }



    private void verificarCorreoYRegistrar() {
        String correo = etCorreo.getText().toString().trim();

        if (!checkboxTratamientoDatos.isChecked()) {
            showCustomToast("Debes aceptar el tratamiento de datos personales para registrarte.");
            return;
        }

        if (correo.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            showCustomToast("Correo inválido. Por favor, ingresa un correo válido.");
            return;
        }


        // Mostrar el ProgressBar al iniciar la solicitud de red
        progressBar.setVisibility(View.VISIBLE);

        StringRequest stringRequest = new StringRequest(
                Request.Method.POST,
                URL_VERIFICAR_CORREO,
                response -> {
                    // Utiliza un Handler para retrasar la ocultación del ProgressBar
                    new Handler().postDelayed(() -> {
                        progressBar.setVisibility(View.GONE); // Ocultar el ProgressBar después de 1 segundo
                        try {
                            JSONObject jsonResponse = new JSONObject(response);
                            if (jsonResponse.has("error")) {
                                showCustomToast(jsonResponse.getString("error"));
                            } else {
                                insertarUsuario();
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }, 1500); // 1000 ms = 1 segundo
                },
                error -> {
                    progressBar.setVisibility(View.GONE); // Ocultar el ProgressBar si hay un error
                    showCustomToast("Error al verificar el correo: " + error.getMessage());
                }
        ) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("correo", correo);
                return params;
            }
        };

        requestQueue.add(stringRequest);
    }



    private void showDatePickerDialog() {
        final Calendar calendar = Calendar.getInstance();
        int currentYear = calendar.get(Calendar.YEAR);

        // Configurar límites de fecha (100 años atrás y 18 años atrás)
        calendar.set(currentYear - 18, Calendar.DECEMBER, 31);
        long maxDate = calendar.getTimeInMillis();
        calendar.set(currentYear - 100, Calendar.JANUARY, 1);
        long minDate = calendar.getTimeInMillis();

        // Crear el DatePickerDialog con el rango de fechas configurado
        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this, (view, selectedYear, selectedMonth, selectedDay) -> {
            Calendar selectedDate = Calendar.getInstance();
            selectedDate.set(selectedYear, selectedMonth, selectedDay);
            int age = currentYear - selectedYear;

            // Validar edad entre 18 y 100 años
            if (age < 18 || age > 100) {
                showCustomToast("No tienes la edad necesaria para registrarte. Debes tener entre 18 y 100 años.");
            } else {
                String formattedDate = selectedYear + "-" + (selectedMonth + 1) + "-" + selectedDay;
                etFechaNacimiento.setText(formattedDate);
            }
        }, currentYear - 18, calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH));

        // Aplicar los límites de fecha al DatePicker
        datePickerDialog.getDatePicker().setMaxDate(maxDate);
        datePickerDialog.getDatePicker().setMinDate(minDate);
        datePickerDialog.show();
    }



    private void insertarUsuario() {
        progressBar.setVisibility(View.VISIBLE);

        String nombre = etNombre.getText().toString().trim();
        String nombre2 = etNombre2.getText().toString().trim();
        String apellido = etApellido.getText().toString().trim();
        String apellido2 = etApellido2.getText().toString().trim();
        String fechaNacimiento = etFechaNacimiento.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String correo = etCorreo.getText().toString().trim();
        String genero = getGeneroSeleccionado();
        String confirmPassword = etConfirmPassword.getText().toString().trim();

        if (!genero.equals("M") && !genero.equals("F") && !genero.equals("O")) {
            showCustomToast("Género inválido. Solo se permite M, F o O.");
            progressBar.setVisibility(View.GONE);
            return;
        }

        if (correo.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            showCustomToast("Correo inválido. Por favor, ingresa un correo válido.");
            progressBar.setVisibility(View.GONE);
            return;
        }

        if (!PASSWORD_PATTERN.matcher(password).matches()) {
            showCustomToast("Contraseña inválida. Debe contener al menos una mayúscula, una minúscula, un número y un signo especial.");
            progressBar.setVisibility(View.GONE);
            return;
        }

        if (!password.equals(confirmPassword)) {
            showCustomToast("Las contraseñas no coinciden. Inténtalo de nuevo.");
            return;
        }

        if (nombre.isEmpty() || apellido.isEmpty() || fechaNacimiento.isEmpty() || password.isEmpty()) {
            showCustomToast("Por favor, completa todos los campos");
            progressBar.setVisibility(View.GONE);
            return;
        }

        if (!isFechaNacimientoValida(fechaNacimiento)) {
            showCustomToast("Fecha de nacimiento inválida. Debe ser una fecha pasada y en el formato correcto (YYYY-MM-DD).");
            progressBar.setVisibility(View.GONE);
            return;
        }

        int selectedPosition = spinnerTipoUsuario.getSelectedItemPosition();
        ArrayList<Integer> optionIds = (ArrayList<Integer>) spinnerTipoUsuario.getTag();
        int idTipoUsuario = optionIds.get(selectedPosition);

        StringRequest stringRequest = new StringRequest(
                Request.Method.POST,
                URL_INSERTAR_USUARIO,
                response -> {
                    // Muestra el Toast de éxito antes de ocultar el ProgressBar
                    showCustomToast("Usuario registrado correctamente");

                    // Utiliza un Handler para retrasar la ocultación del ProgressBar
                    new Handler().postDelayed(() -> {
                        progressBar.setVisibility(View.GONE);
                        // Resetear los campos
                        resetFields();

                        // Redirigir a la pantalla de inicio de sesión
                        Intent intent = new Intent(SingUp.this, Login.class);
                        startActivity(intent);
                        finish();  // Opcional: cerrar la actividad actual para evitar que el usuario vuelva a ella con el botón de atrás
                    }, 1500); // 1000 ms = 1 segundo

                },
                error -> {
                    progressBar.setVisibility(View.GONE);
                    showCustomToast("Error al registrar usuario");
                    error.printStackTrace();
                }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("nombre", nombre);
                params.put("nombre2", nombre2);
                params.put("apellido", apellido);
                params.put("apellido2", apellido2);
                params.put("fechaNacimiento", fechaNacimiento);
                params.put("genero", genero);
                params.put("correo", correo);
                params.put("idTipoUsuario", String.valueOf(idTipoUsuario));
                params.put("password", password);
                return params;
            }
        };

        requestQueue.add(stringRequest);
    }


    private String getGeneroSeleccionado() {
        String seleccionado = spinnerGenero.getSelectedItem().toString();
        switch (seleccionado) {
            case "Masculino":
                return "M";
            case "Femenino":
                return "F";
            case "Otro":
                return "O";
            default:
                return "";
        }
    }

    // Método para resetear los campos
    private void resetFields() {
        etNombre.setText("");
        etNombre2.setText("");
        etApellido.setText("");
        etApellido2.setText("");
        etFechaNacimiento.setText("");
        spinnerGenero.setSelection(0);
        etCorreo.setText("");
        etPassword.setText("");
        spinnerTipoUsuario.setSelection(0); // Restablecer el Spinner al primer elemento
        checkboxTratamientoDatos.setChecked(false); // Desmarcar el checkbox
    }

    private boolean isFechaNacimientoValida(String fechaNacimiento) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.ROOT);
            sdf.setLenient(false);
            Date fecha = sdf.parse(fechaNacimiento);

            if (fecha != null) {
                return !fecha.after(new Date());
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return false;
    }
}
