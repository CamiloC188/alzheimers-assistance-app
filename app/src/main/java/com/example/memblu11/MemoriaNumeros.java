package com.example.memblu11;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MemoriaNumeros extends AppCompatActivity {

    TextView tv_level, tv_number;
    EditText et_number;
    Button b_confirm;
    int currentlevel = 1;
    String generatednumber;
    Random r;  // Declarar la variable aquí

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_memoria_numeros);

        tv_level = findViewById(R.id.tv_level);
        tv_number = findViewById(R.id.tv_number);
        et_number = findViewById(R.id.et_number);
        b_confirm = findViewById(R.id.b_confirm);

        r = new Random();  // Asegúrate de inicializar aquí

        initializeGame();

        ImageView imageViewBack = findViewById(R.id.imageView7);
        imageViewBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Termina la actividad actual y regresa a la anterior
            }
        });

        b_confirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (generatednumber.equals(et_number.getText().toString())) {
                    currentlevel++;
                    initializeGame();
                } else {
                    tv_level.setText("Has perdido. El número era: " + generatednumber);
                    b_confirm.setEnabled(false);
                }
            }
        });
    }

    private void initializeGame() {
        tv_level.setText("Nivel: " + currentlevel);
        generatednumber = generateNumber(currentlevel);
        tv_number.setText(generatednumber);

        et_number.setVisibility(View.GONE);
        b_confirm.setVisibility(View.GONE);
        tv_number.setVisibility(View.VISIBLE);

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                et_number.setVisibility(View.VISIBLE);
                b_confirm.setVisibility(View.VISIBLE);
                tv_number.setVisibility(View.GONE);
                et_number.requestFocus();
                et_number.setText("");
            }
        }, 2000);
    }

    private String generateNumber(int digits) {
        StringBuilder output = new StringBuilder();
        for (int i = 0; i < digits; i++) {
            output.append(r.nextInt(10));
        }
        return output.toString();
    }
}
