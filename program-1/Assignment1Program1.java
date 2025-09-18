import java.util.Random;
import java.util.Scanner;

public class Assignment1Program1 {
  public static void main(String[] args) {
System.out.println("RRRRR   PPPPP");
System.out.println("R    R  P    P");
System.out.println("R    R  P    P");
System.out.println("RRRRR   PPPPP");
System.out.println("R R     P");
System.out.println("R  R    P");
System.out.println("R   R   P");
System.out.println();

 Scanner rp = new Scanner(System.in);
 System.out.print("Enter a 5 character string: ");
 String input = rp.nextLine();
 String rever = new
 StringBuilder(input).reverse().toString();

 String initialsremoved = rever.substring(1,rever.length() - 1);

 System.out.print("Enter a number in Fahrenheit: ");
 double fahrenhit = rp.nextDouble();
 double celsius = (fahrenhit - 32) * 5 / 9;

 Random rng = new Random();
int rngnumber = rng.nextInt(16384 - 32 + 1) + 32;
System.out.println("Random number generated. Continuing....");

// print 

System.out.println("Your new string is" + " " + celsius + "" + initialsremoved + "" + rngnumber);

rp.close();
  }
}
