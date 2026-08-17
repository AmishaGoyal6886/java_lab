package food.utility;

import food.model.Foodorder;
import food.model.Discountable;

public class Orderutility {

    public static boolean validateAmount(double amount) {
        return amount > 0;
    }

    public static boolean validateCustomerName(String name) {
        return name != null && !name.trim().isEmpty();
    }

    public static void generateOrderSummary(Foodorder order) {

        double discount = ((Discountable) order).applyDiscount();

        double deliveryCharge = order.calculateDeliveryCharge();

        double finalAmount =
                order.getamount() - discount + deliveryCharge;

        System.out.println("\n-----------------------------");
        System.out.println("Order ID      : " + order.getOrderId());
        System.out.println("Customer Name : " + order.getcustomerName());
        System.out.println("Restaurant    : " + Foodorder.getRestaurantName());
        System.out.println("Bill Amount   : Rs. " + order.getamount());
        System.out.println("Discount      : Rs. " + discount);
        System.out.println("Delivery      : Rs. " + deliveryCharge);
        System.out.println("Final Payable : Rs. " + finalAmount);
        System.out.println("-----------------------------");
    }
}