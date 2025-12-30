import java.util.Scanner;

public class NumberBasedConversionCalculator {
  public static void main (String[] args) { // This main method prompts a user to pick a number base conversion function and executes it accordingly.
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number from 1 - 7: 1 - convert binary to decimal, 2 - convert decimal to binary, 3 - convert binary to hexadecimal, 4 - convert hexadecimal to binary, 5 - convert hexadecimal to decimal, 6 - convert decimal to hexadecimal, 7 - exit");
    int num = sc.nextInt();
    sc.nextLine();
    switch(num) {
      case 1:
        System.out.println("Enter a binary to convert into a decimal");
        String bin1 = sc.nextLine();
        String dec1 = base_to_decimal(bin1, 2);
        System.out.println(bin1 + " converted to decimal is " + dec1);
        break;
      case 2:
        System.out.println("Enter a decimal to convert into a binary");
        String dec2 = sc.nextLine();
        String bin2 = decimal_to_base(dec2, 2);
        System.out.println(dec2 + " converted to binary is " + bin2);
        break;
      case 3:
        System.out.println("Enter a binary to convert into a hexadecimal");
        String bin3 = sc.nextLine();
        String hex3 = decimal_to_hex(base_to_decimal(bin3, 2), 16);
        System.out.println(bin3 + " converted to hexadecimal is " + hex3);
        break;
      case 4:
        System.out.println("Enter a hexadecimal to convert into a binary");
        String hex4 = sc.nextLine();
        String bin4 = decimal_to_base(base_to_decimal(hex_to_number(hex4), 16), 2);
        System.out.println(hex4 + " converted to binary is " + bin4);
        break;
      case 5:
        System.out.println("Enter a hexadecimal to convert into a decimal");
        String hex5 = sc.nextLine();
        String dec5 = base_to_decimal(hex_to_number(hex5), 16);
        System.out.println(hex5 + " converted to decimal is " + dec5);
        break;
      case 6:
        System.out.println("Enter a decimal to convert into a hexadecimal");
        String dec6 = sc.nextLine();
        String hex6 = decimal_to_hex(dec6, 16);
        System.out.println(dec6 + " converted to hexadecimal is " + hex6);
        break;
      case 7:
        System.out.println("This program has been exited");
        break;
      default:
        System.out.println("Enter a valid number");
    }
    sc.close();
  }

  public static String decimal_to_base (String a, int b) { // This method takes 2 inputs: a - decimal, b - base. It then returns the decimal converted into its base number form.
    long n = Long.parseLong(a);
    if (n == 0) {
      return "0";
    }
    String result = "";
    String newResult = "";
    while (n > 0) {
      result += "" + (n % b);
      n /= b;
    }
    for (int i = 0; i < result.length(); i++) {
      newResult += result.substring(result.length() - (i + 1), result.length() - i);
    }
    return newResult;
  }

  public static String decimal_to_hex (String a, int b) { // This method takes 2 inputs: a - decimal, b - base. When b is set as 16, it returns the decimal converted into its hex form.
    long n = Long.parseLong(a);
    if (n == 0) {
      return "0";
    }
    String result = "";
    String newResult = "";
    while (n > 0) {
      if (n % b < 10) {
        result += "" + (n % b);
      }
      else {
        String var = "" + (n % b);
        switch(var) {
          case "10": result += "A"; break;
          case "11": result += "B"; break;
          case "12": result += "C"; break;
          case "13": result += "D"; break;
          case "14": result += "E"; break;
          case "15": result += "F"; break;
          default: result += "";
        }
      }
      n /= b;
    }
    for (int i = 0; i < result.length(); i++) {
      newResult += result.substring(result.length() - (i + 1), result.length() - i);
    }
    return newResult;
  }

  public static String base_to_decimal (String a, int b) { // This method takes 2 inputs: a - base number, b - base. It then returns the base number converted into its decimal form.
    long n = Long.parseLong(a);
    int result = 0;
    int i = 0;
    if (b < 10) {
      while (n > 0) {
        result += n % 10 * (int) Math.pow(b, i);
        i++;
        n /= 10;
      }
    }
    else {
      while (n > 0) {
        result += n % 100 * (int) Math.pow(b, i);
        i++;
        n /= 100;
      }
    }
    return "" + result;
  }

  public static String hex_to_number (String n) { // This method takes an input of a hex. It then returns the hex with the letters replaced with their responding number and the single digit numbers with a 0 inserted to their left.
    String result = "";
    for (int i = 0; i < n.length(); i++) {
      String place = n.substring(0 + i, 1 + i);
      switch(place) {
        case "0": result += "00"; break;
        case "1": result += "01"; break;
        case "2": result += "02"; break;
        case "3": result += "03"; break;
        case "4": result += "04"; break;
        case "5": result += "05"; break;
        case "6": result += "06"; break;
        case "7": result += "07"; break;
        case "8": result += "08"; break;
        case "9": result += "09"; break;
        case "A": case "a": result += "10"; break;
        case "B": case "b": result += "11"; break;
        case "C": case "c": result += "12"; break;
        case "D": case "d": result += "13"; break;
        case "E": case "e": result += "14"; break;
        case "F": case "f": result += "15"; break;
        default: result += "";
      }
    }
    return result;
  }
}