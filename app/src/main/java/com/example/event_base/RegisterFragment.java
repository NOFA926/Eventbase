
package com.example.event_base;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class RegisterFragment extends Fragment {

    private EditText etName, etEmail, etStudentId;
    private Spinner spinnerEvent;
    private Button btnSubmit;
    private TextView tvFormMessage;

    public RegisterFragment() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_register, container, false);

        etName = view.findViewById(R.id.etName);
        etEmail = view.findViewById(R.id.etEmail);
        etStudentId = view.findViewById(R.id.etStudentId);
        spinnerEvent = view.findViewById(R.id.spinnerEvent);
        btnSubmit = view.findViewById(R.id.btnSubmit);
        tvFormMessage = view.findViewById(R.id.tvFormMessage);

        btnSubmit.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String studentId = etStudentId.getText().toString().trim();

            if (name.isEmpty()) {
                etName.setError("Please enter your name");
                return;
            }

            if (email.isEmpty() || !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.setError("Enter a valid email address");
                return;
            }

            if (studentId.isEmpty()) {
                etStudentId.setError("Please enter your Student ID");
                return;
            }

            String event = spinnerEvent.getSelectedItem().toString();

            tvFormMessage.setText(
                    "Registration Successful!\n\n" +
                            "Name: " + name +
                            "\nEmail: " + email +
                            "\nStudent ID: " + studentId +
                            "\nEvent: " + event
            );
        });

        return view;
    }
}
