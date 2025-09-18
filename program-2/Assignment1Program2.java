import java.util.Scanner;

public class Assignment1Program2 {
  public static String baseconversion(int n, int b) {
    if (b > n) {
      return Integer.toString(n);
    }
      return baseconversion(n / b, b) + (n % b);
  }
  public static void main(String[] args){
    Scanner rp = new Scanner(System.in);

    System.out.println("Base Conversion Program");
    System.out.print("Enter a base (2 - 9):");
    int base = rp.nextInt();
    int max = (int) Math.pow(base,4) -1;

    System.out.println("The maximum 4 digit base 10 number in base " + base + " is " + max + ".");
    System.out.print("Enter a base 10 number in the range 0 to " + max + " to convert:");
    int number = rp.nextInt();

    String output = baseconversion(number, base);

    while(output.length() < 4) {
      output = "0" + output;
    }
    System.out.println(number + "(base 10) = " + output + "(base" + base + ")");
  }

}
