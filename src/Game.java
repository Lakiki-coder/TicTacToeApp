import java.util.Scanner;

public class Game {

    private MyConstant[][] board;

    private TicTacToc player1;
    private TicTacToc player2;

    private TicTacToc currentPlayer;

    private Scanner input;

    public Game() {
        board = new MyConstant[3][3];
        input = new Scanner(System.in);
        initializeBoard();

        System.out.print("Enter name for Player 1 (X): ");
        String name1 = input.nextLine();
        player1 = new TicTacToc(name1, MyConstant.X);

        System.out.print("Enter name for Player 2 (O): ");
        String name2 = input.nextLine();
        player2 = new TicTacToc(name2, MyConstant.O);

        currentPlayer = player1;
    }

    private void initializeBoard() {
        for (int count = 0; count < 3; count++) {
            for (int counter = 0; counter < 3; counter++) {
                board[count][counter] = MyConstant.EMPTY;
            }
        }
    }

    private void displayBoard() {
        System.out.println("\nCurrent board:");
        for (int count = 0; count < 3; count++) {
            for (int counter = 0; counter < 3; counter++) {
                System.out.print(" " + board[count][counter]);
                if (counter < 2) System.out.print(" |");
            }
            System.out.println();
            if (count < 2) System.out.println("-----------");
        }
    }

    private void makeMove() {
        int row, col;

        while (true) {
            System.out.print(currentPlayer.getName() + ", enter your move (row [1-3] and column [1-3]): ");
            row = input.nextInt() - 1;
            col = input.nextInt() - 1;

            if (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == MyConstant.EMPTY) {
                board[row][col] = currentPlayer.getMark();
                break;
            } else {
                System.out.println("Invalid move! Try again.");
            }
        }
    }

    private boolean checkWinner() {
        MyConstant cons = currentPlayer.getMark();

        for (int count = 0; count < 3; count++) {
            if ((board[count][0] == cons && board[count][1] == cons && board[count][2] == cons) ||
                    (board[0][count] == cons && board[1][count] == cons && board[2][count] == cons)) {
                return true;
            }
        }
        if ((board[0][0] == cons && board[1][1] == cons && board[2][2] == cons) ||
                (board[0][2] == cons && board[1][1] == cons && board[2][0] == cons)) {
            return true;
        }
        return false;
    }

    private boolean isBoardFull() {
        for (int count = 0; count < 3; count++) {
            for (int counter = 0; counter < 3; counter++) {
                if (board[count][counter] == MyConstant.EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }

    private void switchPlayer() {
        if (currentPlayer == player1)
            currentPlayer = player2;
        else
            currentPlayer = player1;
    }

    public void start() {
        boolean playAgain = true;

        while (playAgain) {
            initializeBoard();
            currentPlayer = player1;
            boolean gameEnded = false;

            while (!gameEnded) {
                displayBoard();
                makeMove();

                if (checkWinner()) {
                    displayBoard();
                    System.out.println("\n " + currentPlayer.getName() + " wins! ");
                    gameEnded = true;
                } else if (isBoardFull()) {
                    displayBoard();
                    System.out.println("\nIt's a draw!");
                    gameEnded = true;
                } else {
                    switchPlayer();
                }
            }

            System.out.print("\nDo you want to play again? (yes/no): ");
            input.nextLine();
            String answer = input.nextLine();
            playAgain = answer.equalsIgnoreCase("yes");
        }

        System.out.println("Thanks for playing!");
        input.close();
    }

}

















































//public class Game {
//    private String name;
//    String choice;
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public void setChoice(String choice) {
//        this.choice  = choice;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public String getChoice() {
//        return choice;
//    }
//    public String toString() {
//        return "" + choice;
//    }
//}
