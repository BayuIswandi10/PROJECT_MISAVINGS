package jd.ac.astra.polytechnic.prg6_project_misavings_kel01.storage;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import db.DbHelper;
import jd.ac.astra.polytechnic.prg6_project_misavings_kel01.DashActivity;
import jd.ac.astra.polytechnic.prg6_project_misavings_kel01.R;
import jd.ac.astra.polytechnic.prg6_project_misavings_kel01.SessionManager;
import model.FinancialStorage;

public class ViewStorage extends AppCompatActivity {

    FloatingActionButton fab;
    private ListView listView;
    private DbHelper dbHelper;
    private ArrayList<FinancialStorage> financialArrayList;
    private StorageAdapter adapter;
    private SessionManager sessionManager;
    private int loggedInUserId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.storage_view);

        dbHelper = new DbHelper(this);
        sessionManager = new SessionManager(this); // Inisialisasi SessionManager
        listView = findViewById(R.id.listViewStorage);
        TextView back = findViewById(R.id.back);
        fab = findViewById(R.id.fab);

        // Ambil USER_ID dari SessionManager
        loggedInUserId = sessionManager.getUserId();

        // Initialize adapter
        financialArrayList = new ArrayList<>();
        adapter = new StorageAdapter(this, financialArrayList, dbHelper);
        listView.setAdapter(adapter);

        // Set listener for FAB to open AddStorageActivity
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ViewStorage.this, AddStorage.class);
                intent.putExtra("USER_ID", loggedInUserId);
                startActivity(intent);
            }
        });

        // Listener untuk tombol kembali
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ViewStorage.this, DashActivity.class);
                startActivity(intent);
                finish(); // Mengakhiri ViewStorage activity
            }
        });
    }

    // Method untuk memuat ulang data dari database
    private void reloadData() {
        financialArrayList.clear(); // Menghapus data lama
        financialArrayList.addAll(dbHelper.getAllFinancialStorageByUserId(loggedInUserId)); // Memuat data baru dari database sesuai USER_ID
        adapter.notifyDataSetChanged(); // Memberitahu adapter bahwa data telah berubah
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Memuat data dari database dan memperbarui ListView
        reloadData();
    }
}