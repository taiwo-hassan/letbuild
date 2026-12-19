import java.util.Scanner;
public class Arithmetic {
public static void main (String [] args)  {
Scanner input=new Scanner (System.in);
System.out.println("Enter an integer");
int number=input.nextInt();
int square=number*number;
int largest=number;
if(largest < 100 && largest < square) {
System.out.println("smallest is " + largest);}
else if(square < 100 && square < largest) {
largest=square;
System.out.println("smallest is " + largest) ;}
else if(100 < largest && 100 < square) {
largest=100;
System.out.println("smallest is " + largest); }

if(largest > 100 && largest > square) {
System.out.println("largest  is " + largest);}
else if(square > 100 && square > largest) {
largest=square;
System.out.println("largest is " + largest); }
else if(100 > largest && 100 > square) {
largest=100;
System.out.println("largest  is " + largest); }

if(number == 100 ) {
System.out.println("number  is equal");}
else if(square == 100 ) {
System.out.println("square is equal");}
}
}

