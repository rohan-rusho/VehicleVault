package com.ridetovehiclevault.provehicle;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

public class VanDetailActivity extends AppCompatActivity {

    private ImageView iconVan;
    private TextView titleVan;
    private Button btnShare;
    private Button btnCheckKnowledge;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_van);

        setupActionBar();
        initViews();
        wireShare();
        wireKnowledgeCheck();
    }

    private void setupActionBar() {
        ActionBar ab = getSupportActionBar();
        if (ab != null) {
            ab.setTitle("Van");
            ab.setDisplayHomeAsUpEnabled(true);
        }
    }

    private void initViews() {
        iconVan = findViewById(R.id.iconVan);
        titleVan = findViewById(R.id.titleVan);
        btnShare = findViewById(R.id.btnShareVan);
        btnCheckKnowledge = findViewById(R.id.btnCheckKnowledge);
        titleVan.setText("Learn About Vans");
    }

    private void wireShare() {
        btnShare.setOnClickListener(v -> {
            String shareText = buildShareMessage();
            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_SUBJECT, "Learning About Vans");
            send.putExtra(Intent.EXTRA_TEXT, shareText);
            startActivity(Intent.createChooser(send, "Share via"));
        });
    }

    private void wireKnowledgeCheck() {
        btnCheckKnowledge.setOnClickListener(v -> {
            Intent intent = new Intent(this, KnowledgeCheckActivity.class);
            intent.putExtra("topic", "van");
            startActivity(intent);
        });
    }

    private String buildShareMessage() {
        return "I'm learning about Vans:\n"
                + "• Features and uses of vans\n"
                + "• Tips for van owners\n"
                + "• Fun facts about vans\n\n"
                + "Example Tip:\nKeep your van organized for long trips!";
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}