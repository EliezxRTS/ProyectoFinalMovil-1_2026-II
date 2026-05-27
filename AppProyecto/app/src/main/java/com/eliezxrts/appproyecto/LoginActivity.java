package com.eliezxrts.appproyecto;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

public class LoginActivity extends AppCompatActivity {

    private TextInputEditText etUsuario, etPassword;
    private Button btnIngresar, btnCreditos;

    private SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        // Llamadas a vista
        etUsuario = findViewById(R.id.etUsuario);
        etPassword = findViewById(R.id.etPassword);

        btnIngresar = findViewById(R.id.btnLogin);
        btnCreditos = findViewById(R.id.btnCreditos);

        // SharedPreferences
        preferences = getSharedPreferences("datos_login", MODE_PRIVATE);

        // Evento Login
        btnIngresar.setOnClickListener(v -> iniciarSesion());

        // Evento Créditos
        btnCreditos.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, CreditosActivity.class);
            startActivity(intent);
        });
    }

    private void iniciarSesion() {

        String usuario = etUsuario.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if(usuario.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        // Usuario guardado
        String usuarioGuardado = preferences.getString("usuario", "");
        String passwordGuardado = preferences.getString("password", "");

        // Registrar usuario nuevo -- Solo primera vez
        if(usuarioGuardado.isEmpty()) {

            SharedPreferences.Editor editor = preferences.edit();

            editor.putString("usuario", usuario);
            editor.putString("password", password);

            editor.apply();

            Toast.makeText(this, "Usuario registrado correctamente", Toast.LENGTH_LONG).show();

            abrirMenu();

        } else {

            // Validacion
            if(usuario.equals(usuarioGuardado) &&
                    password.equals(passwordGuardado)) {

                Toast.makeText(this, "Bienvenido", Toast.LENGTH_SHORT).show();

                abrirMenu();

            } else {

                Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show();

            }
        }
    }

    private void abrirMenu() {

        Intent intent = new Intent(LoginActivity.this, MainActivity.class);

        startActivity(intent);

        finish();
    }
}