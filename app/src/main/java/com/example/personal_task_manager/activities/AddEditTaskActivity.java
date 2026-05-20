package com.example.personal_task_manager.activities;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.personal_task_manager.R;
import com.example.personal_task_manager.database.DatabaseHelper;
import com.example.personal_task_manager.models.Task;

import java.util.Calendar;
import java.util.Locale;

public class AddEditTaskActivity extends AppCompatActivity {

    private EditText etTitle, etDescription, etDueDate, etNote;
    private Spinner spinnerPriority, spinnerCategory;
    private Button btnSave;
    private DatabaseHelper dbHelper;
    private int taskId = -1;
    private boolean isEditMode = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_task);

        dbHelper = new DatabaseHelper(this);

        initViews();
        setupSpinners();
        checkIntent();
        setupListeners();
    }

    private void initViews() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        etTitle = findViewById(R.id.etTitle);
        etDescription = findViewById(R.id.etDescription);
        etDueDate = findViewById(R.id.etDueDate);
        etNote = findViewById(R.id.etNote);
        spinnerPriority = findViewById(R.id.spinnerPriority);
        spinnerCategory = findViewById(R.id.spinnerCategory);
        btnSave = findViewById(R.id.btnSave);
    }

    private void setupSpinners() {
        String[] priorities = {"Thấp", "Trung bình", "Cao"};
        ArrayAdapter<String> priorityAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, priorities);
        priorityAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPriority.setAdapter(priorityAdapter);

        String[] categories = {"Công việc", "Học tập", "Cá nhân", "Khác"};
        ArrayAdapter<String> categoryAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, categories);
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(categoryAdapter);
    }

    private void checkIntent() {
        if (getIntent().hasExtra("TASK_ID")) {
            isEditMode = true;
            taskId = getIntent().getIntExtra("TASK_ID", -1);
            loadTaskData();
            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle("Chỉnh sửa công việc");
            }
        }
    }

    private void loadTaskData() {
        Task task = dbHelper.getTaskById(taskId);
        if (task != null) {
            etTitle.setText(task.getTitle());
            etDescription.setText(task.getDescription());
            etDueDate.setText(task.getDueDate());
            etNote.setText(task.getNote());

            // Set spinner selections
            setSpinnerSelection(spinnerPriority, task.getPriority());
            setSpinnerSelection(spinnerCategory, task.getCategory());
        }
    }

    private void setSpinnerSelection(Spinner spinner, String value) {
        for (int i = 0; i < spinner.getCount(); i++) {
            if (spinner.getItemAtPosition(i).toString().equalsIgnoreCase(value)) {
                spinner.setSelection(i);
                break;
            }
        }
    }

    private void setupListeners() {
        etDueDate.setOnClickListener(v -> showDatePicker());

        btnSave.setOnClickListener(v -> saveTask());
    }

    private void showDatePicker() {
        final Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, year1, monthOfYear, dayOfMonth) -> {
                    String date = String.format(Locale.getDefault(), "%02d/%02d/%d", dayOfMonth, (monthOfYear + 1), year1);
                    etDueDate.setText(date);
                }, year, month, day);
        datePickerDialog.show();
    }

    private void saveTask() {
        String title = etTitle.getText().toString().trim();
        String description = etDescription.getText().toString().trim();
        String dueDate = etDueDate.getText().toString().trim();
        String note = etNote.getText().toString().trim();
        String priority = spinnerPriority.getSelectedItem().toString();
        String category = spinnerCategory.getSelectedItem().toString();

        if (title.isEmpty()) {
            etTitle.setError("Tiêu đề không được để trống");
            return;
        }
        if (dueDate.isEmpty()) {
            etDueDate.setError("Vui lòng chọn hạn chót");
            return;
        }

        Task task = new Task();
        if (isEditMode) {
            task.setId(taskId);
            // We need to keep the status from the old task if editing
            Task oldTask = dbHelper.getTaskById(taskId);
            if (oldTask != null) task.setStatus(oldTask.getStatus());
        } else {
            task.setStatus(0);
        }

        task.setTitle(title);
        task.setDescription(description);
        task.setDueDate(dueDate);
        task.setPriority(priority);
        task.setCategory(category);
        task.setNote(note);

        long result;
        if (isEditMode) {
            result = dbHelper.updateTask(task);
        } else {
            result = dbHelper.insertTask(task);
        }

        if (result > 0) {
            Toast.makeText(this, "Đã lưu công việc", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Có lỗi xảy ra khi lưu", Toast.LENGTH_SHORT).show();
        }
    }
}
