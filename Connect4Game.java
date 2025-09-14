
public class Connect4Game {
    private char[][] board;
    private char currentPlayer;
    private boolean win;
    

    public Connect4Game() {
        board = new char [6][7];

        currentPlayer = 'R';

    }

    public char[][] getBoard() {
        return board;
    }

    public char getPlayer() {
        return currentPlayer;
    }

    public boolean isWin() {
        return win;
    }

    public void resetBoard() {
        board = new char [6][7];
    }

    public int getRow(int col) {
        return findEmptyRow(col);
    }

    public boolean handleMove(int column) {
        // Find the first empty row in the given column


        int row = findEmptyRow(column);

        // If an empty row was found, make the move
        if (row != -1) {
            board[row][column] = currentPlayer;



            // Check if the current player has won
            if (checkWin(row, column)) {
                resetBoard();
                System.out.println("Player " + currentPlayer + " wins!");
            }
            else {
                win = false;
                if (currentPlayer == 'R') {
                    currentPlayer = 'Y';
                }
                else {
                    currentPlayer = 'R';
                }
            }
            return true;
        }
        
        return false;
    }

    // Method to find the first empty row in a column
    private int findEmptyRow(int column) {
        for (int row = 5; row >= 0; row--) {
            if (board[row][column] == '\0') {

                return row;
            }
        }
        return -1;  // No empty row found
    }
    public boolean isDraw() {
        int counter = 0;
        for (int i = 0; i < 7; i++) {
            if (findEmptyRow(i) == -1) {
                counter++;
            }
        }
        if (counter == 6) {
            resetBoard();
            return true;
        }

        return false;
    }

    private boolean checkWin(int row, int column) {
        // Check horizontal, vertical, and diagonal lines for a win
        return checkLine(row, column, -1, 0) || checkLine(row, column, 1, 0)  // Horizontal
            || checkLine(row, column, 0, -1) || checkLine(row, column, 0, 1)  // Vertical
            || checkLine(row, column, -1, -1) || checkLine(row, column, 1, 1)  // Diagonal from bottom-left to top-right
            || checkLine(row, column, -1, 1) || checkLine(row, column, 1, -1);  // Diagonal from top-left to bottom-right
    }
    //could change to void and change the return true to 
    private boolean checkLine(int row, int column, int dRow, int dColumn) {
        int count = 0;
        for (int i = -3; i <= 3; i++) {
            int r = row + i * dRow;
            int c = column + i * dColumn;
            if (r >= 0 && r < 6 && c >= 0 && c < 7 && board[r][c] == currentPlayer) {
                count++;
                if (count == 4) {
                    win = true;
                    return true;
                }
            } else {
                count = 0;
            }
        }
        return false;
    }




}