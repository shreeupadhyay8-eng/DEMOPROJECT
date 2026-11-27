import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.println( " Welcome to sum of digits \n ");
        System.out.println(" please enter the number:");
        int num = input.nextInt();
        int sum = sumofDigits(num);
    System.out.println( "sum of digits of the number is " + sum); 
    }

public static int sumofDigits(int num) {
    int sum = 0 ;
    while (num > 0) {
        sum += num % 10;
        num/= 10;
    }
    return sum;
}
   }  