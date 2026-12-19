import java.util.Scanner;
public class Separator {
public static void main(String[]args) {
Scanner me = new Scanner (System.in);
System.out.println("enter a 5 digit number ");
int digit=me.nextInt();
while(digit!=0) {
int separator=digit%10;
System.out.println(separator);
digit/=10;
}

}
}
