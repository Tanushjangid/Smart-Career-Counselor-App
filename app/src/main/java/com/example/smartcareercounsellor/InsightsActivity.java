package com.example.smartcareercounsellor;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class InsightsActivity extends AppCompatActivity {

    TextView tvName, tvRole, tvSkills, tvCert, tvSalary, tvDemand, tvGrowth;
    Button btnEdit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_insights);

        // UI Binding
        tvName = findViewById(R.id.tvUserName);
        tvRole = findViewById(R.id.tvUserRole);
        tvSkills = findViewById(R.id.tvSkillsList);
        tvCert = findViewById(R.id.tvCertName);
        tvSalary = findViewById(R.id.tvSalaryValue); // XML mein ye IDs add karni hongi
        tvDemand = findViewById(R.id.tvDemandValue);
        tvGrowth = findViewById(R.id.tvGrowthValue);
        btnEdit = findViewById(R.id.btnEditProfile);

        tvName.setText("Tanush Jangid");
        String career = getIntent().getStringExtra("chosen_career");
        tvRole.setText(career);

        setInsightData(career);

        btnEdit.setOnClickListener(v -> {
            Intent i = new Intent(InsightsActivity.this, SkillActivity.class);
            i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(i);
        });
    }

    private void setInsightData(String career) {
        switch (career) {
            case "Full Stack Developer":
                setData("Java, React, Node.js, SQL, Git", "AWS Developer Associate", "₹6 - 18 LPA", "High", "25% Year/Year");
                break;
            case "Data Scientist":
                setData("Python, ML, Stats, SQL, Tableau", "IBM Data Science Prof.", "₹8 - 22 LPA", "Extreme", "35% Year/Year");
                break;
            case "UI/UX Designer":
                setData("Figma, Adobe XD, Research, JS", "Google UX Design Cert", "₹5 - 15 LPA", "Growing", "20% Year/Year");
                break;
            case "Cybersecurity Analyst":
                setData("Networking, Linux, Hacking, Kali", "CompTIA Security+", "₹7 - 20 LPA", "Very High", "30% Year/Year");
                break;
            case "Digital Marketer":
                setData("SEO, Ads, Content, Analytics", "HubSpot Marketing Cert", "₹4 - 12 LPA", "Stable", "15% Year/Year");
                break;
            case "AI/ML Engineer":
                setData("Deep Learning, PyTorch, Math", "DeepLearning.AI Cert", "₹10 - 30 LPA", "Extreme", "45% Year/Year");
                break;
            case "Game Developer":
                setData("Unity, C#, 3D Math, Blender", "Unity Certified Dev", "₹5 - 14 LPA", "Rising", "18% Year/Year");
                break;
            case "Project Manager":
                setData("Agile, Scrum, Jira, Leadership", "PMP Certification", "₹10 - 25 LPA", "Steady", "12% Year/Year");
                break;
            // Aap baaki 15 careers ka data bhi isi format mein add kar sakte ho
            default:
                setData("Core Industry Skills", "Professional Cert", "₹5 - 10 LPA", "Moderate", "10% Year/Year");
                break;
        }
    }

    private void setData(String skills, String cert, String salary, String demand, String growth) {
        tvSkills.setText(skills);
        tvCert.setText(cert);
        tvSalary.setText(salary);
        tvDemand.setText(demand);
        tvGrowth.setText(growth);
    }
}