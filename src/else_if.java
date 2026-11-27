import java.util.Scanner;
public class else_if {
    public static void main(String[] args) {
         Scanner input= new Scanner(System.in);
         System.out.println(" WELCOME TO else_if.main()");
        System.out.println(" please eneter a number:");
        int num =input.nextInt();

if (num>0){
    System.out.println(" number is positive");
} else if (num ==0){
System.out.println(" number is zero");
} else {
System.out.println(" number is negative");
 }
    }
}

