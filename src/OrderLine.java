public class OrderLine {
    private double price;
    private int quantity;

    private BuyOrder order;
    private Copy copy;

    public OrderLine(BuyOrder order, Copy copy, double price, int quantity) {
        this.order = order;
        this.copy = copy;
        this.price = price;
        this.quantity = quantity;

   
        if (order != null) {
            order.addOrderLine(this);
        }
        if (copy != null) {
            copy.addOrderLine(this);
        }
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public BuyOrder getOrder() {
        return order;
    }

    public Copy getCopy() {
        return copy;
    }
}
