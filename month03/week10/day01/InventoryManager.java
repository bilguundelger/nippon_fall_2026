
/**
 * Write a description of class InventoryManager here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.HashMap;

public class InventoryManager
{
    private HashMap<String, Integer> stock;
    
    public InventoryManager(){
        stock = new HashMap<>();
    }
    
    public void restockItem(String itemName, int quantity){
        if (itemName != null && quantity > 0){
            int currentNumber = stock.getOrDefault(itemName, 0);
            stock.put(itemName, currentNumber + quantity);
        }
    }
    
    public boolean sellItem(String itemName, int quantity){
        int s = stock.getOrDefault(itemName, 0);
        if (quantity > 0 && s >= quantity){
            s = s - quantity;
            stock.put(itemName, s);
            return true;
        }
        return false;
    }
    
    public int checkStock(String itemName){
        if (itemName == null) {
            return 0;
        }
        return stock.getOrDefault(itemName, 0);
    }
}