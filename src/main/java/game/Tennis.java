package game;

public class Tennis {
    private Player player1;
    private Player player2;

    public Tennis(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
    }

    public Player getPlayer1() {
        return player1;
    }

    public Player getPlayer2() {
        return player2;
    }

    public String getScore() {
        String score = "";
        if (player1.getScore() == player2.getScore() && player1.getScore() <= 30)
            score = mapScore(player1.getScore()) + "-All";

        else if (player1.getScore() == player2.getScore() && player1.getScore() >= 40)
            score = "Deuce";

        else if (player1.getScore() == 0 && player2.getScore() != 0 && player2.getScore() <= 40)
            score = "Love-" + mapScore(player2.getScore());

        else if (player2.getScore() == 0 && player1.getScore() != 0 && player1.getScore() <= 40) {
            score = mapScore(player1.getScore()) + "-Love";
        }
        else if (player1.getScore() != 0 && player2.getScore() != 0
                && player1.getScore() != player2.getScore()
                && player1.getScore() <= 40
                && player2.getScore() <= 40)
            score = mapScore(player1.getScore()) + "-" + mapScore(player2.getScore());

        else if (player1.getScore() > 40 || player2.getScore() > 40) {
            int minusResult = player1.getScore() - player2.getScore();
            if (minusResult == 1) score = "Advantage Player1";
            else if (minusResult == -1) score = "Advantage Player2";
            else if (minusResult == 0) score = "Deuce";
            else if (minusResult >= 2) score = "Player1 wins";
            else score = "Player2 wins";
        }

        return score;
    }

    private String mapScore(int score) {
        switch (score) {
            case 0:
                return "Love";
            case 15:
                return "Fifteen";
            case 30:
                return "Thirty";
            case 40:
                return "Forty";
            default:
                return "";
        }
    }

}
