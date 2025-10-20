// sundus
// cs 143
// sudoku board test
//
// what this program tests is the sudoku board class by loading a puzzle from a file and then printing it.
//
// pre: "data1.sdk" file exists in same directory with sudoku data
// post: loads the board and prints its string representation to the console

public class PlaySudoku {
    public static void main(String[] args) {
        try {
            SudokuBoard board = new SudokuBoard("data1.sdk");
            System.out.println(board);
        } catch (Exception e) {
            System.out.println("there is an error reading the sudoku file: " + e.getMessage());
            
        }
    }
}

/* OUTPUT;
 +-------+-------+-------+
 | 2 . . | 1 . 5 | . . 3 |
 | . 5 4 | . . . | 7 1 . |
 | . 1 . | 2 . 3 | . 8 . |
 +-------+-------+-------+
 | 6 . 2 | 8 . 7 | 3 . 4 |
 | . . . | . . . | . . . |
 | 1 . 5 | 3 . 9 | 8 . 6 |
 +-------+-------+-------+
 | . 2 . | 7 . 1 | . 6 . |
 | . 8 1 | . . . | 2 4 . |
 | 7 . . | 4 . 2 | . . 1 |
 +-------+-------+-------+
 
 
  ----jGRASP: Operation complete.
 
  ----jGRASP exec: java PlaySudoku
 +-------+-------+-------+
 | 2 . . | 1 . 5 | . . 3 |
 | . 5 4 | . . . | 7 1 . |
 | . 1 . | 2 . 3 | . 8 . |
 +-------+-------+-------+
 | 6 . 2 | 8 . 7 | 3 . 4 |
 | . . . | . . . | . . . |
 | 1 . 5 | 3 . 9 | 8 . 6 |
 +-------+-------+-------+
 | . 2 . | 7 . 1 | . 6 . |
 | . 8 1 | . . . | 2 4 . |
 | 7 . . | 4 . 2 | . . 1 |
 +-------+-------+-------+
 

*/
