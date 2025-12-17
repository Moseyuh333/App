package com.example.engapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ScenarioDialogueAdapter extends RecyclerView.Adapter<ScenarioDialogueAdapter.ViewHolder> {

    private Context context;
    private List<Scenario.Dialogue> dialogues;

    public ScenarioDialogueAdapter(Context context, List<Scenario.Dialogue> dialogues) {
        this.context = context;
        this.dialogues = dialogues;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_scenario_dialogue, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Scenario.Dialogue dialogue = dialogues.get(position);

        holder.tvRole.setText(dialogue.getRole());
        holder.tvSpeech.setText(dialogue.getSpeech());

        // Color code by role type
        int roleColor;
        if (dialogue.getRole().contains("Developer") || dialogue.getRole().contains("Engineer")) {
            roleColor = context.getResources().getColor(R.color.role_developer);
        } else if (dialogue.getRole().contains("QA") || dialogue.getRole().contains("Tester")) {
            roleColor = context.getResources().getColor(R.color.role_qa);
        } else if (dialogue.getRole().contains("PM") || dialogue.getRole().contains("Manager")) {
            roleColor = context.getResources().getColor(R.color.role_pm);
        } else {
            roleColor = context.getResources().getColor(R.color.role_other);
        }

        holder.tvRole.setTextColor(roleColor);
    }

    @Override
    public int getItemCount() {
        return dialogues.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvRole, tvSpeech;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvRole = itemView.findViewById(R.id.tvRole);
            tvSpeech = itemView.findViewById(R.id.tvSpeech);
        }
    }
}

