package com.example.taskmate;

import android.app.AlertDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerTasks;
    TextView btnAddTask;
    ImageButton btnDevInfo;
    TextView btnUserInfo;

    ArrayList<String> taskList;
    TaskAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerTasks = findViewById(R.id.recyclerTasks);
        btnAddTask = findViewById(R.id.btnAddTask);
        btnDevInfo = findViewById(R.id.btnDevInfo);
        btnUserInfo = findViewById(R.id.btnUserInfo);

        taskList = new ArrayList<>();
        loadTasks();

        adapter = new TaskAdapter(taskList, position -> {
            taskList.remove(position);
            adapter.notifyItemRemoved(position);
            saveTasks();
        });

        recyclerTasks.setLayoutManager(new LinearLayoutManager(this));
        recyclerTasks.setAdapter(adapter);

        btnAddTask.setOnClickListener(v -> showAddTaskDialog());

        btnDevInfo.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, DevInfoActivity.class))
        );

        btnUserInfo.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, UserInfoActivity.class))
        );
    }

    private void showAddTaskDialog() {
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_task, null);
        EditText etNewTask = view.findViewById(R.id.etNewTask);

        new AlertDialog.Builder(this)
                .setView(view)
                .setPositiveButton("OK", (dialog, which) -> {
                    String task = etNewTask.getText().toString().trim();
                    if (!task.isEmpty()) {
                        taskList.add(task);
                        adapter.notifyItemInserted(taskList.size() - 1);
                        saveTasks();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void saveTasks() {
        SharedPreferences sp = getSharedPreferences("TaskMatePrefs", MODE_PRIVATE);
        sp.edit().putString("tasks", TextUtils.join("||", taskList)).apply();
    }

    private void loadTasks() {
        SharedPreferences sp = getSharedPreferences("TaskMatePrefs", MODE_PRIVATE);
        String tasks = sp.getString("tasks", "");
        if (!tasks.isEmpty()) {
            taskList.addAll(Arrays.asList(tasks.split("\\|\\|")));
        }
    }
}