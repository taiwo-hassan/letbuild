//3.12
public class PetrolPurchasTest {
public static void main(String[]args)   {
PetrolPurchase information = new PetrolPurchase("Kola ","DIESEL",12,3456.89,0.03);

System.out.printf("""
================================================================
Location :%s%n Fuel type : %s%n Litre Bought : %d%n  Price : %.2f%n  Discount : %.2f%n
================================================================
""", information.getStationLocation(),information.getPetrolType(),information.getQuantity(),information.getPrice(),information.getPercentageDiscount()
);




}



}
