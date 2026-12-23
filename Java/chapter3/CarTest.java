public class CarTest {

public static void main (String [] args ) {

Car ford = new Car ("latest","2015",310000);
Car camry = new Car("lx","2026",250000);

double  owo=ford.getPrice();
double firstDiscount= 0.05;
owo*=firstDiscount;
double   amount= camry.getPrice();
double secondDiscount=0.07;
amount*=secondDiscount;
System.out.printf("""
************************************
Price  for Ford : %.2f%n
After Discount price  for ford is : %.2f%n

Price for Camry : %.2f%n 
After Discount price  for Camry is : %.2f%n
************************************
""",ford.getPrice(),owo,camry.getPrice(),amount );



}


}
