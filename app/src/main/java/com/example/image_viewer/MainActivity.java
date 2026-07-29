package com.example.image_viewer;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    // Gallery images, in display order.
    private final int[] images = {
            R.drawable.image_01,
            R.drawable.image_02,
            R.drawable.image_03,
            R.drawable.image_04,
            R.drawable.image_05
    };

    private int currentIndex = 0;

    private ImageView imageView;
    private TextView textCounter;
    private Button btnPrevious;
    private Button btnNext;
    private View[] dots;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imageView = findViewById(R.id.imageView);
        textCounter = findViewById(R.id.textCounter);
        btnPrevious = findViewById(R.id.btnPrevious);
        btnNext = findViewById(R.id.btnNext);

        dots = new View[]{
                findViewById(R.id.dot0),
                findViewById(R.id.dot1),
                findViewById(R.id.dot2),
                findViewById(R.id.dot3),
                findViewById(R.id.dot4)
        };

        btnPrevious.setOnClickListener(v -> previousImage());
        btnNext.setOnClickListener(v -> nextImage());

        showImage();
    }

    // Renders the current image and refreshes counter, dots and button state.
    private void showImage() {
        imageView.setImageResource(images[currentIndex]);
        updateIndicator();
        updateButtonState();
    }

    private void nextImage() {
        if (currentIndex < images.length - 1) {
            currentIndex++;
            showImage();
        }
    }

    private void previousImage() {
        if (currentIndex > 0) {
            currentIndex--;
            showImage();
        }
    }

    // Disables Previous on the first image and Next on the last one.
    private void updateButtonState() {
        boolean hasPrevious = currentIndex > 0;
        boolean hasNext = currentIndex < images.length - 1;

        btnPrevious.setEnabled(hasPrevious);
        btnNext.setEnabled(hasNext);

        btnPrevious.setBackgroundResource(hasPrevious ? R.drawable.bg_button_red : R.drawable.bg_button_disabled);
        btnNext.setBackgroundResource(hasNext ? R.drawable.bg_button_red : R.drawable.bg_button_disabled);

        btnPrevious.setTextColor(ContextCompat.getColor(this, hasPrevious ? R.color.white : R.color.grey_text));
        btnNext.setTextColor(ContextCompat.getColor(this, hasNext ? R.color.white : R.color.grey_text));
    }

    // Updates the "x / 5" counter and highlights the active dot.
    private void updateIndicator() {
        textCounter.setText(getString(R.string.image_counter_format, currentIndex + 1, images.length));

        for (int i = 0; i < dots.length; i++) {
            int color = (i == currentIndex) ? R.color.coral_red : R.color.dot_inactive;
            dots[i].setBackgroundTintList(ContextCompat.getColorStateList(this, color));
        }
    }
}
