import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner Scanner = new Scanner(System.in);
        System.out.println( " Welcome to  multiplication world \n ");
        System.out.println(" please enter the number:");

        int num= Scanner.nextInt();
        printMultiplicationTable(num);
    }
    public static void  printMultiplicationTable(int num) {
        int i= 1;  
        while (i<=10) {
            System.out.println(  num + " X" + i + "=" + (num* i));
            i++;
        }
    }
}
