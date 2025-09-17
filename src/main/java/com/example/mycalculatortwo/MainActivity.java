package com.example.mycalculatortwo;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.slider.RangeSlider;

public class MainActivity extends AppCompatActivity {

    private ImageButton heart_bt;
    RangeSlider slider;
    RangeSlider sliderTwo;
    Drawable thumb;
    Drawable thumbTwo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        heart_bt = findViewById(R.id.heart_bt);
        heart_bt.setOnClickListener(v -> v.setSelected(!v.isSelected()));
        thumb = AppCompatResources.getDrawable(this, R.drawable.custom_thumb);
        slider = findViewById(R.id.sliderPrice);
        slider.setCustomThumbDrawable(thumb);


        thumbTwo = AppCompatResources.getDrawable(this, R.drawable.custom_thumb);
        sliderTwo = findViewById(R.id.sliderPrice_two);
        sliderTwo.setCustomThumbDrawable(thumbTwo);

    }


}
