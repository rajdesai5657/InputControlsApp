package com.example.inputcontrolsapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    ImageButton imageButton;
    CheckBox checkBox;
    RadioGroup radioGroup;
    ToggleButton toggleButton;
    Spinner spinner;

    String[] courses = {"Android", "Java", "Python", "C++"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imageButton = findViewById(R.id.imageButton);
        checkBox = findViewById(R.id.checkBox);
        radioGroup = findViewById(R.id.radioGroup);
        toggleButton = findViewById(R.id.toggleButton);
        spinner = findViewById(R.id.spinner);

        // Spinner Data
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                courses);

        spinner.setAdapter(adapter);

        // Image Button Click
        imageButton.setOnClickListener(v ->
                Toast.makeText(MainActivity.this,
                        "Image Button Clicked",
                        Toast.LENGTH_SHORT).show());

        // CheckBox
        checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked)
                Toast.makeText(this, "Checked", Toast.LENGTH_SHORT).show();
            else
                Toast.makeText(this, "Unchecked", Toast.LENGTH_SHORT).show();
        });

        // Toggle Button
        toggleButton.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked)
                Toast.makeText(this, "Toggle ON", Toast.LENGTH_SHORT).show();
            else
                Toast.makeText(this, "Toggle OFF", Toast.LENGTH_SHORT).show();
        });

        // Spinner Selection
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Toast.makeText(MainActivity.this,
                        "Selected: " + courses[position],
                        Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }
}