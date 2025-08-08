package controller;

import model.Player;
import view.PlayerView;
import java.util.ArrayList;
import java.util.List;

public class PlayerController {
    private List<Player> players = new ArrayList<>();
    private PlayerView view = new PlayerView();

    public void addPlayer(Player player) {
        players.add(player);
    }

    public void updatePlayerStats(int id, int runs, int wickets) {
        for (Player p : players) {
            if (p.getId() == id) {
                p.setRuns(runs);
                p.setWickets(wickets);
                break;
            }
        }
    }

    public void showPlayer(int id) {
        for (Player p : players) {
            if (p.getId() == id) {
                view.displayPlayerDetails(p);
                return;
            }
        }
        System.out.println("Player not found!");
    }

    public void showTeam(String team) {
        List<Player> teamPlayers = new ArrayList<>();
        for (Player p : players) {
            if (p.getTeam().equalsIgnoreCase(team)) {
                teamPlayers.add(p);
            }
        }
        view.displayTeamRoster(team, teamPlayers);
    }

    // Bonus: Top scorer
    public void showTopScorer() {
        Player top = null;
        for (Player p : players) {
            if (top == null || p.getRuns() > top.getRuns()) {
                top = p;
            }
        }
        System.out.println("Top Scorer:");
        view.displayPlayerDetails(top);
    }

    // Bonus: Top wicket taker
    public void showTopWicketTaker() {
        Player top = null;
        for (Player p : players) {
            if (top == null || p.getWickets() > top.getWickets()) {
                top = p;
            }
        }
        System.out.println("Top Wicket-Taker:");
        view.displayPlayerDetails(top);
    }
}
