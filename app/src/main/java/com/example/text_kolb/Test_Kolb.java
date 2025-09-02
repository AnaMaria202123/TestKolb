package com.example.text_kolb;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class Test_Kolb extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.test_kolb);

        // Botón 1: abre ExperienciaConcreta
        Button btn = findViewById(R.id.btn1);
        btn.setOnClickListener(v ->
                startActivity(new Intent(Test_Kolb.this, ExperienciaConcreta.class))
        );

        // Botón 2: abre ObservacionReflexiva
        Button btn2 = findViewById(R.id.btn2);
        btn2.setOnClickListener(v ->
                startActivity(new Intent(Test_Kolb.this, ObservacionReflexiva.class))
        );
    }
}
