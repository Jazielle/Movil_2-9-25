package com.example.ejemplo;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button btnIniciarDescargar;
    private Button btnSiguiente;
    private ProgressBar progressBarDescarga;
    private TextView tvEstadoDescarga;
    private Handler handler = new Handler(Looper.getMainLooper());
    private boolean estado = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnIniciarDescargar = findViewById(R.id.btnDescargar);
        btnSiguiente        = findViewById(R.id.btnSiguiente);
        progressBarDescarga = findViewById(R.id.progBarArchivo);
        tvEstadoDescarga    = findViewById(R.id.tvDescripcion);

        progressBarDescarga.setMax(100);
        progressBarDescarga.setProgress(0);
        btnSiguiente.setEnabled(false);
        btnSiguiente.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tvEstadoDescarga.setText("Continuando al siguiente paso...");
            }
        });

        btnIniciarDescargar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (estado) return;
                estado = true;

                progressBarDescarga.setProgress(0);
                tvEstadoDescarga.setText("Iniciando descarga...");
                btnIniciarDescargar.setEnabled(false);
                btnSiguiente.setEnabled(false);

                Thread thread = new Thread() {
                    @Override
                    public void run() {
                        try {
                            for (int i = 1; i <= 100; i++) {
                                Thread.sleep(100); // esperar
                                final int progreso = i;

                                handler.post(new Runnable() {
                                    @Override
                                    public void run() {
                                        progressBarDescarga.setProgress(progreso);
                                        tvEstadoDescarga.setText("Descargando... " + progreso + "%");
                                    }
                                });
                            }
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }

                        handler.post(new Runnable() {
                            @Override
                            public void run() {
                                estado = false;
                                btnIniciarDescargar.setEnabled(true);
                                btnSiguiente.setEnabled(true);
                                tvEstadoDescarga.setText("Descarga completada");
                            }
                        });
                    }
                };

                thread.start();
            }
        });
    }
}
