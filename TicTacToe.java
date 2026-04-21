public class TicTacToe {

    // 3x3 board
    static char[][] board = new char[3][3];

    public static void main(String[] args) {

        // Initialize board with '-'
        initializeBoard();

        // Place a sample move
        placeMove(0, 0, 'X');

        // Verify update
        System.out.println(board[0][0]); // should print X
    }

    // Initialize board (reuse from earlier UC)
    static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }

    /**
     * Places the given symbol at specified row and column.
     * Assumes the move is already validated.
     */
    static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }
}