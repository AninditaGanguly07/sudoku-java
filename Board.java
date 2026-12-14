public class Board {
    private int[][] grid = new int[9][9];      // 0 means empty
    private boolean[][] fixed = new boolean[9][9]; // true = original puzzle cell

    public Board(int[][] puzzle) {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                grid[r][c] = puzzle[r][c];
                fixed[r][c] = puzzle[r][c] != 0;
            }
        }
    }
    public void print() {
    System.out.println("    1 2 3   4 5 6   7 8 9");
    System.out.println("  +-------+-------+-------+");
    for (int r = 0; r < 9; r++) {
        System.out.print((r + 1) + " | ");
        for (int c = 0; c < 9; c++) {
            System.out.print(grid[r][c] == 0 ? ". " : grid[r][c] + " ");
            if (c % 3 == 2) System.out.print("| ");
        }
        System.out.println();
        if (r % 3 == 2) System.out.println("  +-------+-------+-------+");
    }
    }  
    public boolean isValidMove(int row, int col, int num) {
        // check the row and the column together
        for (int i = 0; i < 9; i++) {
            if (grid[row][i] == num) return false;
            if (grid[i][col] == num) return false;
        }
        // check the 3x3 box
        int boxRow = row - row % 3;
        int boxCol = col - col % 3;
        for (int r = boxRow; r < boxRow + 3; r++) {
            for (int c = boxCol; c < boxCol + 3; c++) {
                if (grid[r][c] == num) return false;
            }
        }
        return true;
    } 
    public String setCell(int row, int col, int num) {
        if (row < 0 || row > 8 || col < 0 || col > 8) return "Row and column must be 1-9.";
        if (num < 0 || num > 9) return "Value must be 0-9 (0 clears the cell).";
        if (fixed[row][col]) return "That cell is part of the puzzle and can't be changed.";

        int old = grid[row][col];
        grid[row][col] = 0;               // clear first so the cell doesn't block itself
        if (num != 0 && !isValidMove(row, col, num)) {
            grid[row][col] = old;         // put the old value back
            return "Invalid move: " + num + " already appears in that row, column or box.";
        }
        grid[row][col] = num;
        return null;                      // null means success
    }
    public boolean isComplete() {
        for (int r = 0; r < 9; r++)
            for (int c = 0; c < 9; c++)
                if (grid[r][c] == 0) return false;
        return true;
    }
}
    