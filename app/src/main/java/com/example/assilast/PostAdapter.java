package com.example.assilast;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.List;

public class PostAdapter extends ArrayAdapter<Post> {

    public PostAdapter(Context context, List<Post> posts) {
        super(context, 0, posts);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        Post post = getItem(position);


        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_post, parent, false);
        }

        // Lookup view for data population
        TextView tvTitle = convertView.findViewById(R.id.rowTitle);
        TextView tvBody = convertView.findViewById(R.id.rowBody);
        TextView tvMeta = convertView.findViewById(R.id.rowMeta);


        if (post != null) {
            tvTitle.setText(post.getTitle());
            tvBody.setText(post.getBody());


            String metaText = "#" + post.getId() + " • User " + post.getUserId();
            tvMeta.setText(metaText);
        }


        return convertView;
    }
}