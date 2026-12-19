public class Checkerboard{
public static void main(String[]args) {
for(int row=1;row <=8;row++) {
if (row%2!=0) {
for(int count=1 ; count <= 8;count++) {
System.out.print(" * ");
}
System.out.print(" ");
}

else {
System.out.print(" ");
for(int count=1 ; count <= 8;count++) {
System.out.print(" * ");
}
}
System.out.println();
}

}
}
