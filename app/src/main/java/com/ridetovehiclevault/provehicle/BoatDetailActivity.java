package com.ridetovehiclevault.provehicle;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

public class BoatDetailActivity extends AppCompatActivity {

    private ImageView iconBoat;
    private TextView titleBoat;
    private Button btnShare;
    private Button btnCheckKnowledge;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_boat);

        setupActionBar();
        initViews();
        wireShare();
        wireKnowledgeCheck();
    }

    private void setupActionBar() {
        ActionBar ab = getSupportActionBar();
        if (ab != null) {
            ab.setTitle("Boat");
            ab.setDisplayHomeAsUpEnabled(true);
        }
    }

    private void initViews() {
        iconBoat = findViewById(R.id.iconBoat);
        titleBoat = findViewById(R.id.titleBoat);
        btnShare = findViewById(R.id.btnShareBoat);
        btnCheckKnowledge = findViewById(R.id.btnCheckKnowledge);
        titleBoat.setText("Learn About Boats");
    }

    private void wireShare() {
        btnShare.setOnClickListener(v -> {
            String shareText = buildShareMessage();
            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_SUBJECT, "Learning About Boats");
            send.putExtra(Intent.EXTRA_TEXT, shareText);
            startActivity(Intent.createChooser(send, "Share via"));
        });
    }

    private void wireKnowledgeCheck() {
        btnCheckKnowledge.setOnClickListener(v -> {
            Intent intent = new Intent(this, KnowledgeCheckActivity.class);
            intent.putExtra("topic", "boat");
            startActivity(intent);
        });
    }

    private String buildShareMessage() {
        return "I'm learning about Boats:\n"
                + "• Types and uses of boats\n"
                + "• Water safety tips\n"
                + "• Fun facts about boats\n\n"
                + "Example Tip:\nAlways wear a life jacket while boating!";
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}