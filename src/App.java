import java.util.Scanner;

public class App{
    public static void main(String[] args) {
     Scanner input = new Scanner(System.in);
         System.out.println( "WELCOME TO OUR CALCULATOR");
         System.out.println("enter first number: ");
         int firstnum = input.nextInt();
         System.out.println("enter second number:");
         int secondnum= input.nextInt();
        int sum = firstnum+secondnum;
         System.out.println("sum of your number is: " + sum);


    }
}


