import java.util.Scanner;
public class Time {
public static void main (String[]args) {
Scanner sec = new Scanner (System.in);

System.out.println("Enter you seconds to be converted");
float seconds = sec.nextInt();

hours(seconds);

System.out.println("Enter days to b be converted");
int day = sec.nextInt();
float week = (float)day/7;

System.out.println("week : "+  week );

sec.close();

}
static void hours (float number) { 
float  hour = number/(60*60);
float minute=number/60;
System.out.println("HAours = "  + hour + "\n Minutes = " + minute );
}



}
