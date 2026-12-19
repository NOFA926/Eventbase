
package com.example.event_base;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class AddEventFragment extends Fragment {

    public AddEventFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_add_event, container, false);

        EditText title = view.findViewById(R.id.eventTitle);
        EditText description = view.findViewById(R.id.eventDescription);
        EditText date = view.findViewById(R.id.eventDate);
        EditText location = view.findViewById(R.id.eventLocation);

        Spinner category = view.findViewById(R.id.eventCategory);
        Button createButton = view.findViewById(R.id.createEventButton);

        String[] categories = {
                "Select Category",
                "Music",
                "Sports",
                "Technology",
                "Education",
                "Other"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_item,
                categories
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        category.setAdapter(adapter);

        createButton.setOnClickListener(v -> {

            String eventTitle = title.getText().toString().trim();
            String eventDescription = description.getText().toString().trim();
            String eventDate = date.getText().toString().trim();
            String eventLocation = location.getText().toString().trim();
            String eventCategory = category.getSelectedItem().toString();

            if (eventTitle.isEmpty()
                    || eventDescription.isEmpty()
                    || eventDate.isEmpty()
                    || eventLocation.isEmpty()
                    || eventCategory.equals("Select Category")) {

                Toast.makeText(
                        requireContext(),
                        "Please complete all fields",
                        Toast.LENGTH_SHORT
                ).show();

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

                JSONObject newEvent = new JSONObject();

                newEvent.put("title", eventTitle);
                newEvent.put("description", eventDescription);
                newEvent.put("date", eventDate);
                newEvent.put("location", eventLocation);
                newEvent.put("category", eventCategory);

                events.put(newEvent);

                preferences.edit()
                        .putString("events", events.toString())
                        .apply();

                Toast.makeText(
                        requireContext(),
                        "Event created and saved successfully!",
                        Toast.LENGTH_LONG
                ).show();

                BottomNavigationView bottomNavigation =
                        requireActivity().findViewById(R.id.bottom_navigation);

                if (bottomNavigation != null) {
                    bottomNavigation.setSelectedItemId(R.id.nav_events);
                } else {
                    requireActivity()
                            .getSupportFragmentManager()
                            .beginTransaction()
                            .replace(
                                    R.id.fragment_container,
                                    new EventsFragment()
                            )
                            .commit();
                }

            } catch (JSONException e) {

                Toast.makeText(
                        requireContext(),
                        "Could not save event. Please try again.",
                        Toast.LENGTH_LONG
                ).show();
            }
        });

        return view;
    }
}
