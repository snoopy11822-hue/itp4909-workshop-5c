import java.util.Vector;
import java.util.Enumeration;

public class Copy {
    private static int nextCopyNumber = 1;
    private int copyNumber;
    private double list_price;

    // Association Class links
    private Vector<OrderLine> orderLines;

    public Copy(double list_price) {
        this.copyNumber = nextCopyNumber++;
        this.list_price = list_price;
        this.orderLines = new Vector<OrderLine>();
    }

    public void addOrderLine(OrderLine line) {
        if (!this.orderLines.contains(line)) {
            this.orderLines.add(line);
        }
    }

    public Enumeration<OrderLine> getOrderLines() {
        return this.orderLines.elements();
    }

    // Method to get all BuyOrders that contain this Copy
    public Enumeration<BuyOrder> getOrders() {
        Vector<BuyOrder> orders = new Vector<BuyOrder>();
        for (OrderLine line : orderLines) {
            BuyOrder order = line.getOrder();
            if (order != null && !orders.contains(order)) {
                orders.add(order);
            }
        }
        return orders.elements();
    }

    public int getCopyNumber() {
        return copyNumber;
    }

    public double getList_price() {
        return list_price;
    }
}
