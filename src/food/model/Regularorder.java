package food.model;

public class Regularorder extends Foodorder implements Discountable {
    public Regularorder(int orderId, String customerName, double amount) {
        super(orderId, customerName, amount);
    }
    @Override
    public double calculateDeliveryCharge() {
        return 80;
    }
    @Override
    public double applyDiscount() {
        return getamount() * 0.10;
    }
}
