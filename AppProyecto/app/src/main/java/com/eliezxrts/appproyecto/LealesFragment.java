package com.eliezxrts.appproyecto;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;

import com.bumptech.glide.Glide;

public class LealesFragment extends Fragment {

    // Botones
    ImageButton btnLion;
    ImageButton btnKhan;
    ImageButton btnRuss;
    ImageButton btnDorn;
    ImageButton btnSanguinius;
    ImageButton btnManus;
    ImageButton btnGuilliman;
    ImageButton btnVulkan;
    ImageButton btnCorax;

    // URL Img Temp Emperor of Mankind XD
    //String imagenURL = "https://artwork.40k.gallery/wp-content/uploads/2023/01/Emperor-of-Mankind-614x1024.jpg";

    public LealesFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View vista = inflater.inflate(R.layout.fragment_leales,
                container,
                false);

        // Llamadas a vista

        btnLion = vista.findViewById(R.id.btnLion);
        btnKhan = vista.findViewById(R.id.btnKhan);
        btnRuss = vista.findViewById(R.id.btnRuss);
        btnDorn = vista.findViewById(R.id.btnDorn);
        btnSanguinius = vista.findViewById(R.id.btnSanguinius);
        btnManus = vista.findViewById(R.id.btnManus);
        btnGuilliman = vista.findViewById(R.id.btnGuilliman);
        btnVulkan = vista.findViewById(R.id.btnVulkan);
        btnCorax = vista.findViewById(R.id.btnCorax);

        // Miniaturas
        cargarMiniatura(btnLion,
                "https://cdna.artstation.com/p/assets/images/images/051/248/340/medium/johannes-helgeson-lionfix.jpg");
        cargarMiniatura(btnKhan,
                "https://cdna.artstation.com/p/assets/images/images/046/298/610/small/johannes-helgeson-jaghataikhan06finaltouches.jpg");
        cargarMiniatura(btnRuss,
                "https://cdnb.artstation.com/p/assets/images/images/051/248/293/small/johannes-helgeson-russ07-fixes.jpg");
        cargarMiniatura(btnDorn,
                "https://cdnb.artstation.com/p/assets/images/images/026/212/189/small/johannes-helgeson-jhelgesonrogaldorn.jpg");
        cargarMiniatura(btnSanguinius,
                "https://cdnb.artstation.com/p/assets/images/images/024/622/933/small/johannes-helgeson-sanguinius03.jpg");
        cargarMiniatura(btnManus,
                "https://cdna.artstation.com/p/assets/images/images/051/764/466/small/johannes-helgeson-ferrusfinal.jpg");
        cargarMiniatura(btnGuilliman,
                "https://cdna.artstation.com/p/assets/images/images/051/011/422/small/johannes-helgeson-roboutefinal.jpg");
        cargarMiniatura(btnVulkan,
                "https://cdnb.artstation.com/p/assets/images/images/035/913/191/small/johannes-helgeson-vulkan.jpg");
        cargarMiniatura(btnCorax,
                "https://cdna.artstation.com/p/assets/images/images/051/449/990/small/johannes-helgeson-corax.jpg");

        // EVENTOS

        btnLion.setOnClickListener(v -> {
            abrirDetalle("Lion El'Jonson",
                    "Caliban",
                    "I - Dark Angels",
                    "Primarca de los Dark Angels y uno de los generales más letales del Imperio.",
                    "https://cdna.artstation.com/p/assets/images/images/051/248/340/medium/johannes-helgeson-lionfix.jpg");
        });

        btnKhan.setOnClickListener(v -> {
            abrirDetalle("Jaghatai Khan",
                    "Chogoris",
                    "V - White Scars",
                    "Primarca de los White Scars y uno de los generales más veloces del Imperio.",
                    "https://cdna.artstation.com/p/assets/images/images/046/298/610/small/johannes-helgeson-jaghataikhan06finaltouches.jpg");
        });

        btnRuss.setOnClickListener(v -> {
            abrirDetalle("Leman Russ",
                    "Fenris",
                    "VI - Space Wolves",
                    "Primarca de los Space Wolves y ejecutor salvaje de la voluntad del Emperador.",
                    "https://cdnb.artstation.com/p/assets/images/images/051/248/293/small/johannes-helgeson-russ07-fixes.jpg");
        });

        btnDorn.setOnClickListener(v -> {
            abrirDetalle("Rogal Dorn",
                    "Inwit",
                    "VII - Imperial Fists",
                    "Primarca de los Imperial Fists y defensor supremo de Terra.",
                    "https://cdnb.artstation.com/p/assets/images/images/026/212/189/small/johannes-helgeson-jhelgesonrogaldorn.jpg");
        });

        btnSanguinius.setOnClickListener(v -> {
            abrirDetalle("Sanguinius",
                    "Baal",
                    "IX - Blood Angels",
                    "Primarca de los Blood Angels y el más noble y amado de los hijos del Emperador.",
                    "https://cdnb.artstation.com/p/assets/images/images/024/622/933/small/johannes-helgeson-sanguinius03.jpg");
        });

        btnManus.setOnClickListener(v -> {
            abrirDetalle("Ferrus Manus",
                    "Medusa",
                    "X - Iron Hands",
                    "Primarca de los Iron Hands y guerrero incansable de voluntad inquebrantable.",
                    "https://cdna.artstation.com/p/assets/images/images/051/764/466/small/johannes-helgeson-ferrusfinal.jpg");
        });

        btnGuilliman.setOnClickListener(v -> {
            abrirDetalle("Roboute Guilliman",
                    "Macragge",
                    "XIII - Ultramarines",
                    "Primarca de los Ultramarines y arquitecto del Imperio moderno.",
                    "https://cdna.artstation.com/p/assets/images/images/051/011/422/small/johannes-helgeson-roboutefinal.jpg");
        });

        btnVulkan.setOnClickListener(v -> {
            abrirDetalle("Vulkan",
                    "Nocturne",
                    "XVIII - Salamanders",
                    "Primarca de los Salamanders y símbolo de humanidad y sacrificio.",
                    "https://cdnb.artstation.com/p/assets/images/images/035/913/191/small/johannes-helgeson-vulkan.jpg");
        });

        btnCorax.setOnClickListener(v -> {
            abrirDetalle("Corvus Corax",
                    "Deliverance",
                    "XIX - Raven Guard",
                    "Primarca de la Raven Guard y maestro absoluto del sigilo y la infiltración.",
                    "https://cdna.artstation.com/p/assets/images/images/051/449/990/small/johannes-helgeson-corax.jpg");
        });

        return vista;
    }

    private void abrirDetalle(
            String nombre,
            String planeta,
            String legion,
            String descripcion,
            String imagenUrl){

        Intent intent = new Intent(getActivity(),
                DetallePrimarcaActivity.class);

        intent.putExtra("nombre", nombre);
        intent.putExtra("planeta", planeta);
        intent.putExtra("legion", legion);
        intent.putExtra("descripcion", descripcion);
        intent.putExtra("imagen", imagenUrl);

        startActivity(intent);
    }

    private void cargarMiniatura(ImageButton boton, String url){

        Glide.with(requireContext())
                .load(url)
                .placeholder(R.drawable.pendiente)
                .error(R.drawable.eliminar)
                .centerCrop()
                .into(boton);
    }
}