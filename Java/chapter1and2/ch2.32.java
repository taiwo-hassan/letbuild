import java.util.Scanner;
public class Value  {
public static void main (String[]args) {
Scanner input=new Scanner (System.in);
int count=1;
int negative=0;
int positive=0;
int zero=0;
while(count<=5){
System.out.println("enter numbers");
int number1=input.nextInt();
if (number1<0){negative++;   }
else if(number1 > 0) {positive++;  }
else if (number1==0){  zero++;
}
count++;
}
System.out.println("positive" + positive + " \n negative " + negative + " \n zero " + zero );
}
}
