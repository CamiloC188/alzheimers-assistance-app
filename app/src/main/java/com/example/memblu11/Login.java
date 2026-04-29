package com.example.memblu11;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.util.Patterns;
import android.app.ProgressDialog;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.firebase.messaging.FirebaseMessaging;

import org.json.JSONException;
import org.json.JSONObject;

import java.sql.Date;
import java.util.HashMap;
import java.util.Map;

public class Login extends AppCompatActivity {

    private EditText etCorreo, etPassword;
    private Button btnLogin;
    private ProgressBar progressBar;
    private RequestQueue requestQueue;
    private static final String URL_LOGIN = "https://orangered-guanaco-980027.hostingersite.com/login.php"; // Cambia a tu IP local
    private static final String URL_INSERT_TOKEN = "https://orangered-guanaco-980027.hostingersite.com/insertToken.php"; // Cambia esta URL según tu configuración
    private String fcmToken;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etCorreo = findViewById(R.id.editTextTextEmailAddressIS);
        etPassword = findViewById(R.id.editTextTextPasswordIS);
        btnLogin = findViewById(R.id.buttonIniciosesion);
        ImageView imageViewShowPassword = findViewById(R.id.imageViewShowPassword);

        requestQueue = Volley.newRequestQueue(this);

        progressBar = findViewById(R.id.progressBar);

        // Obtener el token del dispositivo (FCM)
        obtenerFcmToken();

        btnLogin.setOnClickListener(v -> iniciarSesion());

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

        TextView textViewTipoPacienteIS = findViewById(R.id.textViewTipoPacienteIS);
        textViewTipoPacienteIS.setOnClickListener(v -> {
            Intent intent = new Intent(Login.this, SingUp.class);
            startActivity(intent);
        });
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


    private void iniciarSesion() {
        String correo = etCorreo.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // Validar campos
        if (correo.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            showCustomToast("Por favor, ingresa un correo válido.");
            return;
        }

        if (password.isEmpty()) {
            showCustomToast("Por favor, ingresa la contraseña.");
            return;
        }

        progressBar.setVisibility(View.VISIBLE); // Mostrar el ProgressBar

        realizarPeticionLogin(correo, password, fcmToken);
    }

    private void realizarPeticionLogin(String correo, String password, String fcmToken) {
        StringRequest stringRequest = new StringRequest(
                Request.Method.POST,
                URL_LOGIN,
                response -> {
                    // Manejo de respuesta exitosa
                    new Handler(Looper.getMainLooper()).postDelayed(() -> {
                        progressBar.setVisibility(View.GONE); // Ocultar el ProgressBar

                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            String status = jsonObject.getString("status");

                            if (status.equals("success")) {
                                // Obtener datos y guardar en SharedPreferences
                                int idUsuario = jsonObject.getInt("idUsuario");
                                int idTipoUsuario = jsonObject.getInt("idTipoUsuario");
                                String nombre = jsonObject.getString("nombre");
                                String nombre2 = jsonObject.getString("nombre2");
                                String apellido = jsonObject.getString("apellido");
                                String apellido2 = jsonObject.getString("apellido2");
                                Date fechaNacimiento = Date.valueOf(jsonObject.getString("fechaNacimiento"));
                                String genero = jsonObject.getString("genero");
                                String correoUsuario = jsonObject.getString("correo");

                                // Guardar en SharedPreferences
                                SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);
                                SharedPreferences.Editor editor = sharedPreferences.edit();
                                editor.putInt("idUsuario", idUsuario);
                                editor.putString("nombre", nombre);
                                editor.putString("nombre2", nombre2);
                                editor.putString("apellido", apellido);
                                editor.putString("apellido2", apellido2);
                                editor.putString("fechaNacimiento", String.valueOf(fechaNacimiento));
                                editor.putString("genero", genero);
                                editor.putString("correo", correoUsuario);
                                editor.apply();

                                // Insertar el token en la tabla correspondiente
                                insertarToken(idUsuario, fcmToken);

                                // Redirigir a la actividad correspondiente
                                if (idTipoUsuario == 1) {
                                    Intent intent = new Intent(Login.this, ActividadPrincipalPaciente.class);
                                    startActivity(intent);
                                } else if (idTipoUsuario == 2) {
                                    Intent intent = new Intent(Login.this, ActividadPrincipalCuidador.class);
                                    startActivity(intent);
                                }

                                finish(); // Cerrar la actividad de login
                            } else {
                                showCustomToast(jsonObject.getString("message"));
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                            showCustomToast("Error al procesar la respuesta: " + e.getMessage());
                        }
                    }, 1000); // Retardo de 1 segundo (1000 ms)

                },
                error -> {
                    progressBar.setVisibility(View.GONE); // Ocultar el ProgressBar si hay un error
                    showCustomToast("Error de conexión: " + error.getMessage());
                    error.printStackTrace();
                }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("correo", correo);
                params.put("password", password);
                params.put("fcmToken", fcmToken); // Enviar el token al servidor
                return params;
            }
        };

        requestQueue.add(stringRequest);
    }

    private void insertarToken(int idUsuario, String fcmToken) {
        StringRequest tokenRequest = new StringRequest(
                Request.Method.POST,
                URL_INSERT_TOKEN,
                response -> Log.d("TOKEN", "Token insertado exitosamente: " + response),
                error -> Log.e("TOKEN", "Error al insertar el token: " + error.getMessage())) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("idUsuario", String.valueOf(idUsuario));
                params.put("tokenDevice", fcmToken);
                return params;
            }
        };

        requestQueue.add(tokenRequest);
    }


    private void obtenerFcmToken() {
        FirebaseMessaging.getInstance().getToken()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        fcmToken = task.getResult();
                        Log.d("TOKEN", "Token obtenido: " + fcmToken);
                    } else {
                        Log.e("TOKEN", "No se pudo obtener el token.");
                    }
                });
    }


}
