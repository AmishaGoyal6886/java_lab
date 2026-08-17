package food.model;

public abstract class Foodorder {
    private int orderId;
    private String customerName;
    private double amount;

    static String restaurantName = "FoodHub";
    private static int orderCount = 0;

    public Foodorder(int orderId,String customerName,double amount){
        this.orderId=orderId;
        this.customerName=customerName;
        this.amount=amount;
        orderCount++;
    }

    public int getOrderId(){
        return orderId;
    }
    public String getcustomerName(){
        return customerName;
    }
    public double getamount(){
        return amount;
    }

    public void setOrderId(int orderId){
        this.orderId=orderId;
    }
    public void setcustomerName(String customerName){
        this.customerName=customerName;
    }
    public void setamount(double amount){
        this.amount=amount;
    }

    public static void displayTotalOrders() {
        System.out.println("Total Orders: " + orderCount);
    }

    public static String getRestaurantName() {
        return restaurantName;
    }

    public abstract double calculateDeliveryCharge();
}
