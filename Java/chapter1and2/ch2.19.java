// .219 it prints a square
// 2.20   a kite
//2.21 kite
// arrow
//diamond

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

System.out.println("Enter an integer");
int number4=input.nextInt();

System.out.println("Enter an integer");
int number5=input.nextInt();

int smallest=number;
int largest=number;
if(smallest < number2 && smallest < number3 && smallest < number4 && smallest < 5) {
System.out.println("smallest is " + smallest);}
else if(number2 < smallest && number2 < number3 && number2 < number4 && number2 < number5) {
smallest=number2;
System.out.println("smallest is " + smallest) ;}
else if(number3< number2 && number3 < smallest && number3 < number4 && number3 < number5) {
smallest=number3;
System.out.println("smallest is " + smallest); }

else if(number4< number2 && number4 < smallest && number4< number3 && number4 < number5) {
smallest=number4;
System.out.println("smallest is " + smallest); }

else if(number5< number2 && number5 < smallest && number5< number4 && number5 < number3) {
smallest=number5;
System.out.println("smallest is " + smallest); }

if(largest > number2 && largest > number3 && largest > number4 && largest > number5) {
System.out.println("largest is " + largest);}
else if(number2 > largest  && number2 > number3 && number2 > number4 && number2 > number5) {
largest=number2;
System.out.println("largest is " + largest) ;}
else if(number3 > number2 && number3 > largest && number3 > number4 && number3 > number5) {
largest=number3;
System.out.println("largest is " + largest); }

else if(number4 > number2 && number4 > largest && number4 > number3 && number4 > number5) {
largest=number4;
System.out.println("largest is " + largest); }

else if(number5 > number2 && number5 > largest && number5 > number4 && number5 > number3) {
largest=number5;
System.out.println("largest is " + largest); }
}



}


