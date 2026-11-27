import java.util.Scanner;
public class perimeterofrectangle {
public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.println("Welcome  to Perimeter Calculator");
System.out.println("Enter all parts in cms");
double a =input.nextDouble();
double b =input.nextDouble();
double c =input.nextDouble();
double d =input.nextDouble();
 
double Perimeter= a+b+c+d;
System.out.print(" Perimere of your rectangle" + Perimeter);
}
    }