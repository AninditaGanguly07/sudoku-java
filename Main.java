import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int[][] puzzle = {
            {5,3,0,0,7,0,0,0,0},
            {6,0,0,1,9,5,0,0,0},
            {0,9,8,0,0,0,0,6,0},
            {8,0,0,0,6,0,0,0,3},
            {4,0,0,8,0,3,0,0,1},
            {7,0,0,0,2,0,0,0,6},
            {0,6,0,0,0,0,2,8,0},
            {0,0,0,4,1,9,0,0,5},
            {0,0,0,0,8,0,0,7,9}
        };
        Board board = new Board(puzzle);
        Scanner sc = new Scanner(System.in);

        System.out.println("SUDOKU: enter  row col value  (value 0 clears a cell, q quits)");
        while (true) {
            board.print();
            if (board.isComplete()) {
                System.out.println("Congratulations, you solved it!");
                break;
            }
            System.out.print("Your move: ");
            String first = sc.next();
            if (first.equalsIgnoreCase("q")) break;
            try {
                int row = Integer.parseInt(first);
                int col = sc.nextInt();
                int val = sc.nextInt();
                String msg = board.setCell(row - 1, col - 1, val);
                if (msg != null) System.out.println(msg);
            } catch (NumberFormatException | InputMismatchException e) {
                System.out.println("Invalid input. Example: 1 3 4");
                sc.nextLine();   // discard the bad line
            }
        }
        sc.close();
    }
}