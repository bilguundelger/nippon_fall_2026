
/**
 * Write a description of class OrderReceipt here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.ArrayList;

public class OrderReceipt {
    private ArrayList<OrderItem> items;

    public OrderReceipt() {
        items = new ArrayList<>();
    }

    public void addItem(OrderItem item) {
        if (item != null) {
            items.add(item);
        }
    }

    public double getCategoryTotal(String targetCategory) {
        double sum = 0.0;
        for (OrderItem item : items) {
            if (item.getCategory().equals(targetCategory)) 
            {
                sum += item.getPrice();
            }
        }
        return sum;
    }
}
