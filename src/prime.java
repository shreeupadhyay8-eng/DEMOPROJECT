import java.util.Scanner;
public class prime {
public static void main(String[] args) {
    Scanner input = new Scanner( System.in);
    System.out.println( " welcome to prime world \n");
    System.out.println ( " please enter the number \n ");
int num = input.nextInt();
boolean isPrime= isPrime(num);
if (isPrime) {
    System.out.println ( " the number is prime ");
} else {
    
    System.out.println ( " the number is not prime ");
}
   }
public static boolean isPrime( int num) {
 
    for (int i = 2;  i <num ; i++) {
        if ( num % i == 0) {
            return false;
        }
        }
    return true;
    }
}