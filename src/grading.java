import java.util.Scanner;
public class grading {
    public static void main(String[] args) {
      Scanner input= new Scanner(System.in);
        System.out.println(" welcome to grade calculator");
        System.out.println(" please enter your percentage ");

        float percentage = input.nextFloat();
        if( percentage>=70 ){
          System.out.println( " you have got B");
        } else if ( percentage>= 50) {
          System.out.println( " you have got c");
        } else if ( percentage>= 30) {
        System.out.println(" you have got D" );
        } else{
          System.out.println( " you have got failed");
          }
        }
    }

