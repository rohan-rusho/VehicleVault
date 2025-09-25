package com.ridetovehiclevault.provehicle;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

public class PlaneDetailActivity extends AppCompatActivity {

    private ImageView iconPlane;
    private TextView titlePlane;
    private Button btnShare;
    private Button btnCheckKnowledge;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_plane);

        setupActionBar();
        initViews();
        wireShare();
        wireKnowledgeCheck();
    }

    private void setupActionBar() {
        ActionBar ab = getSupportActionBar();
        if (ab != null) {
            ab.setTitle("Plane");
            ab.setDisplayHomeAsUpEnabled(true);
        }
    }

    private void initViews() {
        iconPlane = findViewById(R.id.iconPlane);
        titlePlane = findViewById(R.id.titlePlane);
        btnShare = findViewById(R.id.btnSharePlane);
        btnCheckKnowledge = findViewById(R.id.btnCheckKnowledge);
        titlePlane.setText("Learn About Planes");
    }

    private void wireShare() {
        btnShare.setOnClickListener(v -> {
            String shareText = buildShareMessage();
            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_SUBJECT, "Learning About Planes");
            send.putExtra(Intent.EXTRA_TEXT, shareText);
            startActivity(Intent.createChooser(send, "Share via"));
        });
    }

    private void wireKnowledgeCheck() {
        btnCheckKnowledge.setOnClickListener(v -> {
            Intent intent = new Intent(this, KnowledgeCheckActivity.class);
            intent.putExtra("topic", "plane");
            startActivity(intent);
        });
    }

    private String buildShareMessage() {
        return "I'm learning about Planes:\n"
                + "• How planes work\n"
                + "• Air travel tips\n"
                + "• Fun facts about flying\n\n"
                + "Example Tip:\nBring your ID and arrive early for your flight!";
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}