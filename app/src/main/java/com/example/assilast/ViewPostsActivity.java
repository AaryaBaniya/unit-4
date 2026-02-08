package com.example.assilast;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ViewPostsActivity extends AppCompatActivity {

    ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_posts);

        listView = findViewById(R.id.listView);

        // API call to get all posts
        fetchPosts();

        // Requirement: On clicking a list item, show a Dialog with full details
        listView.setOnItemClickListener((parent, view, position, id) -> {
            Post p = (Post) parent.getItemAtPosition(position);

            new AlertDialog.Builder(this)
                    .setTitle("Post Details")
                    .setMessage("Title: " + p.getTitle() +
                            "\n\nBody: " + p.getBody() +
                            "\n\nID: " + p.getId() +
                            "\nUser ID: " + p.getUserId())
                    .setPositiveButton("Close", null)
                    .show();
        });
    }

    private void fetchPosts() {
        RetrofitClient.getInterface().getAllPosts().enqueue(new Callback<List<Post>>() {
            @Override
            public void onResponse(Call<List<Post>> call, Response<List<Post>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    // Use our custom PostAdapter to show the data in ListView
                    PostAdapter adapter = new PostAdapter(ViewPostsActivity.this, response.body());
                    listView.setAdapter(adapter);
                } else {
                    Toast.makeText(ViewPostsActivity.this, "Failed to load posts", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Post>> call, Throwable t) {
                Toast.makeText(ViewPostsActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}