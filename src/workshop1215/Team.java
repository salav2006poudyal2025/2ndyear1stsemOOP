package workshop1215;

public class Team {
 private Player[] players;

 // Constructor creates all Player objects internally
 public Team(String[] playerNames) {
     players = new Player[playerNames.length];
     for (int i = 0; i < playerNames.length; i++) {
         players[i] = new Player(playerNames[i]);
     }
 }

 public void showTeam() {
     System.out.println("Team Players:");
     for (Player p : players) {
         p.showPlayer();
     }
 }
}

