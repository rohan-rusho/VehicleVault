package com.ridetovehiclevault.provehicle;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

public class BikeDetailActivity extends AppCompatActivity {

    private ImageView iconBike;
    private TextView titleBike;
    private Button btnShare;
    private Button btnCheckKnowledge;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bike);

        setupActionBar();
        initViews();
        wireShare();
        wireKnowledgeCheck();
    }

    private void setupActionBar() {
        ActionBar ab = getSupportActionBar();
        if (ab != null) {
            ab.setTitle("Bike");
            ab.setDisplayHomeAsUpEnabled(true);
        }
    }

    private void initViews() {
        iconBike = findViewById(R.id.iconBike);
        titleBike = findViewById(R.id.titleBike);
        btnShare = findViewById(R.id.btnShareBike);
        btnCheckKnowledge = findViewById(R.id.btnCheckKnowledge);
        titleBike.setText("Learn About Bikes");
    }

    private void wireShare() {
        btnShare.setOnClickListener(v -> {
            String shareText = buildShareMessage();
            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_SUBJECT, "Learning About Bikes");
            send.putExtra(Intent.EXTRA_TEXT, shareText);
            startActivity(Intent.createChooser(send, "Share via"));
        });
    }

    private void wireKnowledgeCheck() {
        btnCheckKnowledge.setOnClickListener(v -> {
            Intent intent = new Intent(this, KnowledgeCheckActivity.class);
            intent.putExtra("topic", "bike");
            startActivity(intent);
        });
    }

    private String buildShareMessage() {
        return "I'm learning about Bikes:\n"
                + "• Benefits of cycling\n"
                + "• Safety tips\n"
                + "• Fun facts about bikes\n\n"
                + "Example Tip:\nAlways wear a helmet for safety!";
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}