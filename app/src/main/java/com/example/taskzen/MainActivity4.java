package com.example.taskzen;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.airbnb.lottie.LottieAnimationView;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity4 extends AppCompatActivity {

    // 🔹 Views
    private LottieAnimationView stateLottie; // ONE animation only
    private TextView textView;
    private EditText editText;
    private Button add;
    private ListView listView;

    // 🔹 Data
    private ArrayList<String> arrayList;
    private CustomAdapter customAdapter;

    private final ExecutorService executorService = Executors.newSingleThreadExecutor();
    private String selectedPriority = "Low"; // default priority

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main4);

        // 🔹 Views
        stateLottie = findViewById(R.id.lottieView);
        textView = findViewById(R.id.textView4);
        editText = findViewById(R.id.editTextText);
        add = findViewById(R.id.button2);
        listView = findViewById(R.id.tasks);

        stateLottie.setVisibility(View.GONE);

        // 🔹 Load saved tasks
        arrayList = filehelper.readData(getApplicationContext());


        customAdapter = new CustomAdapter(this, arrayList);
        listView.setAdapter(customAdapter);

        // 🔹 Initial UI state
        updateUIState();

        // 🔹 Add task
        add.setOnClickListener(v -> {
            String itemName = editText.getText().toString().trim();

            if (!itemName.isEmpty()) {
                String finalTask = itemName + " [" + selectedPriority + "]";
                arrayList.add(finalTask);
                editText.setText("");

                // mark that user has added tasks at least once
                SharedPreferences prefs = getSharedPreferences("TaskPrefs", MODE_PRIVATE);
                prefs.edit().putBoolean("hasAddedTask", true).apply();


                filehelper.Writedata(arrayList, getApplicationContext());
                customAdapter.notifyDataSetChanged();

                updateUIState();
            }
        });

        // 🔹 Greeting
        Intent intent = getIntent();
        String name = intent.getStringExtra("lavish");

        if (name == null || name.isEmpty()) {
            SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
            name = prefs.getString("username", "User");
        }

        int hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY);
        if (hour >= 5 && hour < 12)
            textView.setText("Good Morning, " + name + " !");
        else if (hour >= 12 && hour < 18)
            textView.setText("Good Afternoon, " + name + " !");
        else
            textView.setText("Good Evening, " + name + " !");

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    // 🔹 Sort tasks by priority


    // ⭐ SINGLE SOURCE OF TRUTH ⭐
  public void updateUIState() {
        if (arrayList.isEmpty()) {
            // 💤 No tasks OR all tasks completed
            listView.setVisibility(View.GONE);
            stateLottie.setVisibility(View.VISIBLE);
            stateLottie.playAnimation();
        } else {
            // 📋 Tasks exist
            stateLottie.cancelAnimation();
            stateLottie.setVisibility(View.GONE);
            listView.setVisibility(View.VISIBLE);
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executorService.shutdown();
    }
}
