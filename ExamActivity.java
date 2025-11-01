package com.example.onlineexamsystem;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ExamActivity extends AppCompatActivity {

    TextView questionText, questionNumber;
    RadioGroup optionsGroup;
    RadioButton option1, option2, option3, option4;
    Button nextBtn;

    String[] questions = {
            "Which language is used for Android development?",
            "Which company developed Java?",
            "Which keyword is used to inherit a class in Java?",
            "What does JVM stand for?",
            "Which method is the entry point of a Java program?"
    };

    String[][] options = {
            {"Java", "Python", "Swift", "C++"},
            {"Sun Microsystems", "Microsoft", "IBM", "Apple"},
            {"extends", "implements", "inherits", "super"},
            {"Java Virtual Machine", "Java Verified Machine", "Just Virtual Memory", "Java Variable Mode"},
            {"start()", "run()", "main()", "init()"}
    };

    int[] correctAnswers = {0, 0, 0, 0, 2};  // index of correct answers
    int score = 0;
    int index = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exam);

        questionText = findViewById(R.id.questionText);
        questionNumber = findViewById(R.id.questionNumber);
        optionsGroup = findViewById(R.id.optionsGroup);
        option1 = findViewById(R.id.option1);
        option2 = findViewById(R.id.option2);
        option3 = findViewById(R.id.option3);
        option4 = findViewById(R.id.option4);
        nextBtn = findViewById(R.id.nextButton);

        loadQuestion();

        nextBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int selectedId = optionsGroup.getCheckedRadioButtonId();
                if (selectedId == -1) return;

                int userAnswer = optionsGroup.indexOfChild(findViewById(selectedId));
                if (userAnswer == correctAnswers[index]) score++;

                index++;
                if (index < questions.length) {
                    loadQuestion();
                } else {
                    Intent intent = new Intent(ExamActivity.this, ResultActivity.class);
                    intent.putExtra("score", score);
                    intent.putExtra("total", questions.length);
                    startActivity(intent);
                    finish();
                }
            }
        });
    }

    private void loadQuestion() {
        questionNumber.setText("Question " + (index + 1) + "/" + questions.length);
        questionText.setText(questions[index]);
        option1.setText(options[index][0]);
        option2.setText(options[index][1]);
        option3.setText(options[index][2]);
        option4.setText(options[index][3]);
        optionsGroup.clearCheck();
    }
}