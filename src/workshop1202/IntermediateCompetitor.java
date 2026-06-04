package workshop1202;

public class IntermediateCompetitor extends XXXCompetitor {
    public IntermediateCompetitor(int competitorID, Name name, String country) {
        super(competitorID, name, "Intermediate", country);
    }

    @Override
    public double getOverallScore() {
        System.out.println("IntermediateCompetitor - Calculating overall score");
        return 0.0;
    }
}