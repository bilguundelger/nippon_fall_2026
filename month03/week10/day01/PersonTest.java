
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class PersonTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */

public class PersonTest
{
    @Test
    public void studentExtendsTheDescription(){
        Student student = new Student("Bilguun", "iCode");
        assertEquals("Hun: Bilguun, iCode", student.describe());
    }

    @Test
    public void testDescribesItself() {
        Person person = new Person("Bilguun");
        assertEquals("Hun: Bilguun", person.describe());
    }

    @Test
    public void studentInheritsName(){

        Student student = new Student("Bilguun","iCode");
        assertEquals("Bilguun", student.getName());
    }

}