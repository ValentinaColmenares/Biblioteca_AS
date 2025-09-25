package com.evolution.bibliotecaapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import com.google.gson.Gson;
import okhttp3.OkHttpClient;
import okhttp3.Request;

public class MainActivity extends AppCompatActivity {

    private TextView txtResultado;
    private OkHttpClient client = new OkHttpClient();
    private Gson gson = new Gson();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtResultado = findViewById(R.id.txtResultado);
        Button btnCargar = findViewById(R.id.btnCargarLibros);

        btnCargar.setOnClickListener(v -> cargarLibros());
    }

    private void cargarLibros() {

        String url = "http://localhost:8080/api/libros";
        Request request = new Request.Builder()
                .url(url)
                .build();


    }
}
