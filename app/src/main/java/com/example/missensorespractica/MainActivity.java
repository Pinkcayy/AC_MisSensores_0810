package com.example.missensorespractica;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView ListaSensor;
    private Button button;
    private SensorManager gestorSensores;
    private SensorAdapter adapter;
    List<Sensor> lista = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListaSensor = findViewById(R.id.ListaSensor);
        button = findViewById(R.id.button);

        gestorSensores = (SensorManager) getSystemService(SENSOR_SERVICE);

        ListaSensor.setLayoutManager(new GridLayoutManager(this, 2));
        adapter = new SensorAdapter(lista);
        ListaSensor.setAdapter(adapter);

        cargarSensores();

        button.setOnClickListener(v -> {
            cargarSensores();
            Toast.makeText(this, "Sensores cargados", Toast.LENGTH_SHORT).show();
        });
    }

    void cargarSensores() {
        lista.clear();
        lista.addAll(gestorSensores.getSensorList(Sensor.TYPE_ALL));
        adapter.notifyDataSetChanged();
    }
}