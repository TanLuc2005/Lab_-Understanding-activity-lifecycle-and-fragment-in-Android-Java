package com.example.lifecycle;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

public class MainActivity extends AppCompatActivity implements InputFragment.OnInputListener {

    DisplayFragment displayFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Load InputFragment by default
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragmentContainer, new InputFragment())
                .commit();
    }

    @Override
    public void sendInput(String input) {
        // When receiving data from InputFragment → replace with DisplayFragment
        displayFragment = new DisplayFragment();
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragmentContainer, displayFragment)
                .addToBackStack(null)
                .commit();

        // Use correct Handler for UI updates
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            displayFragment.updateText("Data from Fragment: " + input);
        }, 100);
    }
}