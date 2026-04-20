package com.example.smartcareercounsellor;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import android.content.Intent;
import android.view.View;
import android.widget.Button;

public class CareerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_career);

        // 1. Intent se Data Lena
        int c = getIntent().getIntExtra("coding", 0);
        int com = getIntent().getIntExtra("communication", 0);
        int p = getIntent().getIntExtra("problem", 0);
        int d = getIntent().getIntExtra("design", 0);
        int a = getIntent().getIntExtra("analytical", 0);
        int cr = getIntent().getIntExtra("creativity", 0);
        int l = getIntent().getIntExtra("leadership", 0);

        // 2. Careers ki List aur Smart Descriptions
        List<CareerScore> scores = new ArrayList<>();

        // Logic: (Primary Skill * 5) + (Secondary * 3) + (Others * 1)
        scores.add(new CareerScore("Full Stack Developer", (c * 5) + (p * 3) + (a * 2), "Great at building logic and applications."));
        scores.add(new CareerScore("Data Scientist", (a * 5) + (p * 3) + (c * 2), "Excellent at analytics and programming."));
        scores.add(new CareerScore("UI/UX Designer", (d * 5) + (cr * 3) + (a * 2), "Strong in creativity and user experience."));
        scores.add(new CareerScore("Cybersecurity Analyst", (p * 5) + (a * 3) + (c * 2), "Expert in problem-solving and security."));
        scores.add(new CareerScore("Digital Marketer", (cr * 5) + (com * 3) + (a * 2), "Creative strategist with strong communication."));
        scores.add(new CareerScore("Project Manager", (l * 5) + (com * 3) + (p * 2), "Natural leader with great management skills."));
        scores.add(new CareerScore("Graphic Designer", (d * 5) + (cr * 4), "Passionate about visual storytelling and art."));
        scores.add(new CareerScore("AI/ML Engineer", (c * 5) + (a * 4) + (p * 2), "High-level coder with analytical mindset."));
        scores.add(new CareerScore("Public Relations", (com * 5) + (l * 4), "Excellent communicator and people person."));
        scores.add(new CareerScore("Business Analyst", (a * 5) + (com * 3) + (l * 2), "Sharp mind for business growth and data."));
        scores.add(new CareerScore("Game Developer", (c * 5) + (cr * 3) + (d * 2), "Visionary coder for interactive experiences."));
        scores.add(new CareerScore("Product Architect", (p * 5) + (d * 3) + (l * 2), "Strategic thinker for product development."));
        scores.add(new CareerScore("Social Media Manager", (cr * 5) + (com * 3), "Expert at viral trends and digital presence."));
        scores.add(new CareerScore("Software Tester", (a * 5) + (p * 3) + (c * 2), "Sharp eye for detail and quality assurance."));
        scores.add(new CareerScore("Entrepreneur", (l * 5) + (cr * 3) + (p * 3), "Risk-taker with leadership and vision."));

        // 3. Sorting (High to Low)
        Collections.sort(scores, (o1, o2) -> Double.compare(o2.score, o1.score));

        // 4. TOP 2 Jobs Display
        CareerScore top1 = scores.get(0);
        CareerScore top2 = scores.get(1);

        Button btnRoadmap = findViewById(R.id.btnViewRoadmap);

        btnRoadmap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Hum top career ka naam Roadmap activity ko bhejenge
                Intent intent = new Intent(CareerActivity.this, RoadmapActivity.class);
                intent.putExtra("chosen_career", top1.name); // Top match bhej rahe hain
                startActivity(intent);
            }
        });

        // Match Percentage (Simple Calculation)
        int match1 = Math.min(98, (int) (top1.score / 10));
        int match2 = Math.min(92, (int) (top2.score / 10));

        // UI Binding (Aapki Image ke IDs ke hisaab se)
        TextView tvName1 = findViewById(R.id.tvJobName1);
        TextView tvMatch1 = findViewById(R.id.tvMatch1);
        TextView tvDesc1 = findViewById(R.id.tvDesc1);

        TextView tvName2 = findViewById(R.id.tvJobName2);
        TextView tvMatch2 = findViewById(R.id.tvMatch2);
        TextView tvDesc2 = findViewById(R.id.tvDesc2);

        // Setting Data to UI
        tvName1.setText(top1.name);
        tvMatch1.setText(match1 + "% Match");
        tvDesc1.setText("\"" + top1.description + "\"");

        tvName2.setText(top2.name);
        tvMatch2.setText(match2 + "% Match");
        tvDesc2.setText("\"" + top2.description + "\"");
    }

    // First-Class Model Class
    class CareerScore {
        String name;
        double score;
        String description;

        CareerScore(String name, double score, String description) {
            this.name = name;
            this.score = score;
            this.description = description;
        }
    }
}