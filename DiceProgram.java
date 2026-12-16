// ask the user the number of times they want to roll the dice  
// then it should bring out random numbers s
//using ascii representations 

import java.util.Random;
import java.util.Scanner;
public class DiceProgram  {
    public static void main (String[]args) {
        Scanner die = new Scanner (System.in ) ;
        
System.out.println("enter number of times to roll dice ");
int number =  die.nextInt();
Random random = new Random();

String dice1 = """
                    ─────────
                    │       │ 
                    │   •   │ 
                    │       │ 
                    ─────────
                    """;
                    
String dice2 = """
                    ─────────
                    │ •     │ 
                    │   •   │ 
                    │       │ 
                    ─────────
                    """;
                    
      String dice3 = """
                    ─────────
                    │ •     │ 
                    │   •   │ 
                    │     • │ 
                    ─────────
                    """;       
   String dice4= """
                    ─────────
                    │ •    •│ 
                    │       │
                    │ •   • │ 
                    ─────────
                    """;    
                    
                    String dice5 = """
                    ─────────
                    │ •   • │ 
                    │   •   │ 
                    │ •   • │ 
                    ─────────
                    """;
                      String dice6= """
                    ─────────
                    │ •    •│ 
                    │ •    •│
                    │ •    •│ 
                    ─────────
                    """;   
                    
while (number >= 1) {
int result = random.nextInt(1,7);
System.out.println("Dice rolled is " + result);
switch(result) { 

case 1 -> System.out.println(dice1);
case 2 -> System.out.println(dice2);
case 3 -> System.out.println(dice3);
case 4 -> System.out.println(dice4);
case 5-> System.out.println(dice5);
case 6 -> System.out.println(dice6);}
number--;
}





    }
    









}
