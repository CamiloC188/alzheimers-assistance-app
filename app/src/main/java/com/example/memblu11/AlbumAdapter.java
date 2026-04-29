package com.example.memblu11;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class AlbumAdapter extends RecyclerView.Adapter<AlbumAdapter.AlbumViewHolder> {
    private List<Album> albumList;
    private Context context;
    private OnAlbumClickListener albumClickListener;
    private String baseUrl = "https://orangered-guanaco-980027.hostingersite.com/"; // Cambia por la dirección de tu servidor

    // Constructor que recibe la lista de álbumes y el listener
    public AlbumAdapter(List<Album> albumList, Context context, OnAlbumClickListener albumClickListener) {
        this.albumList = albumList;
        this.context = context;
        this.albumClickListener = albumClickListener;
    }

    @NonNull
    @Override
    public AlbumViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_album, parent, false);
        return new AlbumViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AlbumViewHolder holder, int position) {
        Album album = albumList.get(position);
        holder.textViewAlbumName.setText(album.getNombreAlbum());

        // Construir la URL completa de la portada
        String rutaRelativa = album.getPortadaUrl();
        String portadaUrl = baseUrl + rutaRelativa.replace("./", "");

        if (portadaUrl != null && !portadaUrl.isEmpty()) {
            Glide.with(context)
                    .load(portadaUrl)  // URL completa de la imagen de portada
                    .placeholder(R.drawable.placeholder_image)
                    .error(R.drawable.error_image)
                    .into(holder.imageViewAlbumCover);
        } else {
            holder.imageViewAlbumCover.setImageResource(R.drawable.default_cover_image);
        }

        // Configura el clic para abrir el álbum usando el listener
        holder.itemView.setOnClickListener(v -> albumClickListener.onAlbumClick(album));
    }

    @Override
    public int getItemCount() {
        return albumList.size();
    }

    public interface OnAlbumClickListener {
        void onAlbumClick(Album album);
    }

    static class AlbumViewHolder extends RecyclerView.ViewHolder {
        ImageView imageViewAlbumCover;
        TextView textViewAlbumName;

        public AlbumViewHolder(@NonNull View itemView) {
            super(itemView);
            imageViewAlbumCover = itemView.findViewById(R.id.imageViewAlbumCover);
            textViewAlbumName = itemView.findViewById(R.id.textViewAlbumName);
        }
    }
}
