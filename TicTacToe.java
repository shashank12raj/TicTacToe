import java.util.Random;
import java.util.Scanner;

public class TicTacToe {

    static char[][] board = new char[3][3];
    static boolean isHumanTurn = true;
    static boolean gameOver = false;

    static char humanSymbol = 'X';
    static char computerSymbol = 'O';

    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();

    public static void main(String[] args) {

        initializeBoard();
        printBoard();

        while (!gameOver) {

            if (isHumanTurn) {
                System.out.println("Your turn (Enter 1-9):");
                humanMove();
            } else {
                System.out.println("Computer's turn:");
                computerMove();
            }

            printBoard();

            // Check game state
            if (checkWin()) {
                System.out.println((isHumanTurn ? "You win! 🎉" : "Computer wins! 🤖"));
                gameOver = true;
            } else if (checkDraw()) {
                System.out.println("It's a draw!");
                gameOver = true;
            } else {
                isHumanTurn = !isHumanTurn; // switch turn
            }
        }
    }

    // ---------------- UC1 ----------------
    static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }

    static void printBoard() {
        System.out.println("Board:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    // ---------------- UC3 + UC4 + UC5 + UC6 ----------------
    static void humanMove() {
        while (true) {
            int slot = scanner.nextInt();

            int row = getRowFromSlot(slot);
            int col = getColFromSlot(slot);

            if (isValidMove(row, col)) {
                placeMove(row, col, humanSymbol);
                break;
            } else {
                System.out.println("Invalid move. Try again:");
            }
        }
    }

    // ---------------- UC7 ----------------
    static void computerMove() {
        while (true) {
            int slot = random.nextInt(9) + 1;

            int row = getRowFromSlot(slot);
            int col = getColFromSlot(slot);

            if (isValidMove(row, col)) {
                placeMove(row, col, computerSymbol);
                System.out.println("Computer chose: " + slot);
                break;
            }
        }
    }

    // ---------------- UC4 ----------------
    static int getRowFromSlot(int slot) {
        return (slot - 1) / 3;
    }

    static int getColFromSlot(int slot) {
        return (slot - 1) % 3;
    }

    // ---------------- UC5 ----------------
    static boolean isValidMove(int row, int col) {
        return row >= 0 && row < 3 &&
               col >= 0 && col < 3 &&
               board[row][col] == '-';
    }

    // ---------------- UC6 ----------------
    static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    // ---------------- Win & Draw Logic ----------------
    static boolean checkWin() {

        // Rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != '-' &&
                board[i][0] == board[i][1] &&
                board[i][1] == board[i][2]) {
                return true;
            }
        }

        // Columns
        for (int j = 0; j < 3; j++) {
            if (board[0][j] != '-' &&
                board[0][j] == board[1][j] &&
                board[1][j] == board[2][j]) {
                return true;
            }
        }

        // Diagonals
        if (board[0][0] != '-' &&
            board[0][0] == board[1][1] &&
            board[1][1] == board[2][2]) return true;

        if (board[0][2] != '-' &&
            board[0][2] == board[1][1] &&
            board[1][1] == board[2][0]) return true;

        return false;
    }

    static boolean checkDraw() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == '-') {
                    return false;
                }
            }
        }
        return true;
    }
}