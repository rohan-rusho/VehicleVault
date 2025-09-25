package com.ridetovehiclevault.provehicle;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class MainActivity extends AppCompatActivity {

    private CardView cardCar, cardBus, cardBike, cardTruck, cardTrain, cardPlane, cardBoat, cardVan;
    private TextView btnCar, btnBus, btnBike, btnTruck, btnTrain, btnPlane, btnBoat, btnVan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // CardViews
        cardCar = findViewById(R.id.cardCar);
        cardBus = findViewById(R.id.cardBus);
        cardBike = findViewById(R.id.cardBike);
        cardTruck = findViewById(R.id.cardTruck);
        cardTrain = findViewById(R.id.cardTrain);
        cardPlane = findViewById(R.id.cardPlane);
        cardBoat = findViewById(R.id.cardBoat);
        cardVan = findViewById(R.id.cardVan);

        // TextViews (for clickable text)
        btnCar = findViewById(R.id.btnCar);
        btnBus = findViewById(R.id.btnBus);
        btnBike = findViewById(R.id.btnBike);
        btnTruck = findViewById(R.id.btnTruck);
        btnTrain = findViewById(R.id.btnTrain);
        btnPlane = findViewById(R.id.btnPlane);
        btnBoat = findViewById(R.id.btnBoat);
        btnVan = findViewById(R.id.btnVan);

        // Card click listeners
        cardCar.setOnClickListener(v -> openDetail(CarDetailActivity.class));
        cardBus.setOnClickListener(v -> openDetail(BusDetailActivity.class));
        cardBike.setOnClickListener(v -> openDetail(BikeDetailActivity.class));
        cardTruck.setOnClickListener(v -> openDetail(TruckDetailActivity.class));
        cardTrain.setOnClickListener(v -> openDetail(TrainDetailActivity.class));
        cardPlane.setOnClickListener(v -> openDetail(PlaneDetailActivity.class));
        cardBoat.setOnClickListener(v -> openDetail(BoatDetailActivity.class));
        cardVan.setOnClickListener(v -> openDetail(VanDetailActivity.class));

        // Text click listeners (so text is also clickable)
        btnCar.setOnClickListener(v -> openDetail(CarDetailActivity.class));
        btnBus.setOnClickListener(v -> openDetail(BusDetailActivity.class));
        btnBike.setOnClickListener(v -> openDetail(BikeDetailActivity.class));
        btnTruck.setOnClickListener(v -> openDetail(TruckDetailActivity.class));
        btnTrain.setOnClickListener(v -> openDetail(TrainDetailActivity.class));
        btnPlane.setOnClickListener(v -> openDetail(PlaneDetailActivity.class));
        btnBoat.setOnClickListener(v -> openDetail(BoatDetailActivity.class));
        btnVan.setOnClickListener(v -> openDetail(VanDetailActivity.class));
    }

    private void openDetail(Class<?> detailActivity) {
        Intent intent = new Intent(this, detailActivity);
        startActivity(intent);
    }
}