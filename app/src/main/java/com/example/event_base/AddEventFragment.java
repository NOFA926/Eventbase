package com.example.event_base;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class AddEventFragment extends Fragment {

    public AddEventFragment() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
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
                categories);

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        category.setAdapter(adapter);

        createButton.setOnClickListener(v -> {

            String eventTitle = title.getText().toString().trim();
            String eventDescription = description.getText().toString().trim();
            String eventDate = date.getText().toString().trim();
            String eventLocation = location.getText().toString().trim();
            String eventCategory = category.getSelectedItem().toString();

            if (eventTitle.isEmpty() ||
                    eventDescription.isEmpty() ||
                    eventDate.isEmpty() ||
                    eventLocation.isEmpty() ||
                    eventCategory.equals("Select Category")) {

                Toast.makeText(getContext(),
                        "Please complete all fields",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Toast.makeText(getContext(),
                    "Event created successfully!",
                    Toast.LENGTH_LONG).show();

            title.setText("");
            description.setText("");
            date.setText("");
            location.setText("");
            category.setSelection(0);
        });

        return view;
    }
}
