package com.example.lifecycle;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView; // Added import for TextView

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class DisplayFragment extends Fragment {

    // Keys for storing data in the arguments Bundle
    private static final String ARG_TEXT_DATA = "text_data";

    private String textData;
    private TextView textView;

    public DisplayFragment() {
        // Required empty public constructor
    }

    /**
     * A factory method to create a new instance of this fragment.
     * @param data The string data to be displayed.
     * @return A new instance of fragment DisplayFragment.
     */
    public static DisplayFragment newInstance(String data) {
        DisplayFragment fragment = new DisplayFragment();
        Bundle args = new Bundle();
        args.putString(ARG_TEXT_DATA, data);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Retrieve arguments passed to the fragment
        if (getArguments() != null) {
            textData = getArguments().getString(ARG_TEXT_DATA);
        }
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Inflate the XML layout file for this fragment
        View view = inflater.inflate(R.layout.fragment_display, container, false);

        // Find the TextView within the inflated view
        textView = view.findViewById(R.id.textView);

        // Set the initial text if it was passed during creation
        if (textData != null) {
            textView.setText(textData);
        }

        return view;
    }

    /**
     * A public method to allow other components (like an Activity)
     * to update the text in the TextView.
     * @param data The new text to display.
     */
    public void updateText(String data) {
        // Ensure the textView has been initialized before using it
        if (textView != null) {
            textView.setText(data);
        }
    }
}
