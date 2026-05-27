package com.eliezxrts.appproyecto;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;

import com.bumptech.glide.Glide;

public class PerdidosFragment extends Fragment {

    // Botones
    ImageButton btnPrimarca2;
    ImageButton btnPrimarca11;

    // URL Img Temp
    //String imagenURL = "https://artwork.40k.gallery/wp-content/uploads/2023/01/Emperor-of-Mankind-614x1024.jpg";

    public PerdidosFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View vista = inflater.inflate(R.layout.fragment_perdidos,
                container,
                false);

        // Llamadas a vista

        btnPrimarca2 = vista.findViewById(R.id.btnPrimarca2);
        btnPrimarca11 = vista.findViewById(R.id.btnPrimarca11);

        // Miniaturas

        cargarMiniatura(btnPrimarca2,
                R.drawable.bg_perdidos);

        cargarMiniatura(btnPrimarca11,
                R.drawable.bg_perdidos);

        // Eventos

        btnPrimarca2.setOnClickListener(v -> {
            abrirDetalle("Censurado",
                    "Desconocido",
                    "II",
                    "Primarca borrado de los archivos imperiales por razones desconocidas.",
                    R.drawable.bg_perdidos);
        });

        btnPrimarca11.setOnClickListener(v -> {
            abrirDetalle("Censurado",
                    "Desconocido",
                    "XI",
                    "Primarca borrado de los archivos imperiales por razones desconocidas.",
                    R.drawable.bg_perdidos);
        });

        return vista;
    }

    private void abrirDetalle(
            String nombre,
            String planeta,
            String legion,
            String descripcion,
            int imagenRes){

        Intent intent = new Intent(getActivity(),
                DetallePrimarcaActivity.class);

        intent.putExtra("nombre", nombre);
        intent.putExtra("planeta", planeta);
        intent.putExtra("legion", legion);
        intent.putExtra("descripcion", descripcion);
        intent.putExtra("imagenLocal", imagenRes);

        startActivity(intent);
    }

    private void cargarMiniatura(ImageButton boton, int recurso){

        Glide.with(requireContext())
                .load(recurso)
                .placeholder(R.drawable.pendiente)
                .error(R.drawable.eliminar)
                .centerCrop()
                .into(boton);
    }
}