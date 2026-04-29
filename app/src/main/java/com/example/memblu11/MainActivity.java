package com.example.memblu11;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.google.firebase.messaging.FirebaseMessaging;

import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ImageView imageView = findViewById(R.id.imageView);

        // Cargar el GIF usando Glide y controlar la repetición
        Glide.with(this)
                .asGif()
                .load(R.drawable.animacionbienvenida2)
                .listener(new RequestListener<GifDrawable>() {
                    @Override
                    public boolean onLoadFailed(@Nullable GlideException e, Object model, Target<GifDrawable> target, boolean isFirstResource) {
                        // Mostrar un mensaje de error si el GIF falla al cargar
                        Toast.makeText(MainActivity.this, "Error al cargar el GIF", Toast.LENGTH_SHORT).show();
                        return false;
                    }

                    @Override
                    public boolean onResourceReady(GifDrawable resource, Object model, Target<GifDrawable> target, DataSource dataSource, boolean isFirstResource) {
                        // Configura el GIF para que se reproduzca solo una vez
                        resource.setLoopCount(1);
                        return false;  // Dejar que Glide continúe con el manejo de la imagen
                    }
                })
                .into(imageView);

        // Retraso para cambiar de actividad
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // Intent para cambiar a la nueva actividad (por ejemplo, SingUp)
                Intent intent = new Intent(MainActivity.this, Login.class);
                startActivity(intent);
                finish(); // Finaliza la actividad actual para que no se pueda volver a ella con el botón de retroceso
            }
        }, 6200);  // Puedes ajustar el tiempo aquí si lo deseas
    }

}
// 5000 milisegundos = 5 segundos*/

        /*new CheckConnectionTask().execute("http://10.0.2.2/memblu/test.php");
        Button loginButton = findViewById(R.id.btnlogin);
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, SingUp.class);
                startActivity(intent);
            }
        });
    }

    private class CheckConnectionTask extends AsyncTask<String, Void, String> {

        @Override
        protected String doInBackground(String... urls) {
            String result = "";
            try {
                URL url = new URL(urls[0]);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");

                BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                String inputLine;

                while ((inputLine = in.readLine()) != null) {
                    result += inputLine;
                }
                in.close();
            } catch (Exception e) {
                result = "Error en la conexión: " + e.getMessage();
            }
            return result;
        }

        @Override
        protected void onPostExecute(String result) {
            // Mostrar el resultado en un Toast
            Toast.makeText(MainActivity.this, result, Toast.LENGTH_LONG).show();
        }*/




