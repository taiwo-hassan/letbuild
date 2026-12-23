import java.util.Scanner;
public class AccountTest {
public static void main (String [] args )  {
Scanner inputCollector=new Scanner(System.in);
Account user = new Account ("HASSAN",99.99);
boolean start=true;
while(start==true) {
System.out.println("""
=======================================
1. Check Balance

2. Deposit 

3. Withdrawl

4. exit
========================================
""");
int choice=inputCollector.nextInt();
switch(choice) {
case 1 :
  double balance=user.getBalance();
  String nam=user.getName();
  System.out.println("   NAME : \t " + nam + "\n BALANCE : \t" + balance );
  break;
  case 2 : System.out.println("enter amount you want to deposit ");
      double amount = inputCollector.nextDouble();
    user.deposit(amount);
      System.out.println("amount succesfully deposited " );
      break;
  case 3 : System.out.println("enter amount you want to withdrawl ");
       amount = inputCollector.nextDouble();
  String withdraw=user.withdrawl(amount);
  System.out.println(withdraw);
  break;
  
  default : start=false;
  }


}









}


}
