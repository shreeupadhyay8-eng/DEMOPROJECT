import java.util.Scanner;
public class oddeven {
    public static void main(String[] args) {
         Scanner input= new Scanner(System.in);
        System.out.println(" welcome to check weather number is odd or even");
        System.out.println(" enter a number:");
  float num = input.nextFloat();
 
  if ( num %2 == 0) {
System.out.println(" NUMBER IS EVEN");
       } else {
System.out.println(" number is odd ");
       }
    }
}
