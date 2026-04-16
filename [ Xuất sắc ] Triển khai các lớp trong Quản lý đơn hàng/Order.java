package bt01;

public class Order {
    public int orderId;
    public Customer customer;
    public double total;

    public void printOrder(){
        System.out.println("Order ID: " + orderId);
        System.out.println("Name: " + customer.name);
    }
}
