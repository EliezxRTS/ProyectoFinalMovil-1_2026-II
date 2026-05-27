package com.eliezxrts.appproyecto;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import com.google.android.material.card.MaterialCardView;

public class MainActivity extends AppCompatActivity {

    MaterialCardView btnLeales;
    MaterialCardView btnTraidores;
    MaterialCardView btnPerdidos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnLeales = findViewById(R.id.btnLeales);
        btnTraidores = findViewById(R.id.btnTraidores);
        btnPerdidos = findViewById(R.id.btnPerdidos);

        // Fragment inicial
        reemplazarFragment(new LealesFragment());

        btnLeales.setOnClickListener(v -> {
            reemplazarFragment(new LealesFragment());
            //Mensaje de prueba
            //Toast.makeText(this, "LEALES", Toast.LENGTH_SHORT).show();
        });

        btnTraidores.setOnClickListener(v ->
                reemplazarFragment(new TraidoresFragment()));

        btnPerdidos.setOnClickListener(v ->
                reemplazarFragment(new PerdidosFragment()));
    }

    private void reemplazarFragment(Fragment fragment){
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();
    }
}