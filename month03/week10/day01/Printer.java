import java.util.HashMap;
import java.util.Map;
/**
 * Write a description of class Printer here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Printer{
    public String print(String text){
        return text;
    }
    
    public String print(int n){
        return "<" + n + ">";
    }
    public String print(String text, int times) {
        String result= "";
        for (int i= 0; i < times; i++){
            result = result + text;
        }
        return result;
    
}
}

   