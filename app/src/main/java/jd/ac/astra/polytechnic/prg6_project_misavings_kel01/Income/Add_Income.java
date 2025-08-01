package jd.ac.astra.polytechnic.prg6_project_misavings_kel01.Income;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

import db.DbHelper;
import jd.ac.astra.polytechnic.prg6_project_misavings_kel01.R;
import jd.ac.astra.polytechnic.prg6_project_misavings_kel01.SessionManager;
import model.Finance;
import model.FinancialStorage;

public class Add_Income extends AppCompatActivity {
    private EditText Date, Amount, Description;
    private Spinner Storage;
    private Button buttonBack;
    private Button buttonSave;
    private ArrayList<FinancialStorage> storageList;
    private DbHelper dbHelper;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.income_form);

        Date = findViewById(R.id.date);
        Amount = findViewById(R.id.amount);
        Storage = findViewById(R.id.storage_spiner);
        Description = findViewById(R.id.description);
        buttonBack = findViewById(R.id.button_back);
        buttonSave = findViewById(R.id.button_save);

        dbHelper = new DbHelper(this);
        sessionManager = new SessionManager(this);

        // Get the current user's ID
        int userId = sessionManager.getUserId();

        // Fetch storage data specific to the logged-in user
        storageList = dbHelper.getAllFinancialStorageForUser(userId);

        ArrayList<String> storageNames = new ArrayList<>();
        for (FinancialStorage storage : storageList) {
            storageNames.add(storage.getStorageName());
        }

        ArrayAdapter<String> storageAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, storageNames);
        storageAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        Storage.setAdapter(storageAdapter);

        // Setup Date Picker for editTextDate
        Date.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePicker();
            }
        });

        buttonBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        buttonSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveData();
            }
        });
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, year1, month1, dayOfMonth) -> {
                    calendar.set(year1, month1, dayOfMonth);
                    @SuppressLint("SimpleDateFormat") SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMMM yyyy", new Locale("id", "ID"));
                    String selectedDate = dateFormat.format(calendar.getTime());
                    Date.setText(selectedDate);
                }, year, month, day);
        datePickerDialog.show();
    }

    private void saveData() {
        String date = Date.getText().toString().trim();
        String amount = Amount.getText().toString().trim();
        String description = Description.getText().toString().trim();
        int storageId = storageList.get(Storage.getSelectedItemPosition()).getStorageId();
        int userId = sessionManager.getUserId(); // Retrieve user ID from session manager

        if (date.isEmpty() || amount.isEmpty() || description.isEmpty()) {
            Toast.makeText(this, "Silakan isi data terlebih dahulu!", Toast.LENGTH_SHORT).show();
        } else {
            Finance finance = new Finance();
            finance.setUserId(userId); // Set userId from session manager
            finance.setTypeOfFinance(1);
            finance.setDateCreated(date);
            finance.setAmount(Double.parseDouble(amount));
            finance.setStorageId(storageId);
            finance.setDescription(description);

            boolean isInserted = dbHelper.insertFinance(finance);

            if (isInserted) {
                Toast.makeText(this, "Data Berhasil Ditambahkan!", Toast.LENGTH_SHORT).show();
                resetInputFields();
                finish();
            } else {
                Toast.makeText(this, "Gagal menyimpan data!", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void resetInputFields() {
        Date.setText("");
        Amount.setText("");
        Description.setText("");
        Storage.setSelection(0);
    }
}

