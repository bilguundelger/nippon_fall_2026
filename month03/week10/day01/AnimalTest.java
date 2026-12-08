

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class AnimalTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class AnimalTest
{
   @Test
   public void testAnimalNameSound(){
       Animal animal = new Animal("Dolphin");
       assertEquals("Dolphins",animal.getName());
       assertEquals("...",animal.sound());
   }
   
   @Test
   public void testDogNameSound(){
       Dog bankhar = new Dog("Bankhar");
       assertEquals("Bankhar",bankhar.getName());
       assertEquals("Woof, Woof",bankhar.sound());
   }
   @Test
   public void testCatNameSound(){
       Cat Kitty = new Cat("Muur");
       assertEquals("Muur",Kitty.getName());
       assertEquals("Myav, Myav",Kitty.sound());
   }
   @Test
   public void testCowNameSound(){
       Cow Happy = new Cow("Uher");
       assertEquals("Uher",Happy.getName());
       assertEquals("Moo",Happy.sound());
   }
   
}