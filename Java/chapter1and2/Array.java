import java.util.Scanner;
public class Array  {  
static Scanner sc = new Scanner (System.in);
//  public static void main(String[]args) {

// System.out.println("Hello , what is your name ");
// String name = sc.nextLine();
// System.out.println("Your age");
// int age = sc.nextInt();
// System.out.printf("hello %s,you are %d",name,age);
// int number1=9;
// int number2=3;
// Add(number1,number2);

// product(number1,number2);

// division(number1,number2);
// subtract(number1,number2);




// sc.close(); }

// static void Add (int number1,int number2) {  
// int result=number1 +  number2;

// System.out.println(result); 
// }

// static void product (int number1,int number2) {  
// int result=number1 * number2;

// System.out.println(result);
// }
// static void division (int number1,int number2) {  
// int result=number1 / number2;

// System.out.println("division : " + result);
// }
// static void subtract (int number1,int number2) {  
// int result=number1 - number2;

// System.out.println("subtract: " + result);
// }

// static void main (String[]args) {
// System.out.println("enter the length ");
// int length = sc.nextInt();

// System.out.println("enter the width ");
// int width = sc.nextInt();
// System.out.print("Areas :");
// product(length,width);
// System.out.print("Perimeter :");
// Add(length,width);
// }
static void main (String[]args) {
System.out.println("entter radius ");
float radius = sc.nextFloat();
double areaCircle = Math.PI * radius ;
System.out.printf("area of a circke : %.2f " , areaCircle);
}
}



