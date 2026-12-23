public class PetrolPurchase {
String stationLocation;
String petrolType;
int quantity;
double price;
double percentageDiscount;
public PetrolPurchase (String stationLocation ,String type , int quantity,double price,double discount) {
this.stationLocation=stationLocation;
 this.petrolType=type;
 this.quantity=quantity;
 this.price=price;
 this.percentageDiscount=discount;

}

public void setStationLocation (String location) {
this.stationLocation=location;
}
public String getStationLocation () {
return stationLocation;
}

public void setPetrolType (String type) {
this.petrolType=type;
}
public String getPetrolType () {
return petrolType;
}

public void setQuantity (int quantiti) {
this.quantity=quantiti;
}
public int getQuantity () {
return quantity;
}

public void setPrice (double price) {
this.price=price;
}
public double getPrice () {
return price;
}


public void setPercentageDiscount (double discount) {
this.percentageDiscount=discount;
}
public double getPercentageDiscount () {
return percentageDiscount;
}

public double getPurchaseAmount () {
double purchaseAmount=this.quantity * this.price - this.percentageDiscount;
return purchaseAmount;
}




}










