package com.example.bundle;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

public class SegundoActivity extends AppCompatActivity {

    TextView mensaje;
    TextView name;
    TextView password;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_segundo);

    mensaje = findViewById(R.id.tvmensajeRecibido);
    String Mensaje = getIntent().getStringExtra("mensajeUsuario");
    mensaje.setText(Mensaje);

    name = findViewById(R.id.tvNombreRecibido);
    password = findViewById(R.id.tvContrasenaRecibida);

        Bundle bunldeRecibido = getIntent().getExtras();
    if (bunldeRecibido != null){

        String Nombre = bunldeRecibido.getString("name");
        String Contra = bunldeRecibido.getString("contra");


        name.setText(Nombre);
        password.setText(Contra);
    }


    }
}