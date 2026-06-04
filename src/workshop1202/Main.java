package workshop1202;

public class Main {
    public static void main(String[] args) {

        // Create an ArcheryCompetitor object
        ArcheryCompetitor archer = new ArcheryCompetitor("Robin", 88, 27);

        //  Upcasting (ArcheryCompetitor → Competitor)
        Competitor c = archer;

        try {
            // ❌ Wrong downcast attempt
            // Competitor reference actually refers to an ArcheryCompetitor
            EsportsCompetitor e = (EsportsCompetitor) c;

            // This line will never execute due to exception
            System.out.println(e.getGamePlayed());

        } catch (ClassCastException ex) {
            System.out.println("ClassCastException caught!");
            System.out.println("You cannot cast an ArcheryCompetitor to EsportsCompetitor.");
        }
    }
}
