import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

    public class ViewBoardTesting {

        private TicTacToc player1;
        private TicTacToc player2;
        private Game game;

        @BeforeEach
        public void setUp() {
            player1 = new TicTacToc("Alice", MyConstant.X);
            player2 = new TicTacToc("Bob", MyConstant.O);

            game = new Game();
        }

        @Test
        public void testPlayerName() {
            assertEquals("Malik", player1.getName(), "Player 1 name should be Malik");
            assertEquals("Rahman", player2.getName(), "Player 2 name should be Rahman");
        }

//        @Test
//        public void testPlayerMark() {
//            assertEquals(MyConstant.X, player1.getMark(), "Player 1 should use X");
//            assertEquals(MyConstant.O, player2.getMark(), "Player 2 should use O");
//        }
//
//        @Test
//        public void testPlayerToString() {
//            String expected = "Player: Alice (X)";
//            assertEquals(expected, player1.toString(), "toString output is incorrect");
//        }
//
//        @Test
//        public void testBoardInitialization() {
//            Game newGame = new Game();
//
//            assertNotNull(newGame, "Game object should be created successfully");
//        }



}




































    //    @Test
//    public void TestPlayerChoice(){
//    TicTacToc tok = new TicTacToc();
//    tok.setChoices();
//    tok.setListSelect()[0].setChoice("X");
//        System.out.println(tok.getChoice());
//    }
//}