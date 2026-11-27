import java.util.Scanner;
public class BitwiseXOR {
    

    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.println( " welcome to XOR operator");
        System.out.println( " enter a first number :");
        int first= input.nextInt();
        System.out.println(" enter a second number:");
        int second= input.nextInt();
         
        int result = first^ second;
        System.out.println(" result is :"+ result);
    }
}


