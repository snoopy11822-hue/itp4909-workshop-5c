import java.sql.Date;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Customer customer1 = new Customer("customer1@yahoo.com", "abced123", "Address 1");
        Customer customer2 = new Customer("customer2@yahoo.com", "ppowew", "Address 2");

        BuyOrder order1 = new BuyOrder(Date.valueOf("2011-03-05"));
        BuyOrder order2 = new BuyOrder(Date.valueOf("2011-04-01"));
        BuyOrder order3 = new BuyOrder(new Date(System.currentTimeMillis()));

        Copy copy1 = new Copy(100.0);
        Copy copy2 = new Copy(200.0);
        Copy copy3 = new Copy(300.0);

   

        order1.setCustomer(customer1);
        order2.setCustomer(customer1);
        order3.setCustomer(customer2);


        new OrderLine(order1, copy1, 80.0, 2);
        new OrderLine(order1, copy2, 170.0, 1);

        new OrderLine(order2, copy2, 170.0, 3);
        new OrderLine(order2, copy3, 300.0, 2);

        new OrderLine(order3, copy1, 100.0, 1);

        
        System.out.println("Customer " + customer1.getEmail_address());

        Enumeration orders = customer1.getOrders();

        while (orders.hasMoreElements()) {
            BuyOrder order = (BuyOrder) orders.nextElement();
            System.out.println("Order " + order.getOrderNumber() + " created at " + order.getDate() + ", amount = " + order.getTotal_amount());
            
            Enumeration lines = order.getOrderLines();
            while (lines.hasMoreElements()) {
                OrderLine line = (OrderLine) lines.nextElement();
                Copy copy = line.getCopy();
                System.out.println("    copy " + copy.getCopyNumber() + ", list price = " + copy.getList_price() + ", price = " + line.getPrice() + ", quantity = " + line.getQuantity());
            }
        }

     
        System.out.println("Customer ordered Copy " + copy1.getCopyNumber() + ", list price = " + copy1.getList_price());

        orders = copy1.getOrders();

        while (orders.hasMoreElements()) {
            BuyOrder order = (BuyOrder) orders.nextElement();
            System.out.println("    Customer " + order.getCustomer().getEmail_address());
        }
    }
}
