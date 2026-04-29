package com.example.memblu11;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.provider.OpenableColumns;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

public class SubirFotos extends AppCompatActivity {

    private static final int PICK_IMAGE_REQUEST = 1; // Código de solicitud
    private RecyclerView recyclerView;
    private PhotoAdapter photoAdapter;
    private ArrayList<Foto> photoPaths; // Lista que contendrá las rutas de las fotos
    private int idAlbum; // Asegúrate de tener el idAlbum que deseas subir

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_subir_foto);

        // Inicializa idAlbum de la actividad anterior o asigna un valor predeterminado
        idAlbum = getIntent().getIntExtra("idAlbum", -1);

        recyclerView = findViewById(R.id.recycler_view_photos);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Inicializa la lista de fotos
        photoPaths = new ArrayList<>();

        // Inicializa el adaptador
        photoAdapter = new PhotoAdapter(this, photoPaths);
        recyclerView.setAdapter(photoAdapter);

        Button uploadButton = findViewById(R.id.button_upload);
        uploadButton.setOnClickListener(v -> openGallery()); // Abre la galería
    }

    private void openGallery() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, PICK_IMAGE_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null) {
            Uri imageUri = data.getData();
            if (imageUri != null) {
                // Obtiene el nombre de la imagen desde el URI
                String nombreFoto = getFileName(imageUri);

                // Crea un objeto Foto y añádelo a la lista
                Foto newPhoto = new Foto(nombreFoto, imageUri.toString(), idAlbum);
                photoPaths.add(newPhoto);
                photoAdapter.notifyDataSetChanged(); // Notifica al adaptador que los datos han cambiado

                // Llama a la función para cargar la foto al servidor
                uploadPhoto(imageUri, nombreFoto);
            }
        }
    }

    private void uploadPhoto(Uri imageUri, String nombreFoto) {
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
                outputStream.write(("--" + boundary + "--" + lineEnd).getBytes());

                // Añadir el idAlbum al POST
                outputStream.write(("idAlbum=" + idAlbum + lineEnd).getBytes());

                outputStream.flush();
                outputStream.close();

                // Obteniendo la respuesta
                int responseCode = connection.getResponseCode();
                if (responseCode == HttpURLConnection.HTTP_OK) {
                    runOnUiThread(() -> Toast.makeText(this, "Foto cargada con éxito", Toast.LENGTH_SHORT).show());
                } else {
                    runOnUiThread(() -> Toast.makeText(this, "Error al cargar la foto", Toast.LENGTH_SHORT).show());
                }
            } catch (Exception e) {
                e.printStackTrace();
                runOnUiThread(() -> Toast.makeText(this, "Ocurrió un error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
            }
        }).start();
    }

    // Método para obtener el nombre del archivo desde el URI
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
}
