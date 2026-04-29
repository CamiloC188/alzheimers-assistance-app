package com.example.memblu11;

import android.app.Dialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.provider.MediaStore;
import android.provider.OpenableColumns;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class Galeria extends AppCompatActivity {

    private static final int PICK_IMAGE_REQUEST = 1;

    private RecyclerView recyclerViewAlbums;
    private AlbumAdapter albumAdapter;
    private List<Album> albumList = new ArrayList<>();
    private Uri coverUri; // Almacena la URI de la imagen seleccionada
    private ImageView coverImageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_galeria);

        ImageView imageView27 = findViewById(R.id.mispacientes);
        ImageView imageView3 = findViewById(R.id.actividad);
        ImageView imageView23 = findViewById(R.id.imageView23);
        ImageView imageView7 = findViewById(R.id.imageView7);

        // Inicialización de las vistas
        recyclerViewAlbums = findViewById(R.id.recyclerViewAlbums);
        recyclerViewAlbums.setLayoutManager(new LinearLayoutManager(this));


        albumAdapter = new AlbumAdapter(albumList, this, album -> {
            guardarIdAlbum(album.getIdAlbum());
            Intent intent = new Intent(Galeria.this, MostrarFotos.class);
            startActivity(intent);
        });
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2);
        recyclerViewAlbums.setLayoutManager(gridLayoutManager);
        recyclerViewAlbums.setAdapter(albumAdapter);

        // Cargar álbumes desde el servidor
        obtenerAlbumes();

        ImageView plussign = findViewById(R.id.plussign);
        plussign.setOnClickListener(v -> showCreateAlbumDialog());

        imageView23.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Crear un Intent para iniciar la nueva actividad
                Intent intent = new Intent(Galeria.this, ActividadPrincipalPaciente.class);
                startActivity(intent); // Iniciar la nueva actividad
            }
        });

        imageView27.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Crear un Intent para iniciar la nueva actividad
                Intent intent = new Intent(Galeria.this, ListaJuegos.class);
                startActivity(intent); // Iniciar la nueva actividad
            }
        });

        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Crear un Intent para iniciar la nueva actividad
                Intent intent = new Intent(Galeria.this, MenuActividades.class);
                startActivity(intent); // Iniciar la nueva actividad
            }
        });

        imageView7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Crear un Intent para iniciar la nueva actividad
                Intent intent = new Intent(Galeria.this, ActividadPrincipalPaciente.class);
                startActivity(intent); // Iniciar la nueva actividad
            }
        });

    }

    private void showCreateAlbumDialog() {
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.activity_crear_album);

        EditText edittextAlbumName = dialog.findViewById(R.id.edittext_album_name);
        Button buttonCreateAlbum = dialog.findViewById(R.id.button_create_album);
        coverImageView = dialog.findViewById(R.id.image_cover);
        Button buttonSelectCover = dialog.findViewById(R.id.button_select_cover);

        // Selección de la imagen de portada
        buttonSelectCover.setOnClickListener(v -> openImagePicker());

        // Crear álbum
        buttonCreateAlbum.setOnClickListener(v -> {
            String albumName = edittextAlbumName.getText().toString().trim();
            int idUsuario = obtenerIdUsuario();

            if (!albumName.isEmpty() && coverUri != null) {
                new CrearAlbumTask().execute(albumName, String.valueOf(idUsuario), coverUri.toString());
                dialog.dismiss();
            } else {
                Toast.makeText(Galeria.this, "Ingresa un nombre y selecciona una portada", Toast.LENGTH_SHORT).show();
            }
        });

        dialog.show();
    }

    private void openImagePicker() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, PICK_IMAGE_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null) {
            coverUri = data.getData(); // Guarda la URI seleccionada
            if (coverUri != null) {
                Log.d("Galeria", "URI seleccionada: " + coverUri);

                // Cargar la imagen con Glide
                Glide.with(this)
                        .load(coverUri)
                        .error(R.drawable.error_image) // Imagen de error si la carga falla
                        .into(coverImageView);
            } else {
                Log.e("Galeria", "Error: URI seleccionada es null");
            }
        } else {
            Log.e("Galeria", "Error: No se recibió una imagen");
        }
    }

    private class CrearAlbumTask extends AsyncTask<String, Void, String> {
        @Override
        protected String doInBackground(String... params) {
            String albumName = params[0];
            String idUsuario = params[1];
            Uri coverUri = Uri.parse(params[2]);

            Log.d("Galeria", "Creando álbum: " + albumName + ", ID Usuario: " + idUsuario + ", Cover URI: " + coverUri);

            HttpURLConnection conn = null;
            try {
                URL url = new URL("https://orangered-guanaco-980027.hostingersite.com/crear_album.php");
                conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");
                conn.setDoOutput(true);
                String boundary = "*****";
                conn.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + boundary);

                try (DataOutputStream dos = new DataOutputStream(conn.getOutputStream())) {
                    // Envío de datos del álbum
                    dos.writeBytes("--" + boundary + "\r\n");
                    dos.writeBytes("Content-Disposition: form-data; name=\"nombreAlbum\"\r\n\r\n" + albumName + "\r\n");

                    dos.writeBytes("--" + boundary + "\r\n");
                    dos.writeBytes("Content-Disposition: form-data; name=\"idUsuario\"\r\n\r\n" + idUsuario + "\r\n");

                    // Subida de la imagen si el URI no es nulo
                    if (coverUri != null) {
                        uploadCoverImage(dos, coverUri);
                    } else {
                        Log.e("Galeria", "Error: Cover URI es null");
                    }

                    dos.writeBytes("--" + boundary + "--\r\n");
                    dos.flush(); // Asegúrate de que los datos se envíen
                }

                int responseCode = conn.getResponseCode();
                Log.d("Galeria", "Código de respuesta al crear álbum: " + responseCode);

                if (responseCode == HttpURLConnection.HTTP_OK) {
                    InputStream inputStream = conn.getInputStream();
                    BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
                    StringBuilder responseBuilder = new StringBuilder();
                    String line;
                    while ((line = reader.readLine()) != null) {
                        responseBuilder.append(line);
                    }
                    Log.d("Galeria", "Respuesta del servidor: " + responseBuilder.toString());
                    return "Álbum creado exitosamente";
                } else {
                    String errorMessage = "Error en el servidor, código: " + responseCode;
                    Log.e("Galeria", errorMessage);
                    return errorMessage;
                }

            } catch (Exception e) {
                e.printStackTrace();
                return "Error: " + e.getMessage();
            } finally {
                if (conn != null) {
                    conn.disconnect();
                }
            }
        }

        @Override
        protected void onPostExecute(String result) {
            super.onPostExecute(result);
            Log.d("Galeria", "Resultado de CrearAlbumTask: " + result);
            Toast.makeText(Galeria.this, result, Toast.LENGTH_LONG).show();

            // Llama a obtenerAlbumes para refrescar la lista de álbumes
            obtenerAlbumes();
        }

        private void uploadCoverImage(DataOutputStream dos, Uri coverUri) {
            try {
                String boundary = "*****";
                String lineEnd = "\r\n";

                // Obtener el nombre de la imagen del URI
                String nombreFoto = getFileName(coverUri);

                // Enviar la imagen
                dos.writeBytes("--" + boundary + "\r\n");
                dos.writeBytes("Content-Disposition: form-data; name=\"coverImage\"; filename=\"" + nombreFoto + "\"" + lineEnd);
                dos.writeBytes("Content-Type: image/jpeg" + lineEnd); // Cambia el tipo si es necesario
                dos.writeBytes(lineEnd);

                // Obtener el InputStream a través del ContentResolver
                try (InputStream inputStream = getContentResolver().openInputStream(coverUri)) {
                    if (inputStream != null) {
                        byte[] buffer = new byte[1024];
                        int bytesRead;
                        while ((bytesRead = inputStream.read(buffer)) != -1) {
                            dos.write(buffer, 0, bytesRead);
                        }
                    } else {
                        Log.e("Galeria", "Error: No se pudo obtener el InputStream de la imagen");
                    }
                }

                dos.writeBytes(lineEnd);
            } catch (Exception e) {
                e.printStackTrace();
                runOnUiThread(() -> Toast.makeText(Galeria.this, "Error al subir la imagen: " + e.getMessage(), Toast.LENGTH_SHORT).show());
            }
        }
    }

    private String getFileName(Uri uri) {
        String result = null;

        // Verificar que el esquema del URI sea "content"
        if ("content".equals(uri.getScheme())) {
            try (Cursor cursor = getContentResolver().query(uri, null, null, null, null)) {
                if (cursor != null && cursor.moveToFirst()) {
                    int nameIndex = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME);

                    // Verificar si la columna DISPLAY_NAME está disponible en el cursor
                    if (nameIndex != -1) {
                        result = cursor.getString(nameIndex);
                    }
                }
            } catch (Exception e) {
                Log.e("Galeria", "Error al obtener el nombre del archivo: " + e.getMessage());
            }
        }

        // Si no se pudo obtener un nombre, usar el segmento de la última parte del URI
        if (result == null) {
            result = uri.getLastPathSegment();
        }

        return result;
    }


    /*private void obtenerAlbumes() {
        int idUsuario = obtenerIdUsuario();
        String url = "http://192.168.1.5/memblu/obtener_albumes.php?idUsuario=" + idUsuario;

        new Thread(() -> {
            try {
                HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
                connection.setRequestMethod("GET");

                int responseCode = connection.getResponseCode();
                if (responseCode == HttpURLConnection.HTTP_OK) {
                    InputStream inputStream = connection.getInputStream();
                    BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
                    StringBuilder response = new StringBuilder();
                    String line;
                    while ((line = reader.readLine()) != null) {
                        response.append(line);
                    }
                    reader.close();

                    JSONArray jsonArray = new JSONArray(response.toString());
                    albumList.clear();
                    for (int i = 0; i < jsonArray.length(); i++) {
                        JSONObject jsonObject = jsonArray.getJSONObject(i);
                        Album album = new Album(jsonObject.getInt("idAlbum"),
                                jsonObject.getString("nombreAlbum"),
                                jsonObject.getInt("idUsuario"),
                                jsonObject.getString("portada"));
                        albumList.add(album);
                    }

                    runOnUiThread(() -> {
                        albumAdapter.notifyDataSetChanged();
                        Toast.makeText(this, albumList.isEmpty() ? "No se encontraron álbumes" : "Álbumes cargados", Toast.LENGTH_SHORT).show();
                    });
                } else {
                    runOnUiThread(() -> Toast.makeText(this, "Error al obtener álbumes, código: " + responseCode, Toast.LENGTH_SHORT).show());
                }
            } catch (Exception e) {
                e.printStackTrace();
                runOnUiThread(() -> Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
            }
        }).start();
    }*/

    private void obtenerAlbumes() {
        int idUsuario = obtenerIdUsuario();
        String url = "https://orangered-guanaco-980027.hostingersite.com/obtener_albumes.php?idUsuario=" + idUsuario;

        new Thread(() -> {
            HttpURLConnection connection = null;
            try {
                connection = (HttpURLConnection) new URL(url).openConnection();
                connection.setRequestMethod("GET");

                int responseCode = connection.getResponseCode();
                if (responseCode == HttpURLConnection.HTTP_OK) {
                    InputStream inputStream = connection.getInputStream();
                    BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
                    StringBuilder response = new StringBuilder();
                    String line;
                    while ((line = reader.readLine()) != null) {
                        response.append(line);
                    }
                    reader.close();

                    // Procesar la respuesta JSON
                    procesarRespuestaJSON(response.toString());
                } else {
                    mostrarMensajeError("Error al obtener álbumes, código: " + responseCode);
                }
            } catch (Exception e) {
                e.printStackTrace();
                mostrarMensajeError("Error: " + e.getMessage());
            } finally {
                if (connection != null) {
                    connection.disconnect();
                }
            }
        }).start();
    }

    private void procesarRespuestaJSON(String jsonResponse) {
        try {
            // Verifica si la respuesta es vacía o un array vacío
            if (jsonResponse == null || jsonResponse.isEmpty() || jsonResponse.equals("[]")) {
                runOnUiThread(() -> {
                    Toast.makeText(this, "No tienes álbumes creados, crea uno.", Toast.LENGTH_SHORT).show();
                });
                return;
            }

            // Procesa la respuesta JSON si contiene álbumes
            JSONArray jsonArray = new JSONArray(jsonResponse);
            albumList.clear();
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject jsonObject = jsonArray.getJSONObject(i);
                Album album = new Album(
                        jsonObject.getInt("idAlbum"),
                        jsonObject.getString("nombreAlbum"),
                        jsonObject.getInt("idUsuario"),
                        jsonObject.getString("portada")
                );
                albumList.add(album);
            }

            // Notificar cambios en el adaptador y mostrar mensaje
            runOnUiThread(() -> {
                albumAdapter.notifyDataSetChanged();
                String mensaje = albumList.isEmpty() ? "No se encontraron álbumes" : "Álbumes cargados";
                Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show();
            });
        } catch (JSONException e) {
            e.printStackTrace();
            mostrarMensajeError("No tienes álbumes creados, crea uno.");
        }
    }

    private void mostrarMensajeError(String mensaje) {
        runOnUiThread(() -> Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show());
    }


    private int obtenerIdUsuario() {
        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);
        return sharedPreferences.getInt("idUsuario", -1);
    }

    private void guardarIdAlbum(int idAlbum) {
        SharedPreferences sharedPreferences = getSharedPreferences("MyAppPrefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putInt("idAlbum", idAlbum);
        editor.apply();
    }
}
