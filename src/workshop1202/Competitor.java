package workshop1202;

public class Competitor {
    private String name;
    private int score;

    public Competitor(String name, int score) {
        this.name = name;
        this.score = score;
    }

    public int getOverallScore() {
        return score;
    }
}
