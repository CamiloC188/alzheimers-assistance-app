package com.example.memblu11;

public class Foto {
    private String nombreFoto;
    private String rutaFoto;
    private int idAlbum;

    public Foto(String nombreFoto, String rutaFoto, int idAlbum) {
        this.nombreFoto = nombreFoto;
        this.rutaFoto = rutaFoto;
        this.idAlbum = idAlbum;
    }

    public String getNombreFoto() {
        return nombreFoto;
    }

    public String getRutaFoto() {
        return rutaFoto;
    }

    public int getIdAlbum() {
        return idAlbum;
    }
}

