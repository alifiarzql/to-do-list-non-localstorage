package com.example.todolist;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.LayoutInflater;
import android.widget.BaseAdapter;
import android.widget.TextView;
import android.widget.ImageButton;

import java.util.ArrayList;

public class TaskAdapter extends BaseAdapter {

    Context context;
    ArrayList<String> tasks;
    DatabaseHelper db;

    public TaskAdapter(Context context, ArrayList<String> tasks, DatabaseHelper db) {
        this.context = context;
        this.tasks = tasks;
        this.db = db;
    }

    @Override
    public int getCount() {
        return tasks.size();
    }

    @Override
    public Object getItem(int position) {
        return tasks.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_task, parent, false);

        TextView txtTask = view.findViewById(R.id.txtTask);
        ImageButton btnDelete = view.findViewById(R.id.btnDelete);

        String task = tasks.get(position);
        txtTask.setText(task);

        btnDelete.setOnClickListener(v -> {
            db.deleteTask(task);
            tasks.remove(position);
            notifyDataSetChanged();
        });

        return view;
    }
}
