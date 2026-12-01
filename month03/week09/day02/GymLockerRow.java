
/**
 * Write a description of class GymLockerRow here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class GymLockerRow{

    private String[] owners;
    
    public GymLockerRow(int lockerCount){
        owners = new String[lockerCount];
    }
    
    
    
    
    public boolean assignLocker(int lockerIndex, String ownerName) {
        if (lockerIndex >= 0 && lockerIndex < owners.length 
                && owners[lockerIndex] == null && ownerName != null) {
            owners[lockerIndex] = ownerName;
            return true;
        }
        return false;
    }
    
    
    

    public int countOccupied() {
        int count = 0;
        for (int i = 0; i < owners.length; i++) {
            if (owners[i] != null) {
                count++;
            }
        }
        return count;
    }
}