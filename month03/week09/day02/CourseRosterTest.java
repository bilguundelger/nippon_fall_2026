

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

public class CourseRosterTest {
    @Test
    public void testGetPassedLearners() {
        CourseRoster roster = new CourseRoster();
        roster.addLearner(new Learner("Alice", 75));
        roster.addLearner(new Learner("Bob", 50));

        ArrayList<Learner> passed = roster.getPassedLearners();
        assertEquals(1, passed.size());
    }

    @Test
    public void testRemoveFailedLearners() {
        CourseRoster roster = new CourseRoster();
        roster.addLearner(new Learner("Alice", 80));
        roster.addLearner(new Learner("Bob", 40));

        roster.removeFailedLearners();
        assertEquals(1, roster.getPassedLearners().size());
    }
}