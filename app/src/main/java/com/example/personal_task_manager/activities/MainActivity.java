package com.example.personal_task_manager.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.personal_task_manager.R;
import com.example.personal_task_manager.adapters.TaskAdapter;
import com.example.personal_task_manager.database.DatabaseHelper;
import com.example.personal_task_manager.models.Task;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements TaskAdapter.OnTaskClickListener {

    private DatabaseHelper dbHelper;
    private TaskAdapter adapter;
    private ArrayList<Task> taskList;
    private RecyclerView rvTasks;
    private TextView tvTotal, tvCompleted, tvPending;
    private EditText etSearch;
    private View chipAll, chipPending, chipCompleted, chipStudy;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);
        dbHelper.insertSampleTasksIfEmpty();

        initViews();
        setupRecyclerView();
        setupListeners();
        updateStatistics();
    }

    private void initViews() {
        rvTasks = findViewById(R.id.rvTasks);
        tvTotal = findViewById(R.id.tvTotalCount);
        tvCompleted = findViewById(R.id.tvCompletedCount);
        tvPending = findViewById(R.id.tvPendingCount);
        etSearch = findViewById(R.id.etSearch);
        chipAll = findViewById(R.id.chipAll);
        chipPending = findViewById(R.id.chipPending);
        chipCompleted = findViewById(R.id.chipCompleted);
        chipStudy = findViewById(R.id.chipStudy);
        
        chipAll.setSelected(true);
    }

    private void setupRecyclerView() {
        taskList = dbHelper.getAllTasks();
        adapter = new TaskAdapter(this, taskList, this);
        rvTasks.setLayoutManager(new LinearLayoutManager(this));
        rvTasks.setAdapter(adapter);
    }

    private void setupListeners() {
        findViewById(R.id.fabAddTask).setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddEditTaskActivity.class);
            startActivity(intent);
        });

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterTasks(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        chipAll.setOnClickListener(v -> {
            resetChips();
            chipAll.setSelected(true);
            loadTasks();
        });

        chipPending.setOnClickListener(v -> {
            resetChips();
            chipPending.setSelected(true);
            adapter.updateList(dbHelper.getTasksByStatus(0));
        });

        chipCompleted.setOnClickListener(v -> {
            resetChips();
            chipCompleted.setSelected(true);
            adapter.updateList(dbHelper.getTasksByStatus(1));
        });

        chipStudy.setOnClickListener(v -> {
            resetChips();
            chipStudy.setSelected(true);
            adapter.updateList(dbHelper.getTasksByCategory("Học tập"));
        });
    }

    private void resetChips() {
        chipAll.setSelected(false);
        chipPending.setSelected(false);
        chipCompleted.setSelected(false);
        chipStudy.setSelected(false);
    }

    private void filterTasks(String query) {
        if (query.isEmpty()) {
            loadTasks();
        } else {
            adapter.updateList(dbHelper.searchTasks(query));
        }
    }

    private void loadTasks() {
        taskList = dbHelper.getAllTasks();
        adapter.updateList(taskList);
        updateStatistics();
    }

    private void updateStatistics() {
        tvTotal.setText(String.valueOf(dbHelper.getTotalTaskCount()));
        tvCompleted.setText(String.valueOf(dbHelper.getCompletedTaskCount()));
        tvPending.setText(String.valueOf(dbHelper.getPendingTaskCount()));
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTasks();
        resetChips();
        chipAll.setSelected(true);
    }

    @Override
    public void onTaskClick(Task task) {
        Intent intent = new Intent(this, TaskDetailActivity.class);
        intent.putExtra("TASK_ID", task.getId());
        startActivity(intent);
    }

    @Override
    public void onStatusChange(Task task, boolean isCompleted) {
        dbHelper.markTaskCompleted(task.getId(), isCompleted ? 1 : 0);
        updateStatistics();
        // Refresh item to show strike-through
        int index = taskList.indexOf(task);
        if (index != -1) {
            taskList.get(index).setStatus(isCompleted ? 1 : 0);
            adapter.notifyItemChanged(index);
        }
    }

    @Override
    public void onDeleteClick(Task task) {
        new AlertDialog.Builder(this)
                .setTitle("Xóa công việc")
                .setMessage("Bạn có chắc chắn muốn xóa công việc này?")
                .setPositiveButton("Xóa", (dialog, which) -> {
                    dbHelper.deleteTask(task.getId());
                    loadTasks();
                    Toast.makeText(MainActivity.this, "Đã xóa công việc", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Hủy", null)
                .show();
    }
}
