import java.util.Scanner;
public class greatestofthree{
    public static void main(String[] args) {
         Scanner input= new Scanner(System.in);
    System.out.println( " PLEASE ENTER YOUR FIRST NUMBER:");
     int first= input.nextInt();
     System.out.println("  enter the second number:");
     int second =input.nextInt();
     System.out.println(" enter the third number:");
     int third = input.nextInt();
     if ( first>= third && first >= second) {
        System.out.println( first + "is the greatest number");
      } else if ( second >= first && second >= third ){
        System.out.println(second+ " is the greatest number" );
      } else {
        System.out.println(third+ "is the greatest number");
      }

    }

}
    
