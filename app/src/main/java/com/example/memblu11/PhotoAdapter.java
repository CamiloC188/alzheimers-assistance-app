package com.example.memblu11;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class PhotoAdapter extends RecyclerView.Adapter<PhotoAdapter.PhotoViewHolder> {
    private Context context;
    private List<Foto> photoPaths; // Lista de objetos Foto
    private String baseUrl = "https://orangered-guanaco-980027.hostingersite.com/"; // Cambia <IP_DEL_SERVIDOR> por tu dirección local o del servidor



    public PhotoAdapter(Context context, List<Foto> photoPaths) {
        this.context = context;
        this.photoPaths = photoPaths;
    }


    @NonNull
    @Override
    public PhotoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.photo_item, parent, false);
        return new PhotoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PhotoViewHolder holder, int position) {
        Foto photo = photoPaths.get(position);

        // Construimos la URL completa de la foto
        String rutaRelativa = photo.getRutaFoto(); // Ruta que viene del JSON, ej. "./uploads/1825630818"
        String urlCompleta = baseUrl + rutaRelativa.replace("./", "");

        // Usar Glide para cargar la imagen con la URL completa
        Glide.with(context)
                .load(urlCompleta)
                .into(holder.imageViewPhoto);

        // Agregar interacción al hacer clic en la imagen
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, VerFoto.class);
            intent.putExtra("rutaFoto", urlCompleta); // Pasar la URL completa a la nueva actividad
            context.startActivity(intent); // Iniciar VerFotoActivity
        });
    }

    @Override
    public int getItemCount() {
        return photoPaths.size();
    }

    static class PhotoViewHolder extends RecyclerView.ViewHolder {
        ImageView imageViewPhoto;

        public PhotoViewHolder(@NonNull View itemView) {
            super(itemView);
            imageViewPhoto = itemView.findViewById(R.id.imageViewFoto); // Asegúrate de que el ID sea correcto
        }
    }
}
