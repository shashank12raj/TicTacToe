public class TicTacToe {

    // Sample board
    static char[][] board = {
        {'-', '-', '-'},
        {'-', '-', '-'},
        {'-', '-', '-'}
    };

    public static void main(String[] args) {

        // Example test
        System.out.println(isValidMove(1, 1)); // true (inside + empty)
    }

    /**
     * Checks if the given row and column are within bounds
     * and if the selected cell is empty.
     * 
     * Input: row, col
     * Output: true if valid move, false otherwise
     */
    static boolean isValidMove(int row, int col) {

        // Check boundaries (0–2)
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }

        // Check if cell is empty
        if (board[row][col] != '-') {
            return false;
        }

        return true;
    }
}