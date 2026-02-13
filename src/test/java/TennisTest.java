import game.Player;
import game.Tennis;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class TennisTest {

    @Test
    void should_return_Love_All_when_score_player1_player2_are_0_0() {
        Tennis tennis = new Tennis(new Player("Player1", 0), new Player("Player2",0));
        Assertions.assertEquals("Love-All", tennis.getScore());
    }

    @ParameterizedTest
    @CsvSource(value = {"0:Love-All", "15:Fifteen-All", "30:Thirty-All", "40:Deuce"}, delimiter = ':')
    void should_return_scoreExpected_when_there_are_equality_score(String input, String expected) {
    Tennis tennis = new Tennis(new Player("Player1", Integer.parseInt(input)), new Player("Player2", Integer.parseInt(input)));
        Assertions.assertEquals(expected, tennis.getScore());
    }

    @ParameterizedTest
    @CsvSource(value = {"0-15:Love-Fifteen", "0-30:Love-Thirty", "0-40:Love-Forty", "15-0:Fifteen-Love", "30-0:Thirty-Love", "40-0:Forty-Love"}, delimiter = ':')
    void should_return_scoreExpected_with_Love_when_there_are_input_score(String input, String expected) {

        String inputScorePlayer1 = input.split("-")[0];
        String inputScorePlayer2 = input.split("-")[1];
        Player player1 = new Player("Player1", Integer.parseInt(inputScorePlayer1));
        Player player2 = new Player("Player2", Integer.parseInt(inputScorePlayer2));

        Tennis tennis = new Tennis(player1, player2);
        Assertions.assertEquals(expected, tennis.getScore());
    }

    @ParameterizedTest
    @CsvSource(value = {"15-15:Fifteen-All", "15-30:Fifteen-Thirty", "15-40:Fifteen-Forty", "15-15:Fifteen-All", "30-15:Thirty-Fifteen", "40-15:Forty-Fifteen"}, delimiter = ':')
    void should_return_scoreExpected_with_Fifteen_when_there_are_input_score(String input, String expected) {

        String inputScorePlayer1 = input.split("-")[0];
        String inputScorePlayer2 = input.split("-")[1];
        Player player1 = new Player("Player1", Integer.parseInt(inputScorePlayer1));
        Player player2 = new Player("Player2", Integer.parseInt(inputScorePlayer2));

        Tennis tennis = new Tennis(player1, player2);
        Assertions.assertEquals(expected, tennis.getScore());
    }

    @ParameterizedTest
    @CsvSource(value = {"30-30:Thirty-All", "15-30:Fifteen-Thirty", "30-40:Thirty-Forty", "30-30:Thirty-All", "30-15:Thirty-Fifteen", "40-30:Forty-Thirty"}, delimiter = ':')
    void should_return_scoreExpected_with_Thirty_when_there_are_input_score(String input, String expected) {

        String inputScorePlayer1 = input.split("-")[0];
        String inputScorePlayer2 = input.split("-")[1];
        Player player1 = new Player("Player1", Integer.parseInt(inputScorePlayer1));
        Player player2 = new Player("Player2", Integer.parseInt(inputScorePlayer2));

        Tennis tennis = new Tennis(player1, player2);
        Assertions.assertEquals(expected, tennis.getScore());
    }

    @ParameterizedTest
    @CsvSource(value = {"40-40:Deuce", "40-41:Advantage Player2", "41-40:Advantage Player1", "41-41:Deuce","42-40:Player1 wins","40-42:Player2 wins"}, delimiter = ':')
    void should_return_scoreExpected_with_40_and_advantage_when_there_are_input_score(String input, String expected) {

        String inputScorePlayer1 = input.split("-")[0];
        String inputScorePlayer2 = input.split("-")[1];
        Player player1 = new Player("Player1", Integer.parseInt(inputScorePlayer1));
        Player player2 = new Player("Player2", Integer.parseInt(inputScorePlayer2));

        Tennis tennis = new Tennis(player1, player2);
        Assertions.assertEquals(expected, tennis.getScore());
    }

}
