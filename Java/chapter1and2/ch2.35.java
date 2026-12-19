import java.util.Scanner;
public class Pyramid {
public static void main (String [] args ) {
Scanner gaza=new Scanner(System.in);
System.out.println("Enter estimated number of stones used");
int stone=gaza.nextInt();

System.out.println("Enter average weight in kg of each stones used");
float weight=gaza.nextInt();
float totalWeight=weight*(float)stone;

System.out.println("Number of years taken to build the pyramid");
int year=gaza.nextInt();
System.out.println();
int  hour = year * 365 *24 ;
int minutes=hour*60;
float yearTotal= totalWeight *(float) year;
float hourTotal=(float)hour* totalWeight;
float minute = (float) minutes * totalWeight;

System.out.printf("""
*********Total number of stones ******** %n%d%n
******** Average weight of each stones ********%n%.2f%n
********Number of years taken********  %n%d%n 
********Total weight of pyramid ********%n%.2f%n
********The weight of  part of pyramid completed in a year******** %n%.2f%n  ********Completed per hour ********  %n%.2f%n 
********Completed in a minute ******** %n%.2f%n """,stone,weight,year,totalWeight,yearTotal,hourTotal,minute);








}
}
