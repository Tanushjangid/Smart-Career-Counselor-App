package com.example.smartcareercounsellor;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class SkillActivity extends AppCompatActivity {

    SeekBar c, com, p, d, a, cr, l;
    TextView tvC, tvCom, tvP, tvD, tvA, tvCr, tvL;
    Button next;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_skill);

        // Link SeekBars
        c = findViewById(R.id.seekCoding);
        com = findViewById(R.id.seekCommunication);
        p = findViewById(R.id.seekProblem);
        d = findViewById(R.id.seekDesign);
        a = findViewById(R.id.seekAnalytical);
        cr = findViewById(R.id.seekCreativity);
        l = findViewById(R.id.seekLeadership);

        // Link TextViews (Numbers)
        tvC = findViewById(R.id.tvCodingValue);
        tvCom = findViewById(R.id.tvCommunicationValue);
        tvP = findViewById(R.id.tvProblemValue);
        tvD = findViewById(R.id.tvDesignValue);
        tvA = findViewById(R.id.tvAnalyticalValue);
        tvCr = findViewById(R.id.tvCreativityValue);
        tvL = findViewById(R.id.tvLeadershipValue);

        next = findViewById(R.id.btnNext);

        // Real-time updates set karna
        setupSeekBar(c, tvC);
        setupSeekBar(com, tvCom);
        setupSeekBar(p, tvP);
        setupSeekBar(d, tvD);
        setupSeekBar(a, tvA);
        setupSeekBar(cr, tvCr);
        setupSeekBar(l, tvL);

        next.setOnClickListener(v -> {
            // Get final values
            int coding = c.getProgress();
            int comm = com.getProgress();
            int problem = p.getProgress();
            int design = d.getProgress();
            int analytical = a.getProgress();
            int creativity = cr.getProgress();
            int leadership = l.getProgress();

            // Save assessment state
            SharedPreferences prefs = getSharedPreferences("app", MODE_PRIVATE);
            prefs.edit().putBoolean("assessmentDone", true).apply();

            // Pass data to CareerActivity
            Intent i = new Intent(SkillActivity.this, CareerActivity.class);
            i.putExtra("coding", coding);
            i.putExtra("communication", comm);
            i.putExtra("problem", problem);
            i.putExtra("design", design);
            i.putExtra("analytical", analytical);
            i.putExtra("creativity", creativity);
            i.putExtra("leadership", leadership);
            startActivity(i);
        });
    }

    // Common Method to handle Real-time updates
    private void setupSeekBar(SeekBar seekBar, TextView textView) {
        // Initial value set karein
        textView.setText(String.valueOf(seekBar.getProgress()));

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                // Real-time update yahan hota hai
                textView.setText(String.valueOf(progress));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }
}