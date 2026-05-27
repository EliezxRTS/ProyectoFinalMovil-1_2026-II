package com.eliezxrts.appproyecto;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;

import com.bumptech.glide.Glide;

public class TraidoresFragment extends Fragment {

    // Botones
    ImageButton btnFulgrim;
    ImageButton btnPerturabo;
    ImageButton btnCurze;
    ImageButton btnAngron;
    ImageButton btnMortarion;
    ImageButton btnMagnus;
    ImageButton btnHorus;
    ImageButton btnLorgar;
    ImageButton btnAlpha;

    // URL Img Temp
    //String imagenURL = "https://artwork.40k.gallery/wp-content/uploads/2023/01/Emperor-of-Mankind-614x1024.jpg";

    public TraidoresFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View vista = inflater.inflate(R.layout.fragment_traidores,
                container,
                false);

        // Llamadas a vista

        btnFulgrim = vista.findViewById(R.id.btnFulgrim);
        btnPerturabo = vista.findViewById(R.id.btnPerturabo);
        btnCurze = vista.findViewById(R.id.btnCurze);
        btnAngron = vista.findViewById(R.id.btnAngron);
        btnMortarion = vista.findViewById(R.id.btnMortarion);
        btnMagnus = vista.findViewById(R.id.btnMagnus);
        btnHorus = vista.findViewById(R.id.btnHorus);
        btnLorgar = vista.findViewById(R.id.btnLorgar);
        btnAlpha = vista.findViewById(R.id.btnAlpha);

        // Miniaturas
        cargarMiniatura(btnFulgrim,
                "https://cdnb.artstation.com/p/assets/images/images/035/506/807/small/johannes-helgeson-fulgrimfinal.jpg");
        cargarMiniatura(btnPerturabo,
                "https://cdna.artstation.com/p/assets/images/images/050/759/770/small/johannes-helgeson-perturabofinal.jpg");
        cargarMiniatura(btnCurze,
                "https://cdna.artstation.com/p/assets/images/images/035/256/448/small/johannes-helgeson-kurze05-blackeyes.jpg");
        cargarMiniatura(btnAngron,
                "https://cdnb.artstation.com/p/assets/images/images/044/871/905/small/johannes-helgeson-fiqy4raxeaimdfy.jpg");
        cargarMiniatura(btnMortarion,
                "https://cdna.artstation.com/p/assets/images/images/051/569/748/small/johannes-helgeson-mortarionfinal.jpg");
        cargarMiniatura(btnMagnus,
                "https://cdna.artstation.com/p/assets/images/images/036/169/076/small/johannes-helgeson-magnusthered.jpg");
        cargarMiniatura(btnHorus,
                "https://cdnb.artstation.com/p/assets/images/images/025/662/505/small/johannes-helgeson-horusver02-06.jpg");
        cargarMiniatura(btnLorgar,
                "https://cdna.artstation.com/p/assets/images/images/045/336/294/small/johannes-helgeson-fjpzu-qx0amzdqv.jpg");
        cargarMiniatura(btnAlpha,
                "https://cdna.artstation.com/p/assets/images/images/047/046/378/small/johannes-helgeson-fnfhlfcxeamy8ei.jpg");

        // Eventos

        btnFulgrim.setOnClickListener(v -> {
            abrirDetalle("Fulgrim",
                    "Chemos",
                    "III - Emperor's Children",
                    "Primarca de los Emperor's Children y maestro absoluto de la perfección marcial.",
                    "https://cdnb.artstation.com/p/assets/images/images/035/506/807/small/johannes-helgeson-fulgrimfinal.jpg");
        });

        btnPerturabo.setOnClickListener(v -> {
            abrirDetalle("Perturabo",
                    "Olympia",
                    "IV - Iron Warriors",
                    "Primarca de los Iron Warriors y genio implacable de los asedios imperiales.",
                    "https://cdna.artstation.com/p/assets/images/images/050/759/770/small/johannes-helgeson-perturabofinal.jpg");
        });

        btnCurze.setOnClickListener(v -> {
            abrirDetalle("Konrad Curze",
                    "Nostramo",
                    "VIII - Night Lords",
                    "Primarca de los Night Lords y señor del terror y la justicia brutal.",
                    "https://cdna.artstation.com/p/assets/images/images/035/256/448/small/johannes-helgeson-kurze05-blackeyes.jpg");
        });

        btnAngron.setOnClickListener(v -> {
            abrirDetalle("Angron",
                    "Nuceria",
                    "XII - World Eaters",
                    "Primarca de los World Eaters y encarnación absoluta de la furia y la guerra.",
                    "https://cdnb.artstation.com/p/assets/images/images/044/871/905/small/johannes-helgeson-fiqy4raxeaimdfy.jpg");
        });

        btnMortarion.setOnClickListener(v -> {
            abrirDetalle("Mortarion",
                    "Barbarus",
                    "XIV - Death Guard",
                    "Primarca de la Death Guard y señor de la resistencia y la guerra química.",
                    "https://cdna.artstation.com/p/assets/images/images/051/569/748/small/johannes-helgeson-mortarionfinal.jpg");
        });

        btnMagnus.setOnClickListener(v -> {
            abrirDetalle("Magnus the Red",
                    "Prospero",
                    "XV - Thousand Sons",
                    "Primarca de los Thousand Sons y el psíquico más poderoso entre los primarcas.",
                    "https://cdna.artstation.com/p/assets/images/images/036/169/076/small/johannes-helgeson-magnusthered.jpg");
        });

        btnHorus.setOnClickListener(v -> {
            abrirDetalle("Horus Lupercal",
                    "Cthonia",
                    "XVI - Luna Wolves / Sons of Horus",
                    "Primarca de los Ultramarines y arquitecto del Imperio moderno.",
                    "https://cdnb.artstation.com/p/assets/images/images/025/662/505/small/johannes-helgeson-horusver02-06.jpg");
        });

        btnLorgar.setOnClickListener(v -> {
            abrirDetalle("Lorgar Aurelian",
                    "Colchis",
                    "XVII - Word Bearers",
                    "Primarca de los Word Bearers y profeta fanático de los poderes del Caos.",
                    "https://cdna.artstation.com/p/assets/images/images/045/336/294/small/johannes-helgeson-fjpzu-qx0amzdqv.jpg");
        });

        btnAlpha.setOnClickListener(v -> {
            abrirDetalle("Alpharius Omegon",
                    "Desconocido",
                    "XX - Alpha Legion",
                    "Primarcas de la Alpha Legion y señores del engaño, la infiltración y el secreto.",
                    "https://cdna.artstation.com/p/assets/images/images/047/046/378/small/johannes-helgeson-fnfhlfcxeamy8ei.jpg");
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