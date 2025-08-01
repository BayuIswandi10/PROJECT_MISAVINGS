package jd.ac.astra.polytechnic.prg6_project_misavings_kel01;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import db.DbHelper;
import jd.ac.astra.polytechnic.prg6_project_misavings_kel01.Goals.ViewGoals;
import jd.ac.astra.polytechnic.prg6_project_misavings_kel01.Income.View_Income;
import jd.ac.astra.polytechnic.prg6_project_misavings_kel01.Outcome.View_Outcome;
import jd.ac.astra.polytechnic.prg6_project_misavings_kel01.storage.ViewStorage;

public class DashActivity extends AppCompatActivity {

    private int userId;
    private DbHelper dbHelper;
    private SessionManager sessionManager; // Add this line

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dashboard);

        // Initialize the database helper
        dbHelper = new DbHelper(this);

        // Initialize the session manager and retrieve userId
        sessionManager = new SessionManager(this);
        userId = sessionManager.getUserId(); // Retrieve user ID from session manager

        // Get total finance and set it to the TextView
        TextView totalFinanceTextView = findViewById(R.id.totalFinance);
        String totalFinance = dbHelper.getTotalFinance(userId); // Pass userId as argument
        totalFinanceTextView.setText(totalFinance);

        // INCOME
        CardView buttonIncome = findViewById(R.id.cardIncome);
        buttonIncome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DashActivity.this, View_Income.class);
                startActivity(intent);
            }
        });

        // GOAL
        CardView buttonGoals = findViewById(R.id.cardGoals);
        buttonGoals.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DashActivity.this, ViewGoals.class);
                startActivity(intent);
            }
        });

        // REPORT
        CardView buttonReport = findViewById(R.id.cardReport);
        buttonReport.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DashActivity.this, ReportActivity.class);
                startActivity(intent);
            }
        });

        // OUTCOME
        CardView buttonOutcome = findViewById(R.id.cardOutcome);
        buttonOutcome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DashActivity.this, View_Outcome.class);
                startActivity(intent);
            }
        });

        // STORAGE
        CardView buttonmanageStorage = findViewById(R.id.cardmanageStorage);
        buttonmanageStorage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DashActivity.this, ViewStorage.class);
                intent.putExtra("USER_ID", userId); // Pass userId to the next activity
                startActivity(intent);
            }
        });
    }
}
