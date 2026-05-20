package com.example.personal_task_manager.adapters;

import android.content.Context;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.personal_task_manager.R;
import com.example.personal_task_manager.models.Task;

import java.util.ArrayList;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    private Context context;
    private ArrayList<Task> taskList;
    private OnTaskClickListener listener;

    public interface OnTaskClickListener {
        void onTaskClick(Task task);
        void onStatusChange(Task task, boolean isCompleted);
        void onDeleteClick(Task task);
    }

    public TaskAdapter(Context context, ArrayList<Task> taskList, OnTaskClickListener listener) {
        this.context = context;
        this.taskList = taskList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        Task task = taskList.get(position);
        holder.tvTitle.setText(task.getTitle());
        holder.tvDesc.setText(task.getDescription());
        holder.tvDueDate.setText(task.getDueDate());
        holder.tvCategory.setText(task.getCategory());
        holder.tvPriority.setText(task.getPriority());

        // Status Checkbox
        holder.checkboxStatus.setOnCheckedChangeListener(null);
        holder.checkboxStatus.setChecked(task.getStatus() == 1);

        if (task.getStatus() == 1) {
            holder.tvTitle.setPaintFlags(holder.tvTitle.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
            holder.tvTitle.setAlpha(0.6f);
            holder.viewIndicator.setBackgroundColor(ContextCompat.getColor(context, R.color.secondary));
        } else {
            holder.tvTitle.setPaintFlags(holder.tvTitle.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));
            holder.tvTitle.setAlpha(1.0f);
            
            // Priority Color Logic according to Stitch Design
            updatePriorityStyle(holder, task.getPriority());
        }

        holder.checkboxStatus.setOnCheckedChangeListener((buttonView, isChecked) -> {
            listener.onStatusChange(task, isChecked);
        });

        holder.itemView.setOnClickListener(v -> listener.onTaskClick(task));
        holder.btnDelete.setOnClickListener(v -> listener.onDeleteClick(task));
    }

    private void updatePriorityStyle(TaskViewHolder holder, String priority) {
        int bgColor, textColor;
        if ("Cao".equalsIgnoreCase(priority)) {
            bgColor = R.color.priority_high_bg;
            textColor = R.color.priority_high_text;
            holder.viewIndicator.setBackgroundColor(ContextCompat.getColor(context, R.color.error));
        } else if ("Trung bình".equalsIgnoreCase(priority)) {
            bgColor = R.color.priority_medium_bg;
            textColor = R.color.priority_medium_text;
            holder.viewIndicator.setBackgroundColor(ContextCompat.getColor(context, R.color.secondary));
        } else {
            bgColor = R.color.priority_low_bg;
            textColor = R.color.priority_low_text;
            holder.viewIndicator.setBackgroundColor(ContextCompat.getColor(context, R.color.outline));
        }
        
        holder.tvPriority.setBackgroundColor(ContextCompat.getColor(context, bgColor));
        holder.tvPriority.setTextColor(ContextCompat.getColor(context, textColor));
    }

    @Override
    public int getItemCount() {
        return taskList.size();
    }

    public void updateList(ArrayList<Task> newList) {
        this.taskList = newList;
        notifyDataSetChanged();
    }

    public static class TaskViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvDesc, tvDueDate, tvCategory, tvPriority;
        CheckBox checkboxStatus;
        View viewIndicator;
        ImageButton btnDelete;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTaskTitle);
            tvDesc = itemView.findViewById(R.id.tvTaskDesc);
            tvDueDate = itemView.findViewById(R.id.tvDueDate);
            tvCategory = itemView.findViewById(R.id.tvCategoryBadge);
            tvPriority = itemView.findViewById(R.id.tvPriorityBadge);
            checkboxStatus = itemView.findViewById(R.id.checkboxStatus);
            viewIndicator = itemView.findViewById(R.id.viewPriorityIndicator);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
