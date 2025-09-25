package com.ridetovehiclevault.provehicle;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

public class TrainDetailActivity extends AppCompatActivity {

    private ImageView iconTrain;
    private TextView titleTrain;
    private Button btnShare;
    private Button btnCheckKnowledge;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_train);

        setupActionBar();
        initViews();
        wireShare();
        wireKnowledgeCheck();
    }

    private void setupActionBar() {
        ActionBar ab = getSupportActionBar();
        if (ab != null) {
            ab.setTitle("Train");
            ab.setDisplayHomeAsUpEnabled(true);
        }
    }

    private void initViews() {
        iconTrain = findViewById(R.id.iconTrain);
        titleTrain = findViewById(R.id.titleTrain);
        btnShare = findViewById(R.id.btnShareTrain);
        btnCheckKnowledge = findViewById(R.id.btnCheckKnowledge);
        titleTrain.setText("Learn About Trains");
    }

    private void wireShare() {
        btnShare.setOnClickListener(v -> {
            String shareText = buildShareMessage();
            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_SUBJECT, "Learning About Trains");
            send.putExtra(Intent.EXTRA_TEXT, shareText);
            startActivity(Intent.createChooser(send, "Share via"));
        });
    }

    private void wireKnowledgeCheck() {
        btnCheckKnowledge.setOnClickListener(v -> {
            Intent intent = new Intent(this, KnowledgeCheckActivity.class);
            intent.putExtra("topic", "train");
            startActivity(intent);
        });
    }

    private String buildShareMessage() {
        return "I'm learning about Trains:\n"
                + "• Types and uses of trains\n"
                + "• Fast travel and freight\n"
                + "• Fun facts about trains\n\n"
                + "Example Tip:\nAlways check your platform and train times before boarding!";
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}