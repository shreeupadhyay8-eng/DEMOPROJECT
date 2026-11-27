import java.util.Scanner;
public class ReverseTheDigit {
  public static void main( String[] args){
    Scanner input = new Scanner( System.in);
    System.out.println( " welcome to reverse the digit world\n");
    System.out.print( " please enter the number \n");
    int num = input.nextInt();
int reverse = reverse (num) ;
System.out.println( " reverse of you nuumber is" + reverse );
  }
 public static int reverse ( int num ){
    int newNum = 0;
    while ( num > 0 ){
        int digit = num % 10 ;
        newNum = newNum *10 + digit;
        num = num / 10 ;
    }
    return newNum;
  }
}
