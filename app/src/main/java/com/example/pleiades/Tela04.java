package com.example.pleiades;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class Tela04 extends AppCompatActivity {

    private TextView numeroTentativas;
    private TextView campoNome;
    private SharedPreferences shared;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tela04);

        numeroTentativas = findViewById(R.id.numeroTentativas);
        campoNome = findViewById(R.id.campoNome);

        shared = getSharedPreferences("contadorRestart", MODE_PRIVATE);
        int contador = shared.getInt("contadorRestart", 0);

        numeroTentativas.setText(String.valueOf(contador));
    }
}
