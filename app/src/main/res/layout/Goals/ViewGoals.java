package jd.ac.astra.polytechnic.prg6_project_misavings_kel01.Goals;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

import db.DbHelper;
import jd.ac.astra.polytechnic.prg6_project_misavings_kel01.R;
import model.Goal;

public class ViewGoals extends AppCompatActivity {
    private Button btnAddGoal;
    private ListView listViewGoals;
    private GoalAdapter adapter;
    private DbHelper dbHelper;
    private List<Goal> goalList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.goal);

        btnAddGoal = findViewById(R.id.btn_add_goal);
        listViewGoals = findViewById(R.id.listViewGoals);
        dbHelper = new DbHelper(this);
        loadGoals();

        btnAddGoal.setOnClickListener(v -> {
            Intent intent = new Intent(ViewGoals.this, AddGoals.class);
            startActivity(intent);
        });
    }

    private void loadGoals() {
        goalList = dbHelper.getAllGoals();
        adapter = new GoalAdapter(this, goalList);
        listViewGoals.setAdapter(adapter);
    }
}
