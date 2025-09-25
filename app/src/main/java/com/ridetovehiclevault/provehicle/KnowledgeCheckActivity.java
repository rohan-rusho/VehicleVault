package com.ridetovehiclevault.provehicle;

import android.app.AlertDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class KnowledgeCheckActivity extends AppCompatActivity {
    private TextView tvKnowledgeProgress, tvKnowledgeQuestion;
    private CardView[] cardOptions = new CardView[4];
    private TextView[] tvOptions = new TextView[4];
    private AppCompatButton btnNextKnowledge;

    private List<Question> questions;
    private int currentQuestion = 0;
    private int correctAnswers = 0;
    private int selectedOption = -1;
    private int displayedCorrectIndex = -1;
    private String topic = "";

    public static class Question {
        String question;
        String[] options;
        int correctIndex;
        public Question(String question, String[] options, int correctIndex) {
            this.question = question;
            this.options = options;
            this.correctIndex = correctIndex;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_knowledge_check);

        tvKnowledgeProgress = findViewById(R.id.tvKnowledgeProgress);
        tvKnowledgeQuestion = findViewById(R.id.tvKnowledgeQuestion);

        cardOptions[0] = findViewById(R.id.cardKOption1);
        cardOptions[1] = findViewById(R.id.cardKOption2);
        cardOptions[2] = findViewById(R.id.cardKOption3);
        cardOptions[3] = findViewById(R.id.cardKOption4);

        tvOptions[0] = findViewById(R.id.tvKOption1);
        tvOptions[1] = findViewById(R.id.tvKOption2);
        tvOptions[2] = findViewById(R.id.tvKOption3);
        tvOptions[3] = findViewById(R.id.tvKOption4);

        btnNextKnowledge = findViewById(R.id.btnNextKnowledge);

        topic = getIntent().getStringExtra("topic");
        if (topic == null) topic = "car";

        questions = getQuestionsForVehicle(topic);
        Collections.shuffle(questions);
        if (questions.size() > 4) questions = questions.subList(0, 4);

        for (int i = 0; i < 4; i++) {
            final int idx = i;
            cardOptions[i].setOnClickListener(v -> selectOption(idx));
        }

        btnNextKnowledge.setOnClickListener(v -> {
            if (selectedOption == -1) return;
            if (selectedOption == displayedCorrectIndex) correctAnswers++;
            currentQuestion++;
            if (currentQuestion < questions.size()) {
                selectedOption = -1;
                showQuestion();
            } else {
                showResult();
            }
        });

        showQuestion();
    }

    private void showQuestion() {
        Question q = questions.get(currentQuestion);
        tvKnowledgeProgress.setText("Question " + (currentQuestion + 1) + " of " + questions.size());
        tvKnowledgeQuestion.setText(q.question);

        List<Integer> optionOrder = new ArrayList<>();
        for (int i = 0; i < 4; i++) optionOrder.add(i);
        Collections.shuffle(optionOrder);

        for (int i = 0; i < 4; i++) {
            int optionIdx = optionOrder.get(i);
            tvOptions[i].setText(q.options[optionIdx]);
            tvOptions[i].setTextColor(getResources().getColor(R.color.white, null));
            cardOptions[i].setCardBackgroundColor(getResources().getColor(R.color.card_bg, null));
            if (optionIdx == q.correctIndex) displayedCorrectIndex = i;
        }
        selectedOption = -1;
    }

    private void selectOption(int idx) {
        selectedOption = idx;
        for (int i = 0; i < 4; i++) {
            if (i == idx) {
                cardOptions[i].setCardBackgroundColor(Color.parseColor("#F57C00"));
                tvOptions[i].setTextColor(Color.WHITE);
            } else {
                cardOptions[i].setCardBackgroundColor(getResources().getColor(R.color.card_bg, null));
                tvOptions[i].setTextColor(getResources().getColor(R.color.white, null));
            }
        }
    }

    private void showResult() {
        int percent = (int) (correctAnswers * 100.0 / questions.size());
        String topicLabel = topic.substring(0,1).toUpperCase() + topic.substring(1);
        new AlertDialog.Builder(this)
                .setTitle("Result")
                .setMessage("You scored " + correctAnswers + "/" + questions.size() + "\n"
                        + "Your knowledge is " + percent + "% on " + topicLabel + ".")
                .setCancelable(false)
                .setPositiveButton("OK", (dialog, which) -> finish())
                .show();
    }

    private List<Question> getQuestionsForVehicle(String topic) {
        List<Question> list = new ArrayList<>();
        switch (topic) {
            case "car":
                list.add(new Question("What is a typical car used for?", new String[]{"Personal transport", "Farming", "Space travel", "Mining"}, 0));
                list.add(new Question("How many wheels does a standard car have?", new String[]{"4", "2", "6", "8"}, 0));
                list.add(new Question("Which of these is a type of car?", new String[]{"Sedan", "Bicycle", "Airplane", "Cargo Ship"}, 0));
                list.add(new Question("What fuel can power a car?", new String[]{"Gasoline", "Water", "Sand", "Wood"}, 0));
                list.add(new Question("Who is credited with inventing the first modern car?", new String[]{"Karl Benz", "Elon Musk", "Henry Ford", "Wright Brothers"}, 0));
                break;
            case "bus":
                list.add(new Question("What is a bus designed to do?", new String[]{"Carry many passengers", "Race", "Fly", "Sail"}, 0));
                list.add(new Question("Buses usually operate on:", new String[]{"Fixed routes", "No wheels", "The ocean", "Underground only"}, 0));
                list.add(new Question("What do you call a double-decker bus?", new String[]{"A bus with two levels", "A race car", "A flying bus", "A farm vehicle"}, 0));
                list.add(new Question("Which city is famous for its red double-decker buses?", new String[]{"London", "New York", "Tokyo", "Sydney"}, 0));
                break;
            case "bike":
                list.add(new Question("How many wheels does a bicycle have?", new String[]{"2", "3", "4", "6"}, 0));
                list.add(new Question("What powers a traditional bike?", new String[]{"Pedals", "Gasoline", "Coal", "Solar panels"}, 0));
                list.add(new Question("What protective gear should you wear on a bike?", new String[]{"Helmet", "Tie", "Gloves only", "None"}, 0));
                list.add(new Question("Which is a popular type of bike?", new String[]{"Mountain bike", "Submarine", "Helicopter", "Truck"}, 0));
                break;
            case "truck":
                list.add(new Question("What is the main use of a truck?", new String[]{"Transporting goods", "Carrying people only", "Flying", "Swimming"}, 0));
                list.add(new Question("Which truck is used for construction?", new String[]{"Dump truck", "Fire truck", "Sports car", "Sedan"}, 0));
                list.add(new Question("What is a pickup?", new String[]{"A small truck", "A boat", "A bike", "A train"}, 0));
                list.add(new Question("Which of these is a famous truck brand?", new String[]{"Ford", "Nike", "Apple", "Tesla"}, 0));
                break;
            case "train":
                list.add(new Question("What do trains run on?", new String[]{"Tracks", "Roads", "Water", "Air"}, 0));
                list.add(new Question("Which is a fast passenger train?", new String[]{"Bullet train", "Cargo truck", "Bus", "Boat"}, 0));
                list.add(new Question("What is a freight train used for?", new String[]{"Carrying goods", "Carrying water", "Flying", "Fishing"}, 0));
                list.add(new Question("Which country is known for Shinkansen trains?", new String[]{"Japan", "USA", "Brazil", "Italy"}, 0));
                break;
            case "plane":
                list.add(new Question("What is a plane's primary function?", new String[]{"Flying", "Swimming", "Driving", "Digging"}, 0));
                list.add(new Question("What do planes need for takeoff?", new String[]{"Runway", "Train tracks", "Bike path", "River"}, 0));
                list.add(new Question("Which is a part of a plane?", new String[]{"Wing", "Handlebar", "Propeller cap", "Paddle"}, 0));
                list.add(new Question("Who made the first powered flight?", new String[]{"Wright Brothers", "Einstein", "Columbus", "Newton"}, 0));
                break;
            case "boat":
                list.add(new Question("Where do boats travel?", new String[]{"Water", "Air", "Road", "Rail"}, 0));
                list.add(new Question("Which is a type of boat?", new String[]{"Yacht", "Bike", "Truck", "Plane"}, 0));
                list.add(new Question("What do you wear for safety on a boat?", new String[]{"Life jacket", "Helmet", "Seat belt", "Wings"}, 0));
                list.add(new Question("Which vehicle can float?", new String[]{"Boat", "Car", "Train", "Bike"}, 0));
                break;
            case "van":
                list.add(new Question("What is a van commonly used for?", new String[]{"Transporting people or goods", "Flying", "Sailing", "Mining"}, 0));
                list.add(new Question("Which van is used for deliveries?", new String[]{"Cargo van", "Sports car", "Boat", "Plane"}, 0));
                list.add(new Question("How many doors does a typical van have?", new String[]{"4 or more", "2", "1", "None"}, 0));
                list.add(new Question("Which can be a type of van?", new String[]{"Camper van", "Fire engine", "Helicopter", "Train"}, 0));
                break;
            default:
                // Fallback questions (about vehicles in general)
                list.add(new Question("Which vehicle is used for personal travel?", new String[]{"Car", "Boat", "Truck", "Plane"}, 0));
                list.add(new Question("Which vehicle floats on water?", new String[]{"Boat", "Car", "Plane", "Train"}, 0));
                list.add(new Question("Which vehicle runs on rails?", new String[]{"Train", "Bus", "Car", "Boat"}, 0));
                list.add(new Question("Which vehicle flies in the sky?", new String[]{"Plane", "Bike", "Car", "Truck"}, 0));
        }
        return list;
    }
}