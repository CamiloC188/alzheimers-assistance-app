package com.example.memblu11;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.provider.OpenableColumns;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class MostrarFotos extends AppCompatActivity {
    private RecyclerView recyclerViewFotos;
    private PhotoAdapter fotoAdapter;
    private ArrayList<Foto> fotoList;
    private int idAlbum;
    private static final int REQUEST_CODE_PICK_IMAGE = 1;
    private Uri selectedImageUri;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mostrar_fotos);

        // Configurar RecyclerView para mostrar fotos en una cuadrícula

        recyclerViewFotos = findViewById(R.id.recyclerViewFotos);
        ImageView imageView7 = findViewById(R.id.imageView7);
        ImageView plussign = findViewById(R.id.plussign);
        recyclerViewFotos.setLayoutManager(new GridLayoutManager(this, 3)); // 3 columnas
        fotoList = new ArrayList<>();
        fotoAdapter = new PhotoAdapter(this, fotoList);
        recyclerViewFotos.setAdapter(fotoAdapter);

        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);
        idAlbum = sharedPreferences.getInt("idAlbum", -1);

        if (idAlbum != -1) {
            obtenerFotos(idAlbum);
        } else {
            Toast.makeText(this, "ID de álbum inválido", Toast.LENGTH_SHORT).show();
        }

        plussign.setOnClickListener(v -> mostrarDialogoCargarFoto());

        imageView7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Crear un Intent para iniciar la nueva actividad
                Intent intent = new Intent(MostrarFotos.this, Galeria.class);
                startActivity(intent); // Iniciar la nueva actividad
            }
        });
    }

    private void obtenerFotos(int idAlbum) {
        String url = "https://orangered-guanaco-980027.hostingersite.com/obtener_fotos.php?idAlbum=" + idAlbum; // Cambia a GET

        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                response -> {
                    try {
                        JSONArray jsonArray = new JSONArray(response);
                        fotoList.clear();

                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject fotoObject = jsonArray.getJSONObject(i);
                            String nombreFoto = fotoObject.getString("nombreFoto");
                            String rutaFoto = fotoObject.getString("rutaFoto");
                            int albumId = fotoObject.getInt("idAlbum");

                            Foto foto = new Foto(nombreFoto, rutaFoto, albumId);
                            fotoList.add(foto);
                        }
                        fotoAdapter.notifyDataSetChanged();
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Error en el formato de respuesta", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> {
                    error.printStackTrace(); // Imprime el error
                    Toast.makeText(this, "Error obteniendo fotos: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                }) {
            @Override
            protected Map<String, String> getParams() {
                // No necesitas esto si usas GET
                return null;
            }
        };

        RequestQueue requestQueue = Volley.newRequestQueue(this);
        requestQueue.add(stringRequest);
    }

    private void mostrarDialogoCargarFoto() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(getLayoutInflater().inflate(R.layout.activity_subir_foto, null));
        AlertDialog dialog = builder.create();
        dialog.show();

        Button buttonUpload = dialog.findViewById(R.id.button_upload);

        // Configura el botón para seleccionar y cargar la foto
        buttonUpload.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            startActivityForResult(intent, REQUEST_CODE_PICK_IMAGE);
            dialog.dismiss();
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_CODE_PICK_IMAGE && resultCode == RESULT_OK && data != null) {
            selectedImageUri = data.getData();

            if (selectedImageUri != null) {
                subirFoto(selectedImageUri);
            } else {
                Toast.makeText(this, "No se seleccionó ninguna foto", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void subirFoto(Uri imageUri) {
        String nombreFoto = getFileName(imageUri); // Obtiene el nombre del archivo
        new Thread(() -> {
            try {
                String boundary = "*****";
                String lineEnd = "\r\n";
                String charset = "UTF-8";

                HttpURLConnection connection = (HttpURLConnection) new URL("https://orangered-guanaco-980027.hostingersite.com/subir_foto.php").openConnection();
                connection.setDoOutput(true);
                connection.setDoInput(true);
                connection.setRequestMethod("POST");
                connection.setRequestProperty("Connection", "Keep-Alive");
                connection.setRequestProperty("Content-Type", "multipart/form-data;boundary=" + boundary);

                OutputStream outputStream = connection.getOutputStream();
                outputStream.write(("--" + boundary + lineEnd).getBytes());
                outputStream.write(("Content-Disposition: form-data; name=\"file\";filename=\"" + nombreFoto + "\"" + lineEnd).getBytes());
                outputStream.write(lineEnd.getBytes());

                // Usar ContentResolver para obtener el InputStream de la imagen
                try (InputStream inputStream = getContentResolver().openInputStream(imageUri)) {
                    if (inputStream != null) {
                        byte[] buffer = new byte[1024];
                        int bytesRead;
                        while ((bytesRead = inputStream.read(buffer)) != -1) {
                            outputStream.write(buffer, 0, bytesRead);
                        }
                    }
                }

                outputStream.write(lineEnd.getBytes());
                outputStream.write(("--" + boundary + lineEnd).getBytes());
                outputStream.write(("Content-Disposition: form-data; name=\"idAlbum\"" + lineEnd).getBytes()); // Añadir idAlbum aquí
                outputStream.write(lineEnd.getBytes());
                outputStream.write((idAlbum + lineEnd).getBytes()); // Enviar el valor de idAlbum
                outputStream.write(("--" + boundary + "--" + lineEnd).getBytes());

                // Obtener la respuesta
                int responseCode = connection.getResponseCode();
                if (responseCode == HttpURLConnection.HTTP_OK) {
                    // Aquí asumiendo que tienes la ruta de la imagen de alguna manera
                    String rutaFoto = "uploads/" + nombreFoto; // Cambia esto según la lógica de tu servidor

                    // Crear un nuevo objeto Foto
                    Foto nuevaFoto = new Foto(nombreFoto, rutaFoto, idAlbum);

                    // Actualizar la UI
                    runOnUiThread(() -> {
                        fotoList.add(nuevaFoto); // Agregar la nueva foto a la lista
                        fotoAdapter.notifyItemInserted(fotoList.size() - 1); // Notificar al adaptador que se ha agregado un nuevo elemento
                        Toast.makeText(this, "Foto cargada con éxito", Toast.LENGTH_SHORT).show();
                    });
                } else {
                    runOnUiThread(() -> Toast.makeText(this, "Error al cargar la foto", Toast.LENGTH_SHORT).show());
                }
            } catch (Exception e) {
                e.printStackTrace();
                runOnUiThread(() -> Toast.makeText(this, "Ocurrió un error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
            }
        }).start();
    }

    @SuppressLint("Range")
    private String getFileName(Uri uri) {
        String result = null;
        if (uri.getScheme().equals("content")) {
            try (Cursor cursor = getContentResolver().query(uri, null, null, null, null)) {
                if (cursor != null && cursor.moveToFirst()) {
                    result = cursor.getString(cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME));
                }
            }
        }
        if (result == null) {
            result = uri.getPath();
            int cut = result.lastIndexOf('/');
            if (cut != -1) {
                result = result.substring(cut + 1);
            }
        }
        return result;
    }


    private void guardarIdFoto(String idFoto) {
        SharedPreferences sharedPreferences = getSharedPreferences("mi_pref", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("idFoto", idFoto); // Guardar el idFoto
        editor.apply(); // Aplicar los cambios
    }
}
