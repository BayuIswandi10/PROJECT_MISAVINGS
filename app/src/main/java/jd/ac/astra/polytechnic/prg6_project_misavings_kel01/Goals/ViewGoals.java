package jd.ac.astra.polytechnic.prg6_project_misavings_kel01.Goals;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

import db.DbHelper;
import jd.ac.astra.polytechnic.prg6_project_misavings_kel01.DashActivity;
import jd.ac.astra.polytechnic.prg6_project_misavings_kel01.R;
import jd.ac.astra.polytechnic.prg6_project_misavings_kel01.SessionManager;
import model.Goal;

public class ViewGoals extends AppCompatActivity {
    private Button btnAddGoal;
    private TextView buttonback;
    private ListView listViewGoals;
    private GoalAdapter adapter;
    private DbHelper dbHelper;
    private List<Goal> goalList;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.goal);

        btnAddGoal = findViewById(R.id.btn_add_goal);
        listViewGoals = findViewById(R.id.listViewGoals);
        buttonback = findViewById(R.id.back);
        dbHelper = new DbHelper(this);
        sessionManager = new SessionManager(this);

        loadGoals();

        btnAddGoal.setOnClickListener(v -> {
            Intent intent = new Intent(ViewGoals.this, AddGoals.class);
            startActivity(intent);
        });

        buttonback.setOnClickListener(v -> {
            Intent intent = new Intent(ViewGoals.this, DashActivity.class);
            startActivity(intent);
            finish();
        });
    }

    private void loadGoals() {
        int userId = sessionManager.getUserId(); // Get user ID from session manager
        goalList = dbHelper.getAllGoalsForUser(userId); // Fetch goals specific to the logged-in user
        adapter = new GoalAdapter(this, goalList);
        listViewGoals.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadGoals(); // Reload goals when the activity resumes
    }
}
