package food.main;

import food.model.Foodorder;
import food.model.Regularorder;
import food.model.Premiumorder;
import food.utility.Orderutility;

public class Main {

    public static void main(String[] args) {

        Foodorder[] orders = new Foodorder[6];

        orders[0] = new Regularorder(101, "Amisha", 500);
        orders[1] = new Premiumorder(102, "Rahul", 1000);
        orders[2] = new Regularorder(103, "Simran", 750);
        orders[3] = new Premiumorder(104, "Karan", 1200);
        orders[4] = new Regularorder(105, "Neha", 600);
        orders[5] = new Premiumorder(106, "Arjun", 900);

        for (Foodorder order : orders) {

            if (Orderutility.validateCustomerName(order.getcustomerName())
                    && Orderutility.validateAmount(order.getamount())) {

                Orderutility.generateOrderSummary(order);
            }
        }

        Foodorder.displayTotalOrders();
    }
}