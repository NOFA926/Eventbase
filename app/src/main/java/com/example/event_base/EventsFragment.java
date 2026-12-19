
package com.example.event_base;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;

public class EventsFragment extends Fragment {

    public EventsFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_events, container, false);

        loadImage(view, R.id.musicImage,
                "https://images.unsplash.com/photo-1501386761578-eac5c94b800a?w=1000");

        loadImage(view, R.id.technologyImage,
                "https://images.unsplash.com/photo-1519389950473-47ba0277781c?w=1000");

        loadImage(view, R.id.sportsImage,
                "https://images.unsplash.com/photo-1461896836934-ffe607ba8211?w=1000");

        return view;
    }

    private void loadImage(View view, int imageId, String imageUrl) {

        ImageView imageView = view.findViewById(imageId);

        if (imageView == null) {
            return;
        }

        Glide.with(this)
                .load(imageUrl)
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .error(android.R.drawable.ic_menu_report_image)
                .centerCrop()
                .into(imageView);
    }
}
