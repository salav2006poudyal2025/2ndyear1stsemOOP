package workshop1202;
public class ArcheryCompetitor extends Competitor {
    private int arrowsHit;

    public ArcheryCompetitor(String name, int score, int arrowsHit) {
        super(name, score);
        this.arrowsHit = arrowsHit;
    }

    public int getArrowsHit() {
        return arrowsHit;
    }
}
