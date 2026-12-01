
package com.example.task1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class PlayerAdapter extends RecyclerView.Adapter<PlayerAdapter.PlayerViewHolder> {

    private List<Player> players = new ArrayList<>();
    private List<team> teams = new ArrayList<>();

    public PlayerAdapter() {
    }

    public void setPlayers(List<Player> players) {
        this.players = players != null ? players : new ArrayList<>();
        notifyDataSetChanged();
    }

    public void setTeams(List<team> teams) {
        this.teams = teams != null ? teams : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public PlayerViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_player, parent, false);

        return new PlayerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull PlayerViewHolder holder, int position) {

        Player player = players.get(position);


        holder.playerName.setText(player.getName());
        holder.playerShirtNo.setText(
                "Shirt Number: " + player.getShirtNO()
        );

        String teamName = "Unknown Team";

        for (team currentTeam : teams) {
            if (currentTeam.getId() == player.getTeamId()) {
                teamName = currentTeam.getName();
                break;
            }
        }

        holder.playerTeam.setText("Team: " + teamName);

        if (player.getPhoto() != null) {
            holder.playerImage.setImageBitmap(player.getPhoto());
        } else {
            holder.playerImage.setImageResource(android.R.drawable.ic_menu_gallery);
        }
    }

    @Override
    public int getItemCount() {
        return players.size();
    }

    static class PlayerViewHolder extends RecyclerView.ViewHolder {

        ImageView playerImage;
        TextView playerName;
        TextView playerShirtNo;
        TextView playerTeam;

        public PlayerViewHolder(@NonNull View itemView) {
            super(itemView);

            playerImage = itemView.findViewById(R.id.playerImage);
            playerName = itemView.findViewById(R.id.playerName);
            playerShirtNo = itemView.findViewById(R.id.playerShirtNo);
            playerTeam = itemView.findViewById(R.id.playerTeam);
        }
    }
}
