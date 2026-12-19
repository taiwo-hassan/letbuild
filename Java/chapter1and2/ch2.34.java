import java.util.Scanner;
public class WorldCalculator {
public static void main(String[]args) {
Scanner input=new Scanner(System.in);
System.out.println("enter current world population");
long current = input.nextLong();

System.out.println("enter current world population rate in percent(i.e 20%=0.2");
 float rate = input.nextFloat();

float growth=(float)current * rate;
float  firstYear=current + growth;
float  secondYear=firstYear+growth;
float thirdYear=secondYear + growth;
float  fourthYear=thirdYear + growth;
float fifthYear=fourthYear + growth;

System.out.println("Current population " + current + "\n First year " + firstYear + "\n Second year " + secondYear + "\n Third year " + thirdYear + "\n Fourth year " + fourthYear + " \n Fifth Year " + fifthYear );




}
}
