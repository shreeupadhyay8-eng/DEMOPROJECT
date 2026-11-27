import java.util.Scanner;

public class floatmultiplication {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println( " we are doing float multiplication");
        System.out.println( " ENTER FIRST DECIMAL NUMBER:");
        double first = input.nextDouble();
        System.out.println(" now, enter second decimal number");
        double second =input.nextDouble ();

        double mul =first * second ;
        System.out.println( " result is : " + mul);
    }
}