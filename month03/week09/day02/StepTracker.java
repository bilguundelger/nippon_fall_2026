
/**
 * Write a description of class StepTracker here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class StepTracker {
    private int[] dailySteps;
    
    public StepTracker() {
        dailySteps = new int[7];
    }
    
    public boolean recordSteps(int dayIndex, int steps) {
        if (dayIndex >= 0 && dayIndex < dailySteps.length && steps > 0) {
            dailySteps[dayIndex] = steps; 
            return true;
        }
        return false;
    }
    
    public int getTotalSteps() {
        int sum = 0; 
        for (int i = 0; i < dailySteps.length; i++) {
            sum += dailySteps[i];
        }
        return sum;
    }
}