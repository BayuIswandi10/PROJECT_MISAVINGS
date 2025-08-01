package jd.ac.astra.polytechnic.prg6_project_misavings_kel01.storage;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import db.DbHelper;
import jd.ac.astra.polytechnic.prg6_project_misavings_kel01.R;
import model.FinancialStorage;
import jd.ac.astra.polytechnic.prg6_project_misavings_kel01.SessionManager; // Import SessionManager

public class AddStorage extends AppCompatActivity {
    private EditText storageName;
    private Button buttonSave, buttonBack;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.storage_add_form);

        storageName = findViewById(R.id.text_storage);
        buttonSave = findViewById(R.id.button_update_storage);
        buttonBack = findViewById(R.id.button_back);

        sessionManager = new SessionManager(this); // Inisialisasi SessionManager

        buttonSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveData();
            }
        });

        buttonBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AddStorage.this, ViewStorage.class);
                startActivity(intent);
                finish();
            }
        });
    }

    private void saveData() {
        String name = storageName.getText().toString().trim();
        int status = 1;

        if (name.isEmpty()) {
            Toast.makeText(this, "Silakan isi data terlebih dahulu!", Toast.LENGTH_SHORT).show();
        } else {
            int userId = sessionManager.getUserId(); // Mendapatkan userId dari SessionManager

            if (userId != -1) { // Pastikan userId valid
                FinancialStorage storage = new FinancialStorage();
                storage.setStorageName(name);
                storage.setStatus(status);
                storage.setUserId(userId);
                DbHelper dbHelper = new DbHelper(this);
                boolean isInserted = dbHelper.insertFinancialStorage(storage);

                if (isInserted) {
                    Toast.makeText(this, "Data Berhasil Ditambahkan!", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(this, "Gagal menyimpan data storage", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "User tidak terdaftar. Silakan login ulang.", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
