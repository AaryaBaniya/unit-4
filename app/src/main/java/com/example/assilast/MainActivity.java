package com.example.assilast;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    EditText etTitle, etBody, etUserId;
    TextView tvResponse;
    View responseCard;
    Button btnSubmit, btnViewAll;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize UI elements
        etTitle = findViewById(R.id.etTitle);
        etBody = findViewById(R.id.etBody);
        etUserId = findViewById(R.id.etUserId);
        tvResponse = findViewById(R.id.tvResponse);
        responseCard = findViewById(R.id.responseCard);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnViewAll = findViewById(R.id.btnViewAll);

        btnSubmit.setOnClickListener(v -> {
            // Check if fields are empty before submitting
            if(etTitle.getText().toString().isEmpty() || etUserId.getText().toString().isEmpty()) {
                Toast.makeText(this, "Please fill Title and User ID", Toast.LENGTH_SHORT).show();
            } else {
                submitPost();
            }
        });

        btnViewAll.setOnClickListener(v -> {
            // Intent to open the next screen
            Intent intent = new Intent(MainActivity.this, ViewPostsActivity.class);
            startActivity(intent);
        });
    }

    private void submitPost() {
        String title = etTitle.getText().toString();
        String body = etBody.getText().toString();
        int userId = Integer.parseInt(etUserId.getText().toString());

        Post newPost = new Post(userId, title, body);

        // API Call using Retrofit
        RetrofitClient.getInterface().createPost(newPost).enqueue(new Callback<Post>() {
            @Override
            public void onResponse(Call<Post> call, Response<Post> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Post p = response.body();
                    String result = "SUCCESS!\nID: " + p.getId() +
                            "\nTitle: " + p.getTitle() +
                            "\nBody: " + p.getBody() +
                            "\nUserID: " + p.getUserId();

                    tvResponse.setText(result);
                    responseCard.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onFailure(Call<Post> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}