package workshop1202;

public class AdvancedCompetitor extends XXXCompetitor {
    public AdvancedCompetitor(int competitorID, Name name, String country) {
        super(competitorID, name, "Advanced", country);
    }

    @Override
    public double getOverallScore() {
        System.out.println("AdvancedCompetitor - Calculating overall score");
        return 0.0;
    }

    public void extraTraining() {
        System.out.println("Advanced competitor doing extra training!");
    }
}