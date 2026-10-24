package abstraction;

public abstract class Order {
    abstract void placeOrder();

}

class Onlineorder extends Order{
    void placeOrder(){
        System.out.println("Order placed by online s  System");
    }
}

class OfflineOrder extends Order{
    void placeOrder(){
        System.out.println("Order placed by offline system");
    }
}

class Main {
    public static void main(String[] arg) {
        Order order;
        order = new Onlineorder();
        order.placeOrder();
        order.placeOrder();

        order = new OfflineOrder();
        order.placeOrder();
    }
}
