package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button buttonone = findViewById(R.id.button);
        Button buttontwo = findViewById(R.id.button2);
        buttonone.setOnClickListener();
        @Override
        public void onCLick (View v){
            Toast.makeText(this, "", Toast.LENGTH_SHORT).show();
        }
    }};
        buttontwo.setOnClickListener(new View.OnClickListener);
    }
    @Override
public void onCLick(View v){
        Toast.makeText(, "", Toast.LENGTH_SHORT).show();
}