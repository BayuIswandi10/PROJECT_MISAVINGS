package jd.ac.astra.polytechnic.prg6_project_misavings_kel01.Outcome;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;
import db.DbHelper;
import jd.ac.astra.polytechnic.prg6_project_misavings_kel01.DashActivity;
import jd.ac.astra.polytechnic.prg6_project_misavings_kel01.R;
import jd.ac.astra.polytechnic.prg6_project_misavings_kel01.SessionManager;
import model.Finance;

public class View_Outcome extends AppCompatActivity {
    private ListView listViewOutcome;
    private FloatingActionButton fab;
    private TextView back;
    private DbHelper dbHelper;
    private ArrayList<Finance> outcomeArrayList;
    private Adapter_Outcome adapter;
    private TextView totalOutcomeTextView, selisih;
    private SessionManager sessionManager;
    private int userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.outcome_view);

        dbHelper = new DbHelper(this);
        sessionManager = new SessionManager(this);

        listViewOutcome = findViewById(R.id.listViewOutcome);
        fab = findViewById(R.id.fab);
        back = findViewById(R.id.back);
        totalOutcomeTextView = findViewById(R.id.Total_Outcome);
        selisih = findViewById(R.id.selisih);

        outcomeArrayList = new ArrayList<>();
        adapter = new Adapter_Outcome(this, outcomeArrayList, dbHelper);
        listViewOutcome.setAdapter(adapter);

        userId = sessionManager.getUserId(); // Retrieve user ID from session manager

        // Get total finance and set it to the TextView
        String totalFinance = dbHelper.getTotalFinance(userId); // Pass userId as argument
        selisih.setText("Selisih Saldo: " + totalFinance);

        // Check if totalFinance is negative and show warning if true
        double totalFinanceValue = Double.parseDouble(totalFinance.replaceAll("[Rp., ]", ""));
        checkTotalFinance(totalFinanceValue);

        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(View_Outcome.this, Add_Outcome.class);
                startActivity(intent);
            }
        });

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(View_Outcome.this, DashActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    private void updateTotalOutcome() {
        int userId = sessionManager.getUserId(); // Retrieve user ID from session manager
        double totalOutcome = dbHelper.getTotalOutcomeForUser(userId);
        String formattedOutcome = formatRupiah(totalOutcome);
        totalOutcomeTextView.setText(formattedOutcome);

        // Check if totalFinance is negative and show warning if true
        checkTotalFinance(totalOutcome);
    }

    private void reloadData() {
        int userId = sessionManager.getUserId(); // Retrieve user ID from session manager
        outcomeArrayList.clear(); // Clear existing data
        outcomeArrayList.addAll(dbHelper.getAllOutcomeForUser(userId)); // Fetch data for specific user
        adapter.notifyDataSetChanged();
    }

    @Override
    protected void onResume() {
        super.onResume();
        reloadData(); // Reload data when the activity resumes
        updateTotalOutcome(); // Update the total outcome amount
    }

    private String formatRupiah(double number) {
        NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        return format.format(number);
    }

    private void checkTotalFinance(double totalFinance) {
        if (totalFinance < 0) {
            selisih.setTextColor(Color.RED);
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Warning")
                    .setMessage("Pengeluaran anda sudah terlalu banyak")
                    .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.dismiss();
                        }
                    })
                    .create()
                    .show();
        }
    }
}
