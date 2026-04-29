package com.example.memblu11;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class Database {
    private static final String TEST_CONNECTION_URL = "http://192.168.1.5/memblu/test.php"; // Cambia esta URL a la de tu script PHP

    public static boolean testConnection() {
        try {
            URL url = new URL(TEST_CONNECTION_URL);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String inputLine;
            StringBuilder response = new StringBuilder();
            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            // Verifica si la respuesta contiene "Conexión exitosa"
            return response.toString().contains("Conexión exitosa");
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
