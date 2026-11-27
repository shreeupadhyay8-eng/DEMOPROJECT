import java.util.Scanner;

public class BitwiseLeftShift {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.println( " welcome to  leftshift operator");
        System.out.println( " enter a first number :");
        int num = input.nextInt();
        
         
        int result = num<< 1;
        System.out.println(" result is :"+ result);
    }
}



