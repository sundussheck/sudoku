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
public class MySudokuBoard {
     private int[][] board;  

    /**
     * constructor that reads a Sudoku board from a .sdk file
     * pre: filePath is path to a valid .sdk Sudoku file with 9 rows and 9 chars per row
     * post : board array is filled with values, '. ' converted to 0 for empty cells
     */
    public MySudokuBoard(String filePath) throws FileNotFoundException {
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


    /**
     * this checks if the sudoku board follows the rules of sudoku
     * pre: board array contains only digits 0–9
     * post: returns true if all data valid, rows/columns/3x3 squares have no duplicates
     */
    public boolean isValid() {
         return validData() && validRows() && validCols() && validMiniSquares();
    }

    /**
     * this checks if the sudoku puzzle is completely solved
     * pre: board array is initialized
     * post: returns true if no empty cells and board follows all sudoku rules
     */
    public boolean isSolved() {
        if (!isValid()) {
             return false;
        }

        java.util.Map<Integer, Integer> count = new java.util.HashMap<>();
        for (int i = 1; i <= 9; i++) {
             count.put(i, 0);
        }

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                int val = board[r][c];
                 if (val == 0) {
                    return false;
                }
                count.put(val, count.get(val) + 1);
            }
         }

        for (int i = 1; i <= 9; i++) {
            if (count.get(i) != 9) {
                return false;
            }
        }
        return true;
    }

    /**
     * this checks that all cells only contain numbers 0–9
     * pre: board array is initialized
     * post: returns true if all data valid, false if any invalid number
     */
    private boolean validData() {
        for (int[] row : board) {
            for (int val : row) {
                if (val < 0 || val > 9) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * this checks each row for duplicates (ignores zeros)
     * pre: board array is initialized
     * post: returns true if no row contains duplicate 1–9 values
     */
     private boolean validRows() {
        for (int r = 0; r < 9; r++) {
            java.util.Set<Integer> seen = new java.util.HashSet<>();
             for (int c = 0; c < 9; c++) {
                 int val = board[r][c];
                if (val != 0 && !seen.add(val)) {
                    return false;
                }
            }
         }
        return true;
    }

    /**
     * this checks each column for duplicates (ignores zeros)
     * pre: board array is initialized
     * post: returns true if no column contains duplicate 1–9 values
     */
    private boolean validCols() {
        for (int c = 0; c < 9; c++) {
            java.util.Set<Integer> seen = new java.util.HashSet<>();
             for (int r = 0; r < 9; r++) {
                int val = board[r][c];
                if (val != 0 && !seen.add(val)) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * this checks each 3x3 mini-square for duplicates (ignores zeros)
     * pre: board array is initialized
     * post: returns true if all mini-squares have unique 1–9 values
     */
    private boolean validMiniSquares() {
        for (int spot = 1; spot <= 9; spot++) {
             int[][] mini = miniSquare(spot);
             java.util.Set<Integer> seen = new java.util.HashSet<>();
            for (int r = 0; r < 3; r++) {
                 for (int c = 0; c < 3; c++) {
                    int val = mini[r][c];
                    if (val != 0 && !seen.add(val)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /**
     * will returns a 3x3 mini-square from the main board
     * pre: spot is between 1–9
     * post: returns 3x3 int array representing that minisquare
     */
    private int[][] miniSquare(int spot) {
        int[][] mini = new int[3][3];
         for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                 mini[r][c] = board[(spot - 1) / 3 * 3 + r][(spot - 1) % 3 * 3 + c];
            }
         }
        return mini;
   }
}
 