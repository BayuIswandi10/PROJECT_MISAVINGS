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

public class UpdateStorage extends AppCompatActivity {

    private EditText storageNameUpdate;
    private Button buttonUpdate;

    private DbHelper dbHelper;
    private int storageIdToUpdate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.storage_update_form);

        storageNameUpdate = findViewById(R.id.text_storage);
        buttonUpdate = findViewById(R.id.btn_storageupdate);
        dbHelper = new DbHelper(this);

        Intent intent = getIntent();
        storageIdToUpdate = intent.getIntExtra("storage_id", -1);
        String currentStorageName = intent.getStringExtra("storage_name");

        if (storageIdToUpdate != -1) {
            storageNameUpdate.setText(currentStorageName);
        }

        buttonUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updateStorage();
            }
        });
    }

    private void updateStorage() {
        String updatedStorageName = storageNameUpdate.getText().toString().trim();

        if (updatedStorageName.isEmpty()) {
            Toast.makeText(this, "Harap lengkapi semua data", Toast.LENGTH_SHORT).show();
        } else {
            FinancialStorage storage = new FinancialStorage();
            storage.setStorageId(storageIdToUpdate);
            storage.setStorageName(updatedStorageName);
            storage.setStatus(1);

            boolean isUpdated = dbHelper.updateFinancialStorage(storage);

            if (isUpdated) {
                Toast.makeText(this, "Data Berhasil Diperbarui!", Toast.LENGTH_SHORT).show();
                finish(); // Menutup activity setelah data berhasil diperbarui
            } else {
                Toast.makeText(this, "Gagal memperbarui data storage", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
