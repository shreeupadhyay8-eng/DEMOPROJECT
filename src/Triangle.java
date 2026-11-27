import java.util.Scanner;
public class Triangle {
public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.println("welcome to area of triangle");
        System.out.println(" enter a value of base:");
        int base =input.nextInt();
System.out.println(" enetr the value of height");
     int height= input.nextInt();
     double area =0.5* base *height;
     System.out.println("area of triangle="+ area );
}
}
