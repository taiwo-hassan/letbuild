import java.util.Scanner;
public class Divisible {
public static void main(String[]args) {
Scanner me = new Scanner (System.in);
System.out.println("enter an integer to check ");
int number = me.nextInt();
if (number%3==0) {
System.out.println(number + " is divisible by 3 " ); }
else {System.out.println(number + " is not divisble by 3 " );
}

System.out.println("enter an integer to check if the next number enter is a multiple of it ");
int number1 = me.nextInt();

System.out.println("the second number ");
int number2 = me.nextInt();
int tripled= number1 * number1 * number1;
if (tripled%number2==0) {
System.out.println(number1 + " multiplied 3 times is a multiple of" + number2 );}
else {System.out.println(number1 + " multiplied 3 times is not  a multiple of " + number2 );}
}
}
