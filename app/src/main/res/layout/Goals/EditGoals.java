package jd.ac.astra.polytechnic.prg6_project_misavings_kel01.Goals;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

import db.DbHelper;
import jd.ac.astra.polytechnic.prg6_project_misavings_kel01.R;
import model.Finance;
import model.Goal;

public class EditGoals extends AppCompatActivity {

    private DbHelper dbHelper;
    private Goal currentGoal;
    private TextView goalNama, goalsaved;
    private EditText savedNominal;
    private Button saveButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.goal_edit);

        dbHelper = new DbHelper(this);

        goalNama = findViewById(R.id.tv_goal_name);
        goalsaved = findViewById(R.id.tv_goal_saved);
        savedNominal = findViewById(R.id.et_saved_already);
        saveButton = findViewById(R.id.btn_save_tambahGoals);

        int goalId = getIntent().getIntExtra("GOAL_ID", -1);

        if (goalId != -1) {
            currentGoal = dbHelper.getGoalById(goalId);
            if (currentGoal != null) {
                goalNama.setText(currentGoal.getGoalName());
                goalsaved.setText(String.valueOf(currentGoal.getSavedAlready())); // Convert double to String
            }
        }

        saveButton.setOnClickListener(v -> {
            String updatedGoalName = goalNama.getText().toString();
            double savedNominalValue = Double.parseDouble(savedNominal.getText().toString());
            double saved = Double.parseDouble(goalsaved.getText().toString());
            double savedTotal = saved + savedNominalValue;
            String currentDate = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Calendar.getInstance().getTime());

            currentGoal.setGoalName(updatedGoalName);
            currentGoal.setSavedAlready(savedTotal);

            Finance finance = new Finance();
            finance.setUserId(1);
            finance.setTypeOfFinance(2);
            finance.setDateCreated(currentDate);
            finance.setAmount(savedNominalValue);
            finance.setStorageId(0);
            finance.setDescription(goalNama.getText().toString());

            DbHelper dbHelper = new DbHelper(this);
            boolean isInserted = dbHelper.insertFinance(finance);

            boolean isUpdated = dbHelper.updateGoal(currentGoal);

            if (isInserted) {
                if (isUpdated) {
                    Toast.makeText(EditGoals.this, "Goals berhasil diperbarui", Toast.LENGTH_SHORT).show();
                    resetInputFields();
                } else {
                    Toast.makeText(EditGoals.this, "Gagal memperbarui goal", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(EditGoals.this, "Gagal memperbarui goal", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void resetInputFields() {
        savedNominal.setText("");
    }
}
