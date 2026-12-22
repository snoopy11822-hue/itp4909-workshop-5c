
import java.util.Vector;
import java.util.Enumeration;

public class Customer {
    private String email_address;
    private String password;
    private String home_address;
    private double balance;

   )
    private Vector<BuyOrder> orders;

    public Customer(String email_address, String password, String home_address) {
        this.email_address = email_address;
        this.password = password;
        this.home_address = home_address;
        this.balance = 0.0;
        this.orders = new Vector<BuyOrder>();
    }

    public void addOrder(BuyOrder order) {
        if (!this.orders.contains(order)) {
            this.orders.add(order);
        }
    }

    public Enumeration<BuyOrder> getOrders() {
        return this.orders.elements();
    }

    public String getEmail_address() {
        return email_address;
    }

    public String getPassword() {
        return password;
    }

    public String getHome_address() {
        return home_address;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
