package jd.ac.astra.polytechnic.prg6_project_misavings_kel01.Outcome;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;
import db.DbHelper;
import jd.ac.astra.polytechnic.prg6_project_misavings_kel01.R;
import model.Finance;

public class Adapter_Outcome extends BaseAdapter {
    private Context context;
    private ArrayList<Finance> outcomeArrayList;
    private DbHelper dbHelper;

    public Adapter_Outcome(Context context, ArrayList<Finance> outcomeArrayList, DbHelper dbHelper) {
        this.context = context;
        this.outcomeArrayList = outcomeArrayList;
        this.dbHelper = dbHelper;
    }

    @Override
    public int getCount() {
        return outcomeArrayList.size();
    }

    @Override
    public Object getItem(int position) {
        return outcomeArrayList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.outcome_list, parent, false);
        }

        Finance income = outcomeArrayList.get(position);

        TextView list_financialId = convertView.findViewById(R.id.listFinancialId);
        TextView list_amount = convertView.findViewById(R.id.listAmount);
        TextView list_date = convertView.findViewById(R.id.listDate);
        Button btnDetail = convertView.findViewById(R.id.btnDetail);

        String financialIdWithPrefix = "FNC00" + income.getFinancialId();
        NumberFormat formatter = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        String formattedAmount = formatter.format(income.getAmount());

        list_financialId.setText(financialIdWithPrefix);
        list_amount.setText(formattedAmount);
        list_date.setText(income.getDateCreated());

        btnDetail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDetailDialog(income);
            }
        });

        return convertView;
    }

    private void showDetailDialog(Finance finance) {
        // Format amount dengan separator rupiah
        NumberFormat formatter = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        String formattedAmount = formatter.format(finance.getAmount());

        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Detail Income")
                .setMessage("Financial ID\t: FNC00" + finance.getFinancialId() + "\n"
                        + "Amount\t\t\t\t: " + formattedAmount + "\n"
                        + "Date\t\t\t\t\t\t: " + finance.getDateCreated() + "\n"
                        + "Description\t: " + finance.getDescription()
                )
                .setPositiveButton("OK", (dialog, which) -> {
                })
                .show();
    }
}
