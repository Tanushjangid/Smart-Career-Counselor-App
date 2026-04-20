package com.example.smartcareercounsellor;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    LinearLayout btnAssessment, btnCareer, btnRoadmap, btnInsights;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnAssessment = findViewById(R.id.btnAssessment);
        btnCareer = findViewById(R.id.btnCareer);
        btnRoadmap = findViewById(R.id.btnRoadmap);
        btnInsights = findViewById(R.id.btnInsights);

        // Navigation
        btnAssessment.setOnClickListener(v ->
                startActivity(new Intent(this, SkillActivity.class)));

        btnCareer.setOnClickListener(v ->
                startActivity(new Intent(this, CareerActivity.class)));

        btnRoadmap.setOnClickListener(v ->
                startActivity(new Intent(this, RoadmapActivity.class)));

        btnInsights.setOnClickListener(v ->
                startActivity(new Intent(this, InsightsActivity.class)));
    }
}