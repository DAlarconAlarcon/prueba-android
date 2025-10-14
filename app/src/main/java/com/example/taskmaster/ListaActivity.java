package com.example.taskmaster;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

import com.example.taskmaster.Tarea;

public class ListaActivity extends AppCompatActivity {

    ListView lista;
    ArrayList<String> datos;
    ArrayAdapter<String> listaAdapter;
    int selectedPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        datos = new ArrayList<>();

        lista = findViewById(R.id.ListaTareas);
        listaAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, datos);
        lista.setAdapter(listaAdapter);

        lista.setOnItemClickListener((parent, view, position, id) -> {
            selectedPosition = position;
            String tareaActual = datos.get(position);
            Toast.makeText(ListaActivity.this, "com.example.taskmaster.Tarea seleccionada: " + tareaActual, Toast.LENGTH_SHORT).show();
        });

        Button addTask = findViewById(R.id.btnGuardar);
        addTask.setOnClickListener(v -> {
            EditText newTask = findViewById(R.id.editNombre);
            EditText newDesc = findViewById(R.id.editDescripcion);

            // Obtener texto de los EditText
            String task = newTask.getText().toString().trim();
            String desc = newDesc.getText().toString().trim();

            if (task.isEmpty()) {
                Toast.makeText(ListaActivity.this, "No puedes agregar una tarea vacia", Toast.LENGTH_LONG).show();
                return;
            }

            if (desc.isEmpty()) {
                Toast.makeText(ListaActivity.this, "No puedes agregar una descripcion vacia", Toast.LENGTH_LONG).show();
                return;
            }

            // Crear objeto Task
            Tarea nuevaTarea = new Tarea();
            nuevaTarea.setNombre(task);
            nuevaTarea.setDescripcion(task);

            // Agregar tarea a la lista
            listaAdapter.add(nuevaTarea.getNombre() + ": " + nuevaTarea.getDescripcion());

            // Limpiar campos de texto
            newTask.setText("");
            newDesc.setText("");
            Toast.makeText(ListaActivity.this, "com.example.taskmaster.Tarea agregada", Toast.LENGTH_SHORT).show();
        });
    }
}