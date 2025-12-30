import java.util.Scanner;

public class CrosswordPuzzleGenerator {
  public static Scanner sc = new Scanner(System.in);
  
  public static void main(String[] args) {
    String[] words = getWords();
    System.out.println();
    String[] replaced = replaceWords(words);
    System.out.println();
    displayWords(replaced);
    System.out.println();
    displayGrid(makeGrid(replaced));
  }

  public static String[] getWords() { // Gets five words inputted from the user
    String[] arr = new String[5];
    for (int i = 0; i < 5; i++) {
      System.out.println("Enter a word (" + (i+1) + "/5):");
      arr[i] = sc.nextLine().toUpperCase();
      while (arr[i].length() < 3) {
        System.out.println("The word must have at least three letters");
        arr[i] = sc.nextLine().toUpperCase();
      }
    }
    return arr;
  }
  
  public static String getLong(String[] arr) { // Gets the first longest word in the array
    String lng = arr[0];
    for (int i = 0; i < arr.length; i++) {
      if (arr[i].length() > lng.length()) {
        lng = arr[i];
      }
    }
    return lng;
  }

  public static String[] replaceWords(String[] arr) { // Replaces the original words to make them match
    int[] used = new int[arr.length];
    for (int i = 0; i < used.length; i++) {
      used[i] = -1;
    }
    String lng = getLong(arr);
    for (int i = 0; i < arr.length; i++) {
      while (idxOfLong(lng, arr[i]) == -1 || checkUse(lng, arr[i], used) == true) {
        System.out.println("Enter another word to replace \"" + arr[i] + "\":");
        arr[i] = sc.nextLine().toUpperCase();
        while (arr[i].length() < 3) {
          System.out.println("The word must have at least three letters");
          arr[i] = sc.nextLine().toUpperCase();
        }
      }
      used[i] = idxOfLong(lng, arr[i]);
    }
    return arr;
  }
  
  public static int idxOfLong(String lng, String shrt) { // Returns the first index of the longer word that matches a letter with the shorter word
    for (int i = 0; i < lng.length(); i++) {
      char chr = lng.charAt(i);
      if (shrt.indexOf(chr) != -1) {
        return i;
      }
    }
    return -1;
  }

  public static int idxOfShort(String lng, String shrt) { // Returns the index of the shorter word that matches a letter with the longer word
    return shrt.indexOf(lng.charAt(idxOfLong(lng, shrt)));
  }

  public static boolean checkUse(String lng, String shrt, int[] used) { // Returns true if the index is used and false if the index is not used
    if (lng.equals(shrt)) {
      return false;
    }
    for (int i = 0; i < used.length; i++) {
      if (used[i] == idxOfLong(lng, shrt)) {
        return true;
      }
    }
    return false;
  }

  public static void displayWords(String[] arr) { // Displays the words used in the crossword puzzle
    String result = "";
    for (int i = 0; i < arr.length; i++) {
      result += "\"" + arr[i] + "\"";
      if (i < arr.length - 1) {
        result += ", ";
      }
    }
    System.out.println("Final words: " + result);
  }

  public static String[][] makeGrid(String[] arr) { // Generates the crossword puzzle
    String lng = getLong(arr);
    int len = lng.length();
    String[][] grid = new String[2*len][2*len];
    for (int i = 0; i < grid.length; i++) {
      for (int j = 0; j < grid[i].length; j++) {
        grid[i][j] = "|";
      }
    }
    int half = len/2;
    for (int i = 0; i < len; i++) {
      grid[len][half + i] = lng.substring(i, i+1);
    }
    String[] noLong = removeLong(arr);
    for (int i = 0; i < noLong.length; i++) {
      int x = idxOfLong(lng, noLong[i]);
      int y = idxOfShort(lng, noLong[i]);
      for (int j = 0; j < noLong[i].length(); j++) {
        grid[len - y + j][half + x] = noLong[i].substring(j, j+1);
      }
    }
    return grid;
  }

  public static String[] removeLong(String[] arr) { // Removes the longest word from the array and resizes it
    String[] result = new String[arr.length - 1];
    String lng = getLong(arr);
    int j = 0;
    for (int i = 0; i < arr.length; i++) {
      if (!arr[i].equals(lng)) {
        result[j] = arr[i];
        j++;
      }
    }
    return result;
  }
  
  public static void displayGrid(String[][] arr) { // Displays the crossword puzzle
    for (int i = 0; i < arr.length; i++) {
      for (int j = 0; j < arr[i].length; j++) {
        System.out.print(arr[i][j]);
      }
      System.out.println();
    }
  }
}