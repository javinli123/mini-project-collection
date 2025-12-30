public class SudokuGenerator {
  public static int[][] grid;

  public static void main(String[] args) {
    create();
    print();
  }

  public static int random(int[] arr) { // Returns random number in array
    if (arr.length == 0) {
      return 0;
    }
    return arr[(int)(Math.random()*arr.length)];
  }

  public static int[] remove(int[] arr, int num) { // Removes number from array
    String str = ""; 
    for (int x: arr) {
      if (x != num) {
        str += x;
      }
    }
    arr = new int[str.length()]; 
    for (int i = 0; i < str.length(); i++) {
      arr[i] = Integer.parseInt(str.substring(i, i+1));
    }
    return arr;
  }

  public static boolean inArray(int[] arr, int num) { // Checks if number is in array
    if (num == 0) {
      return true;
    }
    for (int x: arr) {
      if (x == num) {
        return true;
      }
    }
    return false;
  }

  public static void create() { // Creates board
    grid = new int[9][9];
    for (int i = 0; i < 9; i++) {
      for (int j = 0; j < 9; j++) {
        if (grid[i][j] == 0) {
          int[] range = {1, 2, 3, 4, 5, 6, 7, 8, 9};
          if (!fill(i, j, range)) {
            create();
          }
        }
      }
    }
  }

  public static boolean fill(int idxRow, int idxCol, int[] arr) { // Fills in number and returns if the array has a valid number to fill
    grid[idxRow][idxCol] = random(arr);
    while (!check(idxRow, idxCol)) {
      if (arr.length > 0) {
        grid[idxRow][idxCol] = random(arr);
        arr = remove(arr, grid[idxRow][idxCol]);
      }
      else {
        return false;
      }
    }
    return true;
  }

  public static boolean check(int row, int col) { // Checks if cross and box follows sudoku rules
    int[] rangeRow = {1, 2, 3, 4, 5, 6, 7, 8, 9};
    int[] rangeCol = {1, 2, 3, 4, 5, 6, 7, 8, 9};
    for (int i = 0; i < 9; i++) {
      if (!inArray(rangeRow, grid[i][col])) {
        return false;
      }
      rangeRow = remove(rangeRow, grid[i][col]);
      if (!inArray(rangeCol, grid[row][i])) {
        return false;
      }
      rangeCol = remove(rangeCol, grid[row][i]);
    }
    int[] rangeBox = {1, 2, 3, 4, 5, 6, 7, 8, 9};
    int gridRow = row / 3 * 3;
    int gridCol = col / 3 * 3;
    for (int i = 0; i < 3; i++) {
      for (int j = 0; j < 3; j++) {
        if (!inArray(rangeBox, grid[gridRow+i][gridCol+j])) {
          return false;
        }
        rangeBox = remove(rangeBox, grid[gridRow+i][gridCol+j]);
      }
    }
    return true;
  }

  public static void print() { // Prints the formatted board
    String sudoku = "\n";
    for (int i = 0; i < 9; i++) {
      if (i % 3 == 0 && i != 0) {
        sudoku += "---------------------\n";
      }
      for (int j = 0; j < 9; j++) {
        if (j % 3 == 0 && j != 0) {
          sudoku += "| ";
        }
        sudoku += grid[i][j] + " ";
      }
      sudoku += "\n";
    }
    System.out.println(sudoku);
  }
}