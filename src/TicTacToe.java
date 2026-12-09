import java.util.Scanner;

public class TicTacToe {

    private static final int ROW = 3;
    private static final int COL = 3;
    private static String board[][] = new String[ROW][COL];

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        boolean playAgain = false;

        do {
            // 1. Clear board and set player to X
            clearBoard();
            int moveCnt = 0;
            String player = "X";
            boolean gameOver = false;

            while (!gameOver) {
                display();

                int rowMove = 0;
                int colMove = 0;
                do {
                    rowMove = SafeInput.getRangedInt(in, "Player" + player + ",enter row", 1, 3) - 1;
                    colMove = SafeInput.getRangedInt(in, "Player" + player + ",enter column", 1, 3) - 1;

                    if (!isValidMove(rowMove, colMove)) {
                        System.out.println("That space is already taken. Try again.");
                    }
                } while (!isValidMove(rowMove, colMove));

                board[rowMove][colMove] = player;
                moveCnt++;

                if (moveCnt >= 5 && isWin(player)) {
                    display();
                    System.out.println("Player" + player + "wins");
                    gameOver = true;
                } else if (moveCnt >= 7 && isTie()) {
                    display();
                    System.out.println("It's a tie");
                    gameOver = true;
                } else {
                    if (player.equals("X")) {
                        player = "O";
                    } else {
                        player = "X";
                    }
                }
            }
            playAgain = SafeInput.getYNConfirm(in, "would you like to play again?");

        } while (playAgain);
    }

    private static void clearBoard() {
        for (int row = 0; row < ROW; row++) {
            for (int col = 0; col < COL; col++) {
                board[row][col] = " ";
            }
        }
    }

    private static void display() {
        System.out.println();
        for (int row = 0; row < ROW; row++) {
            for (int col = 0; col < COL; col++) {
                System.out.print(" " + board[row][col] + " ");
                if (col < COL - 1) {
                    System.out.print("|");
                }
            }
            System.out.println();
            if (row < ROW - 1) {
                System.out.println("---+---+---");
            }
        }
        System.out.println();
    }

    private static boolean isValidMove(int row, int col) {
        return board[row][col].equals(" ");
    }

    private static boolean isWin(String player) {
        if (isColWin(player) || isRowWin(player) || isDiagnalWin(player)) {
            return true;
        }
        return false;
    }

    private static boolean isColWin(String player) {
        for (int col = 0; col < COL; col++) {
            if (board[0][col].equals(player) && board[1][col].equals(player) && board[2][col].equals(player)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isRowWin(String player) {
        for (int row = 0; row < ROW; row++) {
            if (board[row][0].equals(player) && board[row][1].equals(player) && board[row][2].equals(player)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isDiagnalWin(String player) {
        if (board[0][0].equals(player) && board[1][1].equals(player) && board[2][2].equals(player)) {
            return true;
        }
        if (board[0][2].equals(player) && board[1][1].equals(player) && board[2][0].equals(player)) {
            return true;
        }
        return false;
    }

    private static boolean isTie() {
        // Check of spaces open still
        boolean spacesLeft = false;
        for (int row = 0; row < ROW; row++) {
            for (int col = 0; col < COL; col++) {
                if (board[row][col].equals(" ")) {
                    spacesLeft = true;
                }
            }
        }
        if (!spacesLeft) {
            return true; // tie
        }

        for (int row = 0; row < ROW; row++) {
            boolean hasX = false;
            boolean hasO = false;
            for (int col = 0; col < COL; col++) {
                if (board[row][col].equals("X")) hasX = true;
                if (board[row][col].equals("O")) hasO = true;
            }
            if (!(hasX && hasO)) return false;
        }


        for (int col = 0; col < COL; col++) {
            boolean hasX = false;
            boolean hasO = false;
            for (int row = 0; row < ROW; row++) {
                if (board[row][col].equals("X")) hasX = true;
                if (board[row][col].equals("O")) hasO = true;
            }
            if (!(hasX && hasO)) return false;
        }


        boolean diag1X = board[0][0].equals("X") || board[1][1].equals("X") || board[2][2].equals("X");
        boolean diag1O = board[0][0].equals("O") || board[1][1].equals("O") || board[2][2].equals("O");
        if (!(diag1X && diag1O)) return false;


        boolean diag2X = board[0][2].equals("X") || board[1][1].equals("X") || board[2][0].equals("X");
        boolean diag2O = board[0][2].equals("O") || board[1][1].equals("O") || board[2][0].equals("O");
        if (!(diag2X && diag2O)) return false;

        return true;
    }
}