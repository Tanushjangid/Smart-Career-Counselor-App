package com.example.smartcareercounsellor;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class RoadmapActivity extends AppCompatActivity {

    TextView tvHeader, step1, step2, step3;
    Button btnInsights;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_roadmap);

        // 1. IDs Bind Karo
        tvHeader = findViewById(R.id.tvRoadmapHeader);
        step1 = findViewById(R.id.tvStep1);
        step2 = findViewById(R.id.tvStep2);
        step3 = findViewById(R.id.tvStep3);
        btnInsights = findViewById(R.id.btnExploreInsights);

        // 2. Data Receive Karo (Ye upar hona zaroori hai)
        String career = getIntent().getStringExtra("chosen_career");

        if (career != null) {
            tvHeader.setText(career + " Roadmap");

            // 3. Logic: Content Set Karo (Switch case)
            setRoadmapData(career);
        }

        // 4. Button Click Logic (Ab error nahi aayegi kyunki 'career' defined hai)
        btnInsights.setOnClickListener(v -> {
            Intent intent = new Intent(RoadmapActivity.this, InsightsActivity.class);
            intent.putExtra("chosen_career", career);
            startActivity(intent);
        });
    }

    private void setRoadmapData(String career) {
        switch (career) {
            case "Full Stack Developer":
                setData("HTML, CSS, JS, Node.js & React", "Meta Full Stack Professional Certificate", "Build an E-commerce site or Social Media App");
                break;
            case "Data Scientist":
                setData("Python, R, SQL, Statistics & ML", "IBM Data Science Professional Certificate", "House Price Prediction project");
                break;
            case "UI/UX Designer":
                setData("Figma, Adobe XD, User Research", "Google UX Design Professional Certificate", "Redesign a famous app portfolio");
                break;
            case "Cybersecurity Analyst":
                setData("Networking, Linux, Ethical Hacking", "CompTIA Security+ Certification", "Set up a secure Lab or Pen-test lab");
                break;
            case "Digital Marketer":
                setData("SEO, SEM, Content Strategy", "Google Digital Garage Certification", "Run a dummy ad campaign");
                break;
            case "Project Manager":
                setData("Agile, Scrum, Risk Management", "PMP or CAPM Certification", "Lead a small team project plan");
                break;
            case "Graphic Designer":
                setData("Photoshop, Illustrator, Branding", "Adobe Certified Professional (ACP)", "Create a Brand Identity Kit");
                break;
            case "AI/ML Engineer":
                setData("Deep Learning, Neural Networks", "DeepLearning.AI Specialization", "Build an Image Classifier");
                break;
            case "Public Relations":
                setData("Crisis Management, Media Relations", "Accredited in PR (APR)", "Draft a Press Release");
                break;
            case "Business Analyst":
                setData("Data Visualization, Tableau & Excel", "ECBA or CBAP Certification", "Prepare a Business Case Study");
                break;
            case "Game Developer":
                setData("Unity, C#, Unreal Engine", "Unity Certified Developer", "Create a 2D Platformer game");
                break;
            case "Product Architect":
                setData("System Design, Scalability", "AWS Certified Solutions Architect", "Design a Scalable System Diagram");
                break;
            case "Social Media Manager":
                setData("Trends, Video Editing & Analytics", "Meta Blueprint Certification", "Create a Viral Content Calendar");
                break;
            case "Software Tester":
                setData("Manual Testing, Selenium", "ISTQB Foundation Level", "Write an Automated Login Page test");
                break;
            case "Entrepreneur":
                setData("Business Planning, Pitching", "Stanford Entrepreneurship Course", "Launch a small Startup MVP");
                break;
            default:
                setData("Learn Core Fundamentals", "Industry Certifications", "Build Real-world Projects");
                break;
        }
    }

    private void setData(String s1, String s2, String s3) {
        step1.setText(s1);
        step2.setText(s2);
        step3.setText(s3);
    }
}