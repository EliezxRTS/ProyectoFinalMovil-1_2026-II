package com.eliezxrts.appproyecto;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;

public class DetallePrimarcaActivity extends AppCompatActivity {

    ImageView imgPrimarca;

    TextView txtNombre;
    TextView txtPlaneta;
    TextView txtLegion;
    TextView txtDescripcion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_primarca);

        imgPrimarca = findViewById(R.id.imgPrimarca);

        txtNombre = findViewById(R.id.txtNombre);
        txtPlaneta = findViewById(R.id.txtPlaneta);
        txtLegion = findViewById(R.id.txtLegion);
        txtDescripcion = findViewById(R.id.txtDescripcion);

        String nombre = getIntent().getStringExtra("nombre");
        String planeta = getIntent().getStringExtra("planeta");
        String legion = getIntent().getStringExtra("legion");
        String descripcion = getIntent().getStringExtra("descripcion");
        String imagenUrl = getIntent().getStringExtra("imagen");
        int imagenLocal = getIntent().getIntExtra(
                "imagenLocal",
                -1);

        txtNombre.setText(nombre);
        txtPlaneta.setText("Planeta: " + planeta);
        txtLegion.setText("Legión: " + legion);
        txtDescripcion.setText(descripcion);

        //IF que valida cargar url o local
        if(imagenLocal != -1){
            imgPrimarca.setImageResource(imagenLocal);
        }else{
            Glide.with(this)
                    .load(imagenUrl)
                    .placeholder(R.drawable.pendiente)
                    .error(R.drawable.eliminar)
                    .into(imgPrimarca);
        }
    }
}