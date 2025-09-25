package com.ridetovehiclevault.provehicle;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Detail page for the "Bus" module.
 */
public class BusDetailActivity extends AppCompatActivity {

    private ImageView iconBus;
    private TextView titleBus;
    private Button btnShare;
    private Button btnCheckKnowledge;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bus);

        setupActionBar();
        initViews();
        wireShare();
        wireKnowledgeCheck();
    }

    private void setupActionBar() {
        ActionBar ab = getSupportActionBar();
        if (ab != null) {
            ab.setTitle("Bus");
            ab.setDisplayHomeAsUpEnabled(true);
        }
    }

    private void initViews() {
        iconBus = findViewById(R.id.iconBus);
        titleBus = findViewById(R.id.titleBus);
        btnShare = findViewById(R.id.btnShareBus);
        btnCheckKnowledge = findViewById(R.id.btnCheckKnowledge);
        titleBus.setText("Learn About Buses");
    }

    private void wireShare() {
        btnShare.setOnClickListener(v -> {
            String shareText = buildShareMessage();
            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_SUBJECT, "Learning About Buses");
            send.putExtra(Intent.EXTRA_TEXT, shareText);
            startActivity(Intent.createChooser(send, "Share via"));
        });
    }

    private void wireKnowledgeCheck() {
        btnCheckKnowledge.setOnClickListener(v -> {
            Intent intent = new Intent(this, KnowledgeCheckActivity.class);
            intent.putExtra("topic", "bus");
            startActivity(intent);
        });
    }

    private String buildShareMessage() {
        return "I'm learning about Buses:\n"
                + "• Types and features of buses\n"
                + "• Public transport tips\n"
                + "• Fun facts and more!\n\n"
                + "Example Tip:\nAlways wait for the bus to come to a complete stop before boarding.";
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}