import java.util.Scanner;
public class Arithmetic {
public static void main (String [] args)  {
Scanner input=new Scanner (System.in);
System.out.println("Enter an integer");
int number=input.nextInt();
System.out.println("Enter an integer");
int number2=input.nextInt();
System.out.println("Enter an integer");
int number3=input.nextInt();
int smallest=number;
int largest=number;
if(smallest < number2 && smallest < number3) {
System.out.println("smallest is " + smallest);}
else if(number2 < smallest && number < number3) {
smallest=number2;
System.out.println("smallest is " + smallest) ;}
else if(number3< number2 && number3 < smallest) {
smallest=number3;
System.out.println("smallest is " + smallest); }

if(largest > number2 && largest > number3) {
System.out.println("largest is " + largest);}
else if(number2 > largest  && number2 > number3) {
largest=number2;
System.out.println("largest is " + largest) ;}
else if(number3 > number2 && number3 > largest) {
largest=number3;
System.out.println("largest is " + largest); }
int sum=number+number2+number3;
int average=sum/3;
int product=number*number2*number3;
System.out.println( "Sum" + sum+"\n"+"average"+  average+"\n"+"product"+product);
}



}

