package com.example.miprimeraapp;

import android.os.Bundle;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // 1. Declaramos las variables globales
    private TextView txtContador;
    private Button btnIncrementar;
    private Button btnReiniciar;
    private int contador = 0; // Aquí guardamos el número

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 2. Conectamos nuestras variables de Java con los elementos del XML (Diseño)
        txtContador = findViewById(R.id.txtContador);
        btnIncrementar = findViewById(R.id.btnIncrementar);
        btnReiniciar = findViewById(R.id.btnReiniciar);

        // 3. Acción para el botón de Incrementar
        btnIncrementar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                contador++; // Suma 1 al número
                txtContador.setText(String.valueOf(contador)); // Muestra el nuevo número en pantalla
            }
        });

        // 4. Acción para el botón de Reiniciar
        btnReiniciar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                contador = 0; // Vuelve a cero
                txtContador.setText(String.valueOf(contador)); // Lo muestra en pantalla
            }
        });
    }
}