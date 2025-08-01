package jd.ac.astra.polytechnic.prg6_project_misavings_kel01.Income;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.TextView;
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

public class View_Income extends AppCompatActivity {
    private ListView listViewIncome;
    private FloatingActionButton fab;
    private TextView back;
    private DbHelper dbHelper;
    private ArrayList<Finance> incomeArrayList;
    private Adapter_Income adapter;
    private TextView totalIncomeTextView, jumlahincome;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.income_view);

        dbHelper = new DbHelper(this);
        sessionManager = new SessionManager(this);

        listViewIncome = findViewById(R.id.listViewIncome);
        fab = findViewById(R.id.fab);
        back = findViewById(R.id.back);

        incomeArrayList = new ArrayList<>();
        adapter = new Adapter_Income(this, incomeArrayList, dbHelper);
        listViewIncome.setAdapter(adapter);

        // Dapatkan TextView
        totalIncomeTextView = findViewById(R.id.total_income);
        jumlahincome = findViewById(R.id.jumlah_income); // Tambahkan TextView untuk jumlah income

        // Dapatkan total income dan tampilkan
        int userId = sessionManager.getUserId();
        double totalIncome = dbHelper.getTotalIncomeForUser(userId);
        String formattedIncome = formatRupiah(totalIncome);
        totalIncomeTextView.setText(formattedIncome);

        // Dapatkan jumlah income dan tampilkan
        int jumlahIncome = dbHelper.getJumlahIncome(userId);
        jumlahincome.setText(String.valueOf(jumlahIncome));

        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(View_Income.this, Add_Income.class);
                startActivity(intent);
            }
        });

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(View_Income.this, DashActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    private String formatRupiah(double number) {
        NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        return format.format(number);
    }

    private void reloadData() {
        incomeArrayList.clear(); // Clear existing data
        incomeArrayList.addAll(dbHelper.getAllIncomeForUser(sessionManager.getUserId()));
        int userId = sessionManager.getUserId(); // Retrieve user ID from session manager
        double totalIncome = dbHelper.getTotalIncomeForUser(userId);
        String formattedIncome = formatRupiah(totalIncome);
        totalIncomeTextView.setText(formattedIncome);

        // Dapatkan jumlah income dan tampilkan
        int jumlahIncome = dbHelper.getJumlahIncome(userId);
        jumlahincome.setText(String.valueOf("Jumlah Income:" + jumlahIncome));

        adapter.notifyDataSetChanged();
    }

    @Override
    protected void onResume() {
        super.onResume();
        reloadData();
    }

}
