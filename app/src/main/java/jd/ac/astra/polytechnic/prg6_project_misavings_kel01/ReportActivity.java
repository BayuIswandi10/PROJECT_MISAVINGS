package jd.ac.astra.polytechnic.prg6_project_misavings_kel01;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;


import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.ValueFormatter;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import db.DbHelper;
import jd.ac.astra.polytechnic.prg6_project_misavings_kel01.Outcome.View_Outcome;
import model.Finance;

public class ReportActivity extends AppCompatActivity {

    private LineChart lineChart;
    private List<Finance> financeData;
    private Map<String, Integer> dateIndexMap;
    private DbHelper dbHelper;
    private TextView Buttonback;
    private MaterialAutoCompleteTextView dropdownMenu;
    private SessionManager sessionManager; // Add SessionManager

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.report_view); // Ensure this matches your layout file
        lineChart = findViewById(R.id.lineChart);
        dropdownMenu = findViewById(R.id.inputTV);
        Buttonback = findViewById(R.id.back);

        // Initialize SessionManager
        sessionManager = new SessionManager(this);

        // Set adapter for dropdown menu
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.options_list, android.R.layout.simple_dropdown_item_1line);
        dropdownMenu.setAdapter(adapter);

        dbHelper = new DbHelper(this);

        // Get the current user's ID
        int userId = sessionManager.getUserId();

        // Fetch finance data for the logged-in user
        financeData = dbHelper.getAllFinanceForUser(userId);

        // Sort financeData by date
        Collections.sort(financeData, new Comparator<Finance>() {
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
            @Override
            public int compare(Finance o1, Finance o2) {
                try {
                    return dateFormat.parse(o1.getDateCreated()).compareTo(dateFormat.parse(o2.getDateCreated()));
                } catch (ParseException e) {
                    e.printStackTrace();
                    return 0;
                }
            }
        });

        dateIndexMap = createDateIndexMap();

        // Set initial data for "All"
        updateChartData("All");

        dropdownMenu.setOnItemClickListener((parent, view, position, id) -> {
            String selectedOption = (String) parent.getItemAtPosition(position);
            updateChartData(selectedOption);
        });

        Buttonback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ReportActivity.this, DashActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    private void updateChartData(String filter) {
        List<LineDataSet> dataSets = new ArrayList<>();

        if (filter.equals("Income") || filter.equals("All")) {
            LineDataSet incomeDataSet = new LineDataSet(incomeDataValues(), "Income Data");
            incomeDataSet.setColor(Color.BLUE);
            incomeDataSet.setCircleColor(Color.BLUE);
            dataSets.add(incomeDataSet);
        }

        if (filter.equals("Outcome") || filter.equals("All")) {
            LineDataSet outcomeDataSet = new LineDataSet(outcomeDataValues(), "Outcome Data");
            outcomeDataSet.setColor(Color.RED);
            outcomeDataSet.setCircleColor(Color.RED);
            dataSets.add(outcomeDataSet);
        }

        LineData data = new LineData(dataSets.toArray(new LineDataSet[0]));
        lineChart.setData(data);

        // Customizing X-axis to show dates
        XAxis xAxis = lineChart.getXAxis();
        xAxis.setValueFormatter(new CustomDateFormatter(getDateLabels()));
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setGranularity(1f);
        xAxis.setGranularityEnabled(true);

        lineChart.invalidate();  // Refresh the chart
    }

    private List<Entry> incomeDataValues() {
        Map<Integer, Float> dataMap = new HashMap<>();
        for (Finance finance : financeData) {
            if (finance.getTypeOfFinance() == 1) {
                int index = dateIndexMap.get(finance.getDateCreated());
                dataMap.put(index, dataMap.getOrDefault(index, 0f) + (float) finance.getAmount());
            }
        }
        return mapToEntries(dataMap);
    }

    private List<Entry> outcomeDataValues() {
        Map<Integer, Float> dataMap = new HashMap<>();
        for (Finance finance : financeData) {
            if (finance.getTypeOfFinance() == 0) {
                int index = dateIndexMap.get(finance.getDateCreated());
                dataMap.put(index, dataMap.getOrDefault(index, 0f) + (float) finance.getAmount());
            }
        }
        return mapToEntries(dataMap);
    }

    private List<Entry> mapToEntries(Map<Integer, Float> dataMap) {
        List<Entry> entries = new ArrayList<>();
        for (Map.Entry<Integer, Float> entry : dataMap.entrySet()) {
            entries.add(new Entry(entry.getKey(), entry.getValue()));
        }
        return entries;
    }

    private Map<String, Integer> createDateIndexMap() {
        Map<String, Integer> dateIndexMap = new HashMap<>();
        int index = 0;
        for (Finance finance : financeData) {
            if (!dateIndexMap.containsKey(finance.getDateCreated())) {
                dateIndexMap.put(finance.getDateCreated(), index++);
            }
        }
        return dateIndexMap;
    }

    private List<String> getDateLabels() {
        List<String> dateLabels = new ArrayList<>(dateIndexMap.keySet());
        Collections.sort(dateLabels, new Comparator<String>() {
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
            @Override
            public int compare(String date1, String date2) {
                try {
                    return dateFormat.parse(date1).compareTo(dateFormat.parse(date2));
                } catch (ParseException e) {
                    e.printStackTrace();
                    return 0;
                }
            }
        });
        return dateLabels;
    }

    private static class CustomDateFormatter extends ValueFormatter {
        private final List<String> dateLabels;

        public CustomDateFormatter(List<String> dateLabels) {
            this.dateLabels = dateLabels;
        }

        @Override
        public String getFormattedValue(float value) {
            int index = (int) value;
            if (index >= 0 && index < dateLabels.size()) {
                return dateLabels.get(index);
            }
            return "";
        }
    }
}

