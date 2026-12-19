
package com.example.event_base;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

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

        displaySavedEvents(view);

        return view;
    }

    private void displaySavedEvents(View view) {

        LinearLayout eventContainer =
                view.findViewById(R.id.newEventsContainer);

        if (eventContainer == null) {
            return;
        }

        SharedPreferences preferences =
                requireContext().getSharedPreferences(
                        "EventBaseData",
                        Context.MODE_PRIVATE
                );

        String savedEvents = preferences.getString("events", "[]");

        try {

            JSONArray events = new JSONArray(savedEvents);

            if (events.length() == 0) {
                return;
            }

            TextView heading = new TextView(requireContext());
            heading.setText("Your Added Events");
            heading.setTextColor(Color.parseColor("#101A42"));
            heading.setTextSize(23);
            heading.setTypeface(null, android.graphics.Typeface.BOLD);

            LinearLayout.LayoutParams headingParams =
                    new LinearLayout.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT,
                            ViewGroup.LayoutParams.WRAP_CONTENT
                    );

            headingParams.setMargins(0, dp(12), 0, dp(12));
            eventContainer.addView(heading, headingParams);

            for (int i = 0; i < events.length(); i++) {

                JSONObject event = events.getJSONObject(i);

                createEventCard(
                        eventContainer,
                        event.optString("title"),
                        event.optString("description"),
                        event.optString("date"),
                        event.optString("location"),
                        event.optString("category")
                );
            }

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void createEventCard(
            LinearLayout container,
            String title,
            String description,
            String date,
            String location,
            String category) {

        LinearLayout card = new LinearLayout(requireContext());
        card.setOrientation(LinearLayout.VERTICAL);
        card.setBackgroundColor(Color.WHITE);
        card.setPadding(dp(10), dp(10), dp(10), dp(10));
        card.setElevation(dp(4));

        LinearLayout.LayoutParams cardParams =
                new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                );

        cardParams.setMargins(0, 0, 0, dp(16));
        container.addView(card, cardParams);

        ImageView image = new ImageView(requireContext());

        image.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                dp(160)
        ));

        image.setScaleType(ImageView.ScaleType.CENTER_CROP);
        image.setContentDescription(category + " event image");

        Glide.with(this)
                .load(getCategoryImage(category))
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .error(android.R.drawable.ic_menu_report_image)
                .centerCrop()
                .into(image);

        card.addView(image);

        TextView categoryText = new TextView(requireContext());
        categoryText.setText(category.toUpperCase());
        categoryText.setTextColor(Color.parseColor("#2457E6"));
        categoryText.setTextSize(14);
        categoryText.setTypeface(null, android.graphics.Typeface.BOLD);

        LinearLayout.LayoutParams categoryParams =
                new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                );

        categoryParams.topMargin = dp(8);
        card.addView(categoryText, categoryParams);

        TextView titleText = new TextView(requireContext());
        titleText.setText(title);
        titleText.setTextColor(Color.parseColor("#101A42"));
        titleText.setTextSize(20);
        titleText.setTypeface(null, android.graphics.Typeface.BOLD);

        card.addView(titleText);

        TextView descriptionText = new TextView(requireContext());
        descriptionText.setText(description);
        descriptionText.setTextColor(Color.parseColor("#64708F"));
        descriptionText.setTextSize(14);

        LinearLayout.LayoutParams descriptionParams =
                new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                );

        descriptionParams.topMargin = dp(4);
        card.addView(descriptionText, descriptionParams);

        TextView dateText = new TextView(requireContext());
        dateText.setText(date + "  •  " + location);
        dateText.setTextColor(Color.parseColor("#2457E6"));
        dateText.setTextSize(15);

        LinearLayout.LayoutParams dateParams =
                new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                );

        dateParams.topMargin = dp(8);
        card.addView(dateText, dateParams);
    }

    private String getCategoryImage(String category) {

        switch (category.toLowerCase()) {

            case "music":
                return "https://images.unsplash.com/photo-1501386761578-eac5c94b800a?w=1000";

            case "sports":
                return "https://images.unsplash.com/photo-1461896836934-ffe607ba8211?w=1000";

            case "technology":
                return "https://images.unsplash.com/photo-1519389950473-47ba0277781c?w=1000";

            case "education":
                return "https://images.unsplash.com/photo-1523580494863-6f3031224c94?w=1000";

            default:
                return "https://images.unsplash.com/photo-1492684223066-81342ee5ff30?w=1000";
        }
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

    private int dp(int value) {
        return (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP,
                value,
                getResources().getDisplayMetrics()
        );
    }
}
