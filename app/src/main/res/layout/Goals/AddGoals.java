package jd.ac.astra.polytechnic.prg6_project_misavings_kel01.Goals;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

import db.DbHelper;
import jd.ac.astra.polytechnic.prg6_project_misavings_kel01.R;
import model.Finance;
import model.Goal;

public class AddGoals extends AppCompatActivity {
    Button save;
    EditText etGoalName, etTarget, etSaved, etColor, etIcon;
    DatePicker etDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.goal_form);

        save = findViewById(R.id.btn_save_goals);
        etGoalName = findViewById(R.id.et_goal_name);
        etTarget = findViewById(R.id.et_target_amount);
        etSaved = findViewById(R.id.et_saved_already);
        etColor = findViewById(R.id.et_goal_color);
        etIcon = findViewById(R.id.et_goal_icon);
        etDate = findViewById(R.id.et_desired_date);

        save.setOnClickListener(v -> {
            String goalName = etGoalName.getText().toString().trim();
            double targetAmount = Double.parseDouble(etTarget.getText().toString().trim());
            double savedAlready = Double.parseDouble(etSaved.getText().toString().trim());
            String goalColor = etColor.getText().toString().trim();
            String goalIcon = etIcon.getText().toString().trim();
            String targetDate = formatDate(etDate.getYear(), etDate.getMonth(), etDate.getDayOfMonth());
            String currentDate = getCurrentDateTime();

            Goal goal = new Goal(
                    0,
                    1,
                    goalName,
                    currentDate,
                    targetDate,
                    targetAmount,
                    savedAlready,
                    currentDate,
                    goalColor,
                    goalIcon,
                    1
            );
            DbHelper dbHelper = new DbHelper(AddGoals.this);
            Finance finance = new Finance();
            finance.setUserId(1);
            finance.setTypeOfFinance(2);
            finance.setDateCreated(currentDate);
            finance.setAmount(savedAlready);
            finance.setStorageId(0);
            finance.setDescription(goalName);
            boolean isInserted = dbHelper.insertFinance(finance);
            boolean inserted = dbHelper.insertGoal(goal);

            if (isInserted) {
                if (inserted) {
                    Toast.makeText(AddGoals.this, "Goals berhasil disimpan", Toast.LENGTH_SHORT).show();
                    resetInputFields();
                } else {
                    Toast.makeText(AddGoals.this, "Gagal menyimpan goal", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(AddGoals.this, "Gagal menyimpan goal", Toast.LENGTH_SHORT).show();
            }
        });

        etDate.setOnClickListener(view -> {
            Calendar today = Calendar.getInstance();
            today.add(Calendar.DAY_OF_MONTH, 1);

            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    AddGoals.this,
                    (view1, year, month, dayOfMonth) -> etDate.updateDate(year, month, dayOfMonth),
                    today.get(Calendar.YEAR),
                    today.get(Calendar.MONTH),
                    today.get(Calendar.DAY_OF_MONTH)
            );

            datePickerDialog.getDatePicker().setMinDate(today.getTimeInMillis());
            datePickerDialog.show();
        });
    }

    private void resetInputFields() {
        etGoalName.setText("");
        etTarget.setText("");
        etSaved.setText("");
        etColor.setText("");
        etIcon.setText("");
    }

    private String getCurrentDateTime() {
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        return dateFormat.format(calendar.getTime());
    }

    private String formatDate(int year, int month, int day) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(year, month, day);
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        return dateFormat.format(calendar.getTime());
    }
}