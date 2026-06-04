package workshop1202;

public class BeginnerCompetitor extends XXXCompetitor {
    public BeginnerCompetitor(int competitorID, Name name, String country) {
        super(competitorID, name, "Beginner", country);
    }

    @Override
    public double getOverallScore() {
        System.out.println("BeginnerCompetitor - Calculating overall score");
        return 0.0;
    }
}