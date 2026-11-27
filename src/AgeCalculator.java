import java.util.Scanner;
public class AgeCalculator {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
         System.out.println(" welcome to Age Calcultor ");
        System.out.println(" please enter your Age: ");

        int Age =  input.nextInt();
        if (Age>= 60) {
            System.out.println( "you are a senior citizen ");
        }else if ( Age >= 20){
            System.out.println("you are a Adult ");
        }else if ( Age >= 13){
            System.out.println( " you are a teenager");
        }else {
            System.out.println( " you are a child ");
        }
    }
    
}
