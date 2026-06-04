package workshop1202;
public class XXXCompetitor {
    private Name name;
    private int competitorID;
    private String level;
    private String country;

    public XXXCompetitor(int competitorID, Name name, String level, String country) {
        setCompetitorID(competitorID);
        this.name = name;
        setLevel(level);
        this.country = country;
    }

    public Name getName() {
        return name;
    }

    public void setName(Name name) {
        this.name = name;
    }

    public int getCompetitorID() {
        return competitorID;
    }

    public void setCompetitorID(int competitorID) {
        if (competitorID < 0) {
            System.out.println("ID cannot be negative");
        } else {
            this.competitorID = competitorID;
        }
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        if (level.equals("Beginner") || level.equals("Advanced") || level.equals("Intermediate")) {
            this.level = level;
        } else {
            System.out.println("Invalid level: " + level);
        }
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getOverallScore() {
        System.out.println("XXXCompetitor - Calculating overall score");
        return 0.0;
    }

    public double getOverallScore(double a, double b) {
        return (a + b) / 2.0;
    }

    public double getOverallScore(int a1, int a2, int w1, int w2) {
        return (w1 * a1 + w2 * a2) / (double)(w1 + w2);
    }

    @Override
    public String toString() {
        return "ID: " + competitorID + ", Name: " + name + ", Level: " + level + ", Country: " + country;
    }
}
