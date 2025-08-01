package jd.ac.astra.polytechnic.prg6_project_misavings_kel01.Goals;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

import jd.ac.astra.polytechnic.prg6_project_misavings_kel01.R;
import model.Goal;

public class GoalAdapter extends ArrayAdapter<Goal> {
    private Context context;
    private List<Goal> goals;

    public GoalAdapter(Context context, List<Goal> goals) {
        super(context, R.layout.goal_list, goals);
        this.context = context;
        this.goals = goals;
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.goal_list, parent, false);
        }

        Goal goal = goals.get(position);

        TextView goalName = convertView.findViewById(R.id.goalName);
        TextView targetAmount = convertView.findViewById(R.id.target_amount);
        TextView savedAlready = convertView.findViewById(R.id.savedAlready);
        Button tambahGoal = convertView.findViewById(R.id.btn_tambahGoal);

        goalName.setText(goal.getGoalName());
        targetAmount.setText(formatRupiah(goal.getTargetAmount()));

        if (goal.getStatus() == 0) {
            tambahGoal.setVisibility(View.GONE);
            savedAlready.setText("Selesai");
            savedAlready.setTextColor(ContextCompat.getColor(context, R.color.teal_700));
        } else {
            tambahGoal.setVisibility(View.VISIBLE);
            savedAlready.setText(formatRupiah(goal.getSavedAlready()));
        }

        tambahGoal.setOnClickListener(v -> {
            Intent intent = new Intent(context, EditGoals.class);
            intent.putExtra("GOAL_ID", goal.getGoalId());
            context.startActivity(intent);
        });

        return convertView;

    }

    private String formatRupiah(double amount) {
        NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));
        return format.format(amount);
    }
}
