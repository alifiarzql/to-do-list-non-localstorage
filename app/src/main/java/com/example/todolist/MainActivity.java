package com.example.todolist;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.ImageButton;
import android.content.Intent;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ListView listView;
    private ImageButton btnAdd;
    private DatabaseHelper db;
    private TaskAdapter adapter;
    private ArrayList<String> taskList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // pastikan layout yang digunakan benar
        setContentView(R.layout.activity_main);

        // inisialisasi komponen
        db = new DatabaseHelper(this);
        listView = findViewById(R.id.listView);
        btnAdd = findViewById(R.id.btnAdd);

        // muat data dari database
        loadData();

        // tombol tambah tugas
        btnAdd.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddTaskActivity.class);
            startActivity(intent);
        });
    }

    private void loadData() {
        taskList = db.getAllTasks();
        adapter = new TaskAdapter(this, taskList, db);
        listView.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        // reload data setiap kali activity kembali aktif
        loadData();
    }
}
