package workshop1202;


public class ShootingCompetitor extends XXXCompetitor {
    public ShootingCompetitor(int competitorID, Name name, String level, String country) {
        super(competitorID, name, level, country);
    }

    @Override
    public double getOverallScore() {
        return 92.0;
    }

    public void shootingPosture() {
        System.out.println("Practicing stable shooting posture...");
    }
}