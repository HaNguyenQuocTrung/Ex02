package com.example.ex02;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private final int[] imageResources = new int[] {
            R.drawable.placeholder_image,
            R.drawable.image_two,
            R.drawable.image_three
    };

    private int currentIndex = 0;
    private ImageView imageView; // Declare ImageView here to make it accessible to methods

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Find the UI elements
        imageView = findViewById(R.id.mainImageView);
        Button nextButton = findViewById(R.id.nextImageButton);
        Button prevButton = findViewById(R.id.prevImageButton); // Find the new button

        // Set the initial image
        updateImage();

        // 2. Set listener for the Next button
        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Move forward, and loop back to 0 if we pass the end
                currentIndex = (currentIndex + 1) % imageResources.length;
                updateImage();
            }
        });

        // 3. Set listener for the Previous button
        prevButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Move backward.
                // The formula below correctly handles wrapping:
                // It ensures the result is always a positive index.
                currentIndex = (currentIndex - 1 + imageResources.length) % imageResources.length;
                updateImage();
            }
        });
    }

    /**
     * Helper method to update the ImageView and display a Toast message.
     */
    private void updateImage() {
        if (imageView != null) {
            imageView.setImageResource(imageResources[currentIndex]);
            Toast.makeText(
                    MainActivity.this,
                    "Displaying Image " + (currentIndex + 1) + " of " + imageResources.length,
                    Toast.LENGTH_SHORT
            ).show();
        }
    }
}