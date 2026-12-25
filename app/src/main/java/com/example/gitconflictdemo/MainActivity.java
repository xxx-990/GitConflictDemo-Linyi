package com.example.gitconflictdemo;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Screen with two buttons, used to demonstrate a Git merge conflict when two
 * branches change the same colour attribute in different ways.
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button first = findViewById(R.id.btn_first);
        Button second = findViewById(R.id.btn_second);

        first.setOnClickListener(v ->
                Toast.makeText(this, "First button clicked", Toast.LENGTH_SHORT).show());
        second.setOnClickListener(v ->
                Toast.makeText(this, "Second button clicked", Toast.LENGTH_SHORT).show());
    }
}
