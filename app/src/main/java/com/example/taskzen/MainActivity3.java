package com.example.taskzen;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity3 extends AppCompatActivity {
    EditText editText;
    Button button;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main3);

        editText = findViewById(R.id.editTextText);
        button = findViewById(R.id.button);
        button.setEnabled(false);

        // 🔹 SharedPreferences to save and retrieve user name
        SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        String savedName = prefs.getString("username", null);

        // 🔸 If user already entered name before, skip to MainActivity4 directly
        if (savedName != null && !savedName.isEmpty()) {
            Intent intent = new Intent(MainActivity3.this, MainActivity4.class);
            intent.putExtra("lavish", savedName);
            startActivity(intent);
            finish();
            return;
        }

        // 🔹 Enable button only when there is input (and <= 20 chars)
        editText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                button.setEnabled(s.length() > 0 && s.length() <= 20);

                if (s.length() > 20) {
                    Toast.makeText(MainActivity3.this, "Maximum 20 characters allowed", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // 🔸 Save name and move to next activity
        button.setOnClickListener(v -> {
            String userName = editText.getText().toString().trim();

            if (userName.isEmpty()) {
                Toast.makeText(MainActivity3.this, "Please enter your name", Toast.LENGTH_SHORT).show();
                return;
            }

            // Save the name for future launches
            prefs.edit().putString("username", userName).apply();

            // Move to next screen
            Intent intent = new Intent(getApplicationContext(), MainActivity4.class);
            intent.putExtra("lavish", userName);
            startActivity(intent);
            finish();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
