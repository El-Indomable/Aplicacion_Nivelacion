package com.example.bundle;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView mensaje;
    EditText name;
    EditText contra;
    Button boton;
    Button bundle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

    mensaje =findViewById(R.id.comentario);

    boton = findViewById(R.id.btnIntent);
    boton.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {

            String mensajeUsuario ="intent para ir de una actividad a otra ";

            Intent EnvioMensaje = new Intent(MainActivity.this,SegundoActivity.class);
            EnvioMensaje.putExtra("mensajeUsuario", mensajeUsuario);
            startActivity(EnvioMensaje);

        }
    });

        name = findViewById(R.id.edtNombre);
        contra = findViewById(R.id.edtContrasena);

    bundle = findViewById(R.id.btnSiguiente);
    bundle.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {

            String nombre = name.getText().toString();
            String password = contra.getText().toString();

            Bundle Enviobundle = new Bundle();

            Enviobundle.putString("name", nombre);
            Enviobundle.putString("contra", password);

            Intent Enviadobundle = new Intent(MainActivity.this, SegundoActivity.class);
            Enviadobundle.putExtras(Enviobundle);
            startActivity(Enviadobundle);

        }
    });

    }
}