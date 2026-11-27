import java.util.Scanner;
 public class fibonacci{
    public static void main ( String [] args){
        Scanner input = new Scanner ( System.in);
        System.out.println ( " welcome to fibonacci series ");
        System.out.println ( " please enter the number of terms to be printed");
        int num =input.nextInt();
        System.out.println( " here is the  fibonacci series");
        printFibonacci(num);
    }
    public static void printFibonacci(int n) {
        int first = 0, second = 1;
        for (int i = 0; i < n; i++) {
            System.out.print(first + " ");
            int next = first + second;
            first = second;
            second = next;
        }
    }
 }