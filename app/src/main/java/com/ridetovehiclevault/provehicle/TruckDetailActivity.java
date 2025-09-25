package com.ridetovehiclevault.provehicle;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

public class TruckDetailActivity extends AppCompatActivity {

    private ImageView iconTruck;
    private TextView titleTruck;
    private Button btnShare;
    private Button btnCheckKnowledge;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_truck);

        setupActionBar();
        initViews();
        wireShare();
        wireKnowledgeCheck();
    }

    private void setupActionBar() {
        ActionBar ab = getSupportActionBar();
        if (ab != null) {
            ab.setTitle("Truck");
            ab.setDisplayHomeAsUpEnabled(true);
        }
    }

    private void initViews() {
        iconTruck = findViewById(R.id.iconTruck);
        titleTruck = findViewById(R.id.titleTruck);
        btnShare = findViewById(R.id.btnShareTruck);
        btnCheckKnowledge = findViewById(R.id.btnCheckKnowledge);
        titleTruck.setText("Learn About Trucks");
    }

    private void wireShare() {
        btnShare.setOnClickListener(v -> {
            String shareText = buildShareMessage();
            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_SUBJECT, "Learning About Trucks");
            send.putExtra(Intent.EXTRA_TEXT, shareText);
            startActivity(Intent.createChooser(send, "Share via"));
        });
    }

    private void wireKnowledgeCheck() {
        btnCheckKnowledge.setOnClickListener(v -> {
            Intent intent = new Intent(this, KnowledgeCheckActivity.class);
            intent.putExtra("topic", "truck");
            startActivity(intent);
        });
    }

    private String buildShareMessage() {
        return "I'm learning about Trucks:\n"
                + "• Types and uses of trucks\n"
                + "• Cargo safety tips\n"
                + "• Fun facts about trucks\n\n"
                + "Example Tip:\nAlways secure your cargo before driving!";
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}