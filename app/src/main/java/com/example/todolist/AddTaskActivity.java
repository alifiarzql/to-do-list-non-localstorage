package com.example.todolist;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class AddTaskActivity extends AppCompatActivity {

    private EditText edtTask;
    private Button btnSave;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        // Inisialisasi komponen
        edtTask = findViewById(R.id.edtTask);
        btnSave = findViewById(R.id.btnSave);
        db = new DatabaseHelper(this);

        // Aksi tombol Simpan
        btnSave.setOnClickListener(v -> {
            String task = edtTask.getText().toString().trim();

            if (task.isEmpty()) {
                Toast.makeText(this, "Tugas tidak boleh kosong!", Toast.LENGTH_SHORT).show();
            } else {
                db.addTask(task);
                Toast.makeText(this, "Tugas berhasil disimpan", Toast.LENGTH_SHORT).show();
                edtTask.setText(""); // reset input
                finish(); // kembali ke MainActivity
            }
        });
    }
}
