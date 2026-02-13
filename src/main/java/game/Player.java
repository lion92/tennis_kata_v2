package game;

public class Player {
    private int score;
    private final String name;

    public Player( String name, int score) {
        this.name = name;
        this.score = score;
    }

    public int getScore() {
        return score;
    }
}
