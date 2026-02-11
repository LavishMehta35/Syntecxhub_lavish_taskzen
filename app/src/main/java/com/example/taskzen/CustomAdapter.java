package com.example.taskzen;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

public class CustomAdapter extends ArrayAdapter<String> {

    private final Context context;
    public final ArrayList<String> tasks;

    public CustomAdapter(Context context, List<String> tasks) {
        super(context, R.layout.list, R.id.textView7, tasks);
        this.context = context;
        this.tasks = (ArrayList<String>) tasks;
    }

    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            LayoutInflater inflater = LayoutInflater.from(context);
            convertView = inflater.inflate(R.layout.list, parent, false);
        }

        TextView taskTextView = convertView.findViewById(R.id.textView7);
        ImageButton btnRemove = convertView.findViewById(R.id.button3);

        String task = tasks.get(position);

        // --- Detect priority ---
        boolean isHigh = task.contains("[High]");
        boolean isMedium = task.contains("[Medium]");
        boolean isLow = task.contains("[Low]");

        // --- Clean display text ---
        String displayTask = task.replace("[High]", "")
                .replace("[Medium]", "")
                .replace("[Low]", "")
                .trim()
                .replace(".", ". ");

        taskTextView.setText(displayTask);

        // --- Reset style (IMPORTANT for recycled views) ---
        taskTextView.setTextColor(Color.WHITE);
        taskTextView.setTypeface(Typeface.DEFAULT);
        taskTextView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);

        // --- Priority dot indicator ---

        // --- Remove button ---
        btnRemove.setOnClickListener(v -> {
            tasks.remove(position);
            notifyDataSetChanged();
            filehelper.Writedata(tasks, context);

            // 🔥 Sync UI state with MainActivity4
            if (context instanceof MainActivity4) {
                ((MainActivity4) context).updateUIState();
            }
        });

        return convertView;
    }
}
