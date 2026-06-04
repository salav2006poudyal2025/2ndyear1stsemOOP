package workshop1215;

public class Main {
 public static void main(String[] args) {
     String[] names = {"SHIKHA", "HIMSHIKHA", "BASANTI"};
     
     // Create a Team object
     Team myTeam = new Team(names);
     myTeam.showTeam();

     // Set Team to null
     myTeam = null;

     // At this point, the Player objects are no longer accessible,
     // because they exist only inside the Team object.
     System.out.println("Team object set to null.");
     
     // Cannot access Player objects directly here
     // (e.g., no way to call showPlayer() on them)
 }
}

