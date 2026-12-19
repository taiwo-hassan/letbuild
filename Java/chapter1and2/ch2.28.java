import java.util.Scanner;
public class Geometry {
public static void main(String[]args) {
Scanner me = new Scanner (System.in);
System.out.println("enter  radius  ");
float radius = me.nextInt();
double pi=22/7.0;
float diameter=2 * radius;
float circumference = 2 * (float) pi * radius;
float area = (float)  pi * radius * radius ;
System.out.printf("dianeter = %.2f%n circumference=%.2f%n area=%.2f%n",diameter,circumference,area);
}
}
