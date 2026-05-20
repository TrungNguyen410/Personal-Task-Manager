package com.example.personal_task_manager.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;

import com.example.personal_task_manager.R;
import com.example.personal_task_manager.database.DatabaseHelper;
import com.example.personal_task_manager.models.Task;

public class TaskDetailActivity extends AppCompatActivity {

    private TextView tvTitle, tvDesc, tvDueDate, tvPriority, tvCategory, tvNote, tvStatusBadge, tvCreatedAt, tvUpdatedAt;
    private Button btnMarkComplete, btnEdit, btnDelete;
    private ImageButton btnEditTop;
    private DatabaseHelper dbHelper;
    private int taskId;
    private Task task;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task_detail);

        dbHelper = new DatabaseHelper(this);
        taskId = getIntent().getIntExtra("TASK_ID", -1);

        initViews();
        loadTaskDetails();
        setupListeners();
    }

    private void initViews() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        tvTitle = findViewById(R.id.tvDetailTitle);
        tvDesc = findViewById(R.id.tvDetailDesc);
        tvDueDate = findViewById(R.id.tvDetailDueDate);
        tvPriority = findViewById(R.id.tvDetailPriority);
        tvCategory = findViewById(R.id.tvDetailCategory);
        tvNote = findViewById(R.id.tvDetailNote);
        tvStatusBadge = findViewById(R.id.tvDetailStatusBadge);
        tvCreatedAt = findViewById(R.id.tvCreatedAt);
        tvUpdatedAt = findViewById(R.id.tvUpdatedAt);

        btnMarkComplete = findViewById(R.id.btnMarkComplete);
        btnEdit = findViewById(R.id.btnEdit);
        btnEditTop = findViewById(R.id.btnEditTop);
        btnDelete = findViewById(R.id.btnDeleteDetail);
    }

    private void loadTaskDetails() {
        task = dbHelper.getTaskById(taskId);
        if (task != null) {
            tvTitle.setText(task.getTitle());
            tvDesc.setText(task.getDescription() != null && !task.getDescription().isEmpty() ? task.getDescription() : "Không có mô tả");
            tvDueDate.setText(task.getDueDate());
            tvPriority.setText(task.getPriority());
            tvCategory.setText(task.getCategory());
            tvNote.setText(task.getNote() != null && !task.getNote().isEmpty() ? task.getNote() : "Không có ghi chú");
            
            if (task.getStatus() == 1) {
                tvStatusBadge.setText("Đã hoàn thành");
                tvStatusBadge.setBackgroundColor(ContextCompat.getColor(this, R.color.secondary_container));
                tvStatusBadge.setTextColor(ContextCompat.getColor(this, R.color.on_secondary_container));
                btnMarkComplete.setVisibility(View.GONE);
            } else {
                tvStatusBadge.setText("Chưa hoàn thành");
                tvStatusBadge.setBackgroundColor(ContextCompat.getColor(this, R.color.surface_variant));
                tvStatusBadge.setTextColor(ContextCompat.getColor(this, R.color.on_surface_variant));
                btnMarkComplete.setVisibility(View.VISIBLE);
            }

            // Set badge colors
            updatePriorityBadge(tvPriority, task.getPriority());
            
            tvCreatedAt.setText("Tạo lúc: " + task.getCreatedAt());
            tvUpdatedAt.setText("Sửa lúc: " + task.getUpdatedAt());
        } else {
            Toast.makeText(this, "Không tìm thấy công việc", Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    private void updatePriorityBadge(TextView tv, String priority) {
        int bgColor, textColor;
        if ("Cao".equalsIgnoreCase(priority)) {
            bgColor = R.color.priority_high_bg;
            textColor = R.color.priority_high_text;
        } else if ("Trung bình".equalsIgnoreCase(priority)) {
            bgColor = R.color.priority_medium_bg;
            textColor = R.color.priority_medium_text;
        } else {
            bgColor = R.color.priority_low_bg;
            textColor = R.color.priority_low_text;
        }
        tv.setBackgroundColor(ContextCompat.getColor(this, bgColor));
        tv.setTextColor(ContextCompat.getColor(this, textColor));
    }

    private void setupListeners() {
        btnMarkComplete.setOnClickListener(v -> {
            dbHelper.markTaskCompleted(taskId, 1);
            loadTaskDetails();
            Toast.makeText(this, "Đã đánh dấu hoàn thành", Toast.LENGTH_SHORT).show();
        });

        View.OnClickListener editAction = v -> {
            Intent intent = new Intent(this, AddEditTaskActivity.class);
            intent.putExtra("TASK_ID", taskId);
            startActivity(intent);
        };
        btnEdit.setOnClickListener(editAction);
        btnEditTop.setOnClickListener(editAction);

        btnDelete.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Xóa công việc")
                    .setMessage("Bạn có chắc chắn muốn xóa công việc này?")
                    .setPositiveButton("Xóa", (dialog, which) -> {
                        dbHelper.deleteTask(taskId);
                        finish();
                        Toast.makeText(TaskDetailActivity.this, "Đã xóa công việc", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Hủy", null)
                    .show();
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTaskDetails();
    }
}
