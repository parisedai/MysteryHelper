package com.example.mysteryhelper; // Use your actual package name

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mysteryhelper.databinding.ActivityMainBinding;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private String[] plotFragments;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Initialize View Binding
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Load the string array from strings.xml
        plotFragments = getResources().getStringArray(R.array.plot_fragments);

        // Button click listener
        binding.btnGetHelp.setOnClickListener(v -> {
            Random random = new Random();
            int index = random.nextInt(plotFragments.length);

            // This updates your empty tvOutput with a random story fragment
            binding.tvOutput.setText(plotFragments[index]);
        });
    }
}