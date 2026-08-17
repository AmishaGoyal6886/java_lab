package food.model;

public class Premiumorder extends Foodorder implements Discountable{
    public Premiumorder(int orderId,String customerName,double amount){
        super(orderId,customerName,amount);
    }
    @Override
    public double calculateDeliveryCharge() {
        return 50;
    }

    @Override
    public double applyDiscount() {
        return getamount() * 0.15;
    }
}
