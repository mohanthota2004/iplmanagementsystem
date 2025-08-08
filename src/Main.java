import controller.PlayerController;
import model.Player;

public class Main {
    public static void main(String[] args) {
        PlayerController controller = new PlayerController();

        controller.addPlayer(new Player(1, "Virat Kohli", "RCB", "Batsman", 973, 0));
        controller.addPlayer(new Player(2, "AB de Villiers", "RCB", "Batsman", 687, 0));
        controller.addPlayer(new Player(3, "Yuzvendra Chahal", "RCB", "Bowler", 45, 21));
        controller.addPlayer(new Player(4, "MS Dhoni", "CSK", "Wicket-Keeper", 455, 0));

        controller.showTeam("RCB");
        controller.showPlayer(1);
        controller.showTopScorer();
        controller.showTopWicketTaker();

        controller.updatePlayerStats(1, 980, 1);
        controller.showPlayer(1);
    }
}
