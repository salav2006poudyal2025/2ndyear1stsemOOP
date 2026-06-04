package workshop1202;

public class EsportsCompetitor extends Competitor {
    private String gamePlayed;

    public EsportsCompetitor(String name, int score, String gamePlayed) {
        super(name, score);
        this.gamePlayed = gamePlayed;
    }

    public String getGamePlayed() {
        return gamePlayed;
    }
}
