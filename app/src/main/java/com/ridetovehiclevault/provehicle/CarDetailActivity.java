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
 * Detail page for the "Car" module.
 */
public class CarDetailActivity extends AppCompatActivity {

    private ImageView iconCar;
    private TextView titleCar;
    private Button btnShare;
    private Button btnCheckKnowledge;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_car);

        setupActionBar();
        initViews();
        wireShare();
        wireKnowledgeCheck();
    }

    private void setupActionBar() {
        ActionBar ab = getSupportActionBar();
        if (ab != null) {
            ab.setTitle("Car");
            ab.setDisplayHomeAsUpEnabled(true);
        }
    }

    private void initViews() {
        iconCar = findViewById(R.id.iconCar);
        titleCar = findViewById(R.id.titleCar);
        btnShare = findViewById(R.id.btnShareCar);
        btnCheckKnowledge = findViewById(R.id.btnCheckKnowledge);
        titleCar.setText("Learn About Cars");
    }

    private void wireShare() {
        btnShare.setOnClickListener(v -> {
            String shareText = buildShareMessage();
            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_SUBJECT, "Learning About Cars");
            send.putExtra(Intent.EXTRA_TEXT, shareText);
            startActivity(Intent.createChooser(send, "Share via"));
        });
    }

    private void wireKnowledgeCheck() {
        btnCheckKnowledge.setOnClickListener(v -> {
            Intent intent = new Intent(this, KnowledgeCheckActivity.class);
            intent.putExtra("topic", "car");
            startActivity(intent);
        });
    }

    private String buildShareMessage() {
        return "I'm learning about Cars:\n"
                + "• Types and features of cars\n"
                + "• Fun facts and tips\n"
                + "• Car maintenance basics\n\n"
                + "Example Tip:\nRegularly check tire pressure and oil levels!";
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}