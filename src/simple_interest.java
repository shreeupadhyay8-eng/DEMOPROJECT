import java.util.Scanner;
public class simple_interest {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.println( " welcome to simple interest ");
        System.out.println(" enter the value of principle ");
        float principle= input.nextFloat();
        System.out.println(" enter the value of rate");
        float rate= input.nextFloat();
        System.out.println(" enter the year ");
        float year = input.nextFloat();

        float interest = (principle*rate* year)/100;
System.out.println(" /n your simple interest is :" +interest );
input.close();
    }
}