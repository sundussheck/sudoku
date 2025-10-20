// sundus sheck
// cs 143
//sudoku board
//
// what this program does is it defines a sudokuboard class that reads a Sudoku puzzle from a .sdk file,
// stores it in a 2D int array, and prints it nicely with empty cells shown as dots
//
// pre: input file path is a valid .sdk file with exactly 9 lines and 9 characters per line (digits 1-9 or '.')
// post: board field initialized with numbers (1-9) or 0 for empty cells; toString returns formatted board string

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

//the board
public class SudokuBoard {
     private int[][] board;  

    /**
     * constructor that reads a Sudoku board from a .sdk file
     * pre: filePath is path to a valid .sdk Sudoku file with 9 rows and 9 chars per row
     * post : board array is filled with values, '. ' converted to 0 for empty cells
     */
    public SudokuBoard(String filePath) throws FileNotFoundException {
          board = new int[9][9];
         Scanner fileScanner = new Scanner(new File(filePath));

        for (int row = 0; row < 9; row++) {
            String line = fileScanner.nextLine();
            for (int col = 0; col < 9; col++) {
                char ch = line.charAt(col);
                if (ch == '.') {
                    //uses 0 to show empty cell
                    board[row][col] = 0;  
                } else {
                    board[row][col] = ch - '0'; 
                }
            }
         }
         fileScanner.close();
    }

    /**
     * returns a nicely formatted string representation of the sudoku board
      * pre: board array is initialized
     * post: returns string with rows, columns, and 3x3 grid lines; empty cells shown as '.'
     */
    public String toString() {
         StringBuilder sb = new StringBuilder();
         for (int row = 0; row < 9; row++) {
            if (row % 3 == 0) {
                sb.append("+-------+-------+-------+\n");
             }
            for (int col = 0; col < 9; col++) {
                  if (col % 3 == 0) {
                    sb.append("| ");
                }
                 if (board[row][col] == 0) {
                    sb.append(". ");
                } else {
                     sb.append(board[row][col] + " ");
                }
            }
             sb.append("|\n");
         }
        sb.append("+-------+-------+-------+\n");
        return sb.toString();
     }
} 