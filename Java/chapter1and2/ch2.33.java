import java.util.Scanner;
public class Value  {
public static void main (String[]args) {
Scanner input=new Scanner (System.in);

System.out.println("Enter your weight");
float weight=input.nextInt();
System.out.println("Enter your height");
float height=input.nextInt();

float bmi=weight/height*height;
if(bmi<18.5) {
System.out.println("you are underweight");
}

else if (bmi >=18.5 && bmi<=24.9) {
System.out.println("you have a healthy weight");
}
else if(bmi>=25.0 && bmi <=29.9) {
System.out.println("you are overweight");
}
else if(bmi>=30.00) {
System.out.println("you are obese");}
System.out.println("N.B :calculation is done using Kg and meter");
}
}
