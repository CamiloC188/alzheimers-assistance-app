package com.example.memblu11;

public class Album {
    private int idAlbum;
    private String nombreAlbum;
    private int idUsuario;
    private String portada;  // Nueva propiedad para la URL de la portada

    // Constructor
    public Album(int idAlbum, String nombreAlbum, int idUsuario, String portada) {
        this.idAlbum = idAlbum;
        this.nombreAlbum = nombreAlbum;
        this.idUsuario = idUsuario;
        this.portada = portada;
    }

    // Getters y Setters
    public int getIdAlbum() {
        return idAlbum;
    }

    public void setIdAlbum(int idAlbum) {
        this.idAlbum = idAlbum;
    }

    public String getNombreAlbum() {
        return nombreAlbum;
    }

    public void setNombreAlbum(String nombreAlbum) {
        this.nombreAlbum = nombreAlbum;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getPortadaUrl() {
        return portada;
    }

    public void setPortada(String portada) {
        this.portada = portada;
    }
}
