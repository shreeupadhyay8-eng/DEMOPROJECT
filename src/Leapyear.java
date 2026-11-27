import java.util.Scanner;
public class Leapyear {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("Welcome to new year calculator");
        System.out.println(" enter the year that u want to check");
        int year = input.nextInt();

        if (( year% 400 == 0)|| (( year% 4 == 0 ) && ( year% 100 !=0 ))){
         System.out.println( year +" is a leap year.");
        } else{
            System.out.println( year + " is not a leap year");

        }
    }
}