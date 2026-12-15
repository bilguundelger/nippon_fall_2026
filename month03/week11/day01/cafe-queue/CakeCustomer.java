
/**
 * Write a description of class CakeCustomer here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

/** customerName нэртэй, хоол авах үйлчлүүлэгч. */

public class CakeCustomer extends Customer{
    
public CakeCustomer(String customerName) {
super(customerName);
}

@Override
    public int getServiceMinutes() {
        return 10;
    }
}