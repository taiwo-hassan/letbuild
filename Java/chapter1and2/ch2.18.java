public class Shape{
public static void main (String [] args)  {
int count=1;
for (int star=1;star<=9;star++) {
System.out.print("*");

}
System.out.println();
for(int row=1;row<=8;row++)  {
if (count==1) {
System.out.print("*");
}

for(int space=1;space<=7;space++)
{System.out.print(" ");
}
if (count==1) {
System.out.print("*");
}
System.out.println();
}
for (int star=1;star<=9;star++) {
System.out.print("*");
}
System.out.println();




System.out.println();
int space=2;
int row2=1;
for( ;row2<=10;row2++) {
for (;space>=1;space--){
System.out.print(" ");
}

if(row2==1){
System.out.println("***");
space++;
}
if(row2==2) {
System.out.print("*");
for(int secondRow=1;secondRow<=3;secondRow++) {
System.out.print(" ");}

System.out.println("*");
}
if (row2>=3&&row2<=8) {
System.out.print("*");
for(int thirdRow=1;thirdRow<=5;thirdRow++) {
System.out.print(" ");
}
System.out.print("*");
System.out.println();
}
if(row2==9) {
System.out.print(" ");
System.out.print("*");
for(int secondRow=1;secondRow<=3;secondRow++) {
System.out.print(" ");}

System.out.println("*");
}

if(row2==10){
for (int space2=2;space2>=1;space2--){
System.out.print(" ");
}
System.out.println("***");
}
}


System.out.println();
int count3=1;
for(int row3=1;row3 <= 3;row3++){
for (int space3=3;space3 > row3;space3--)
{System.out.print(" ");
}
for(int star3=1;star3<=count3;star3++){
System.out.print("*");
}
count3+=2;
System.out.println();
}
for(int row4=1;row4<=6;row4++)  { 
for(int space4=1;space4<=2;space4++) {
System.out.print(" ");}
for(int star4=1;star4<=1;star4++){
System.out.println("*");
}
}


System.out.println();
int count4=1;
for(int row5=1;row5<=5;row5++){
for(int space5=5;space5 > row5;space5--) {
System.out.print("  ");
}
System.out.print("*");
if(row5>=2) {
for(int space6=1;space6 <= count4;space6++)
{System.out.print("  ");
}
count4+=2;}

if(row5>=2) {
System.out.print("*");}

System.out.println();

}
int count5=5;
for(int row6=1;row6<=4;row6++){
for(int space7=1;space7<=row6;space7++) {
System.out.print("  ");
}
System.out.print("*");
for(int space8=1;space8 <=count5;space8++) {
System.out.print("  ");
}
count5-=2;
if(row6!=4) {
for(int stars=1;stars<=1;stars++){
System.out.print("*");}
}
System.out.println();
}
}
}
