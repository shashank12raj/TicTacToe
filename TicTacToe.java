public class TicTacToe {

    // 2D array to represent the board
    static char[][] board = new char[3][3];

    public static void main(String[] args) {
        initializeBoard();   // Step 1: Initialize
        printBoard();        // Step 2: Display
    }

    // Initialize all cells with '-'
    static void initializeBoard() {
        for (int i = 0; i < 3; i++) {          // rows
            for (int j = 0; j < 3; j++) {      // columns
                board[i][j] = '-';
            }
        }
    }

    // Print the board in a readable format
    static void printBoard() {
        System.out.println("Tic-Tac-Toe Board:");
        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println(); // move to next row
        }
    }
}