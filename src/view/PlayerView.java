package view;

import model.Player;
import java.util.List;

public class PlayerView {

    public void displayPlayerDetails(Player player) {
        System.out.println("Player ID: " + player.getId());
        System.out.println("Name: " + player.getName());
        System.out.println("Team: " + player.getTeam());
        System.out.println("Role: " + player.getRole());
        System.out.println("Runs: " + player.getRuns());
        System.out.println("Wickets: " + player.getWickets());
        System.out.println("--------------------------");
    }

    public void displayTeamRoster(String team, List<Player> players) {
        System.out.println("Team: " + team);
        for (Player p : players) {
            System.out.println(p.getName() + " - " + p.getRole());
        }
        System.out.println("--------------------------");
    }
}
