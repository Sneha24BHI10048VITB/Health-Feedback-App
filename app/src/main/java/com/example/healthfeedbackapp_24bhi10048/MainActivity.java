
package com.example.healthfeedbackapp_24bhi10048;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText patientName, comments;
    RatingBar ratingBar;
    Button submitButton;
    TextView feedbackList;

    StringBuilder feedbackHistory = new StringBuilder();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        patientName = findViewById(R.id.patientName);
        comments = findViewById(R.id.comments);
        ratingBar = findViewById(R.id.ratingBar);
        submitButton = findViewById(R.id.submitButton);
        feedbackList = findViewById(R.id.feedbackList);

        submitButton.setOnClickListener(v -> {

            String name = patientName.getText().toString().trim();
            String comment = comments.getText().toString().trim();

            float rating = ratingBar.getRating();

            if (name.isEmpty()) {
                patientName.setError("Please enter your name");
                return;
            }

            if (rating == 0) {
                Toast.makeText(this,
                        "Please select a rating",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            if (comment.isEmpty()) {
                comments.setError("Please enter your comments");
                return;
            }

            String feedback = "Patient Name: " + name +
                    "\nRating: " + rating + " / 5 Stars" +
                    "\nComments: " + comment +
                    "\n-------------------------\n";

            feedbackHistory.append(feedback);

            feedbackList.setText(feedbackHistory.toString());

            Toast.makeText(this,
                    "Feedback submitted successfully!",
                    Toast.LENGTH_LONG).show();

            patientName.setText("");
            comments.setText("");
            ratingBar.setRating(0);
        });
    }
}
