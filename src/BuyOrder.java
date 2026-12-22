import java.sql.Date;
import java.util.Vector;
import java.util.Enumeration;

public class BuyOrder {
    private static int nextOrderNumber = 1;
    private int orderNumber;
    private Date date;
    private double total_amount;

    private Customer customer;
    private Vector<OrderLine> orderLines;

    public BuyOrder(Date date) {
        this.orderNumber = nextOrderNumber++;
        this.date = date;
        this.total_amount = 0.0;
        this.orderLines = new Vector<OrderLine>();
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
        if (customer != null) {
            customer.addOrder(this);
        }
    }

    public Customer getCustomer() {
        return customer;
    }

    public void addOrderLine(OrderLine line) {
        if (!this.orderLines.contains(line)) {
            this.orderLines.add(line);
            calculateTotal();
        }
    }

    public void calculateTotal() {
        double sum = 0.0;
        for (OrderLine line : orderLines) {
            sum += line.getPrice() * line.getQuantity();
        }
        this.total_amount = sum;
    }

    public Enumeration<OrderLine> getOrderLines() {
        return this.orderLines.elements();
    }

    public int getOrderNumber() {
        return orderNumber;
    }

    public Date getDate() {
        return date;
    }

    public double getTotal_amount() {
        return total_amount;
    }
}
