import java.util.Scanner;

public class BitwiseNOT {
     public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.println( " welcome to NOT operator");
        System.out.println( " enter a first number :");
        int num = input.nextInt();
        
         
        int result = ~num;
        System.out.println(" result is :"+ result);
    }
}


