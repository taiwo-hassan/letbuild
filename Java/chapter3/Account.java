//3.11
public class Account {
private String name;
private double balance=0.00;





public  Account (String name,double balance) {
this.name=name;
if (balance > 0.00) {
this.balance=balance;}
}

public void deposit (double amount) {
if(amount>0.00) {
balance += amount;}
}
public String withdrawl (double amount) {
if (amount > balance) {
return "Withdrawal amount exceeded account balance.";
}
else if (amount < 0.00) {
return "you cant withdrawl a negative amount";
}
else {
balance-=amount;
return "Withdrawl successful";
}
}

public double getBalance () {
return balance;}

 public void setName (String name) {

this.name = name ;

}
public String getName () {
return name;
}







}
