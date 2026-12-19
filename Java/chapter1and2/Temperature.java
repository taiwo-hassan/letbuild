import java.util.Scanner;
public class Temperature {
public static void main (String [] args) {
    Scanner temp = new Scanner (System.in);
    boolean choice = true;
    int degree;
    while(choice == true) { 
System.out.println("********************");
System.out.println("*****Menue*****");
System.out.println( "1. Celcius \n 2. Fahrenheit \n 3. Exit");
System.out.println("********************");

System.out.println("enter your choice ");
int number=temp.nextInt();
switch (number) {

case 1  : 
System.out.println("enter degree to be converted");
 degree = temp.nextInt();
celcius(degree);
break;
case 2 :
System.out.println("enter degree to be converted");
 degree = temp.nextInt();
fahrenheit(degree);
break;
case 3 :
choice=false;
System.out.println("Thanks for using our app");
break;
default :
System.out.println("Invalid input");


}

    }

}
static void celcius (int cel){
int result = (273-108)/cel ;
System.out.println("celcius  " + result);
}
static void fahrenheit (int far){
int result = (273-108)/far ;
System.out.println("fahrenheit " + result);
}
}