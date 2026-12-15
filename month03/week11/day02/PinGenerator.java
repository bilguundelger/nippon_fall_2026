import java.util.ArrayList;
import java.util.Random;

public class PinGenerator {
    
    private Random rand;
    private ArrayList<String> generatedPins;

    public PinGenerator() {
        // TODO 1 : rand болон generatedPins жагсаалтыг эхлүүлнэ үү
        rand = new Random();
        generatedPins = new ArrayList<>();
    }

    public String createPin(int length) {
        // TODO 2: length <= 0 бол "" буцаана.
        if (length <= 0) {
            return "";
        }
        // Үгүй бол length удаа давтаж 0..9 санамсаргүй тоог текст рүү залгана.

        String pin = "";
        for (int i = 0; i < length; i++) {
            pin += rand.nextInt(10);
        }
        // Үүссэн кодыг generatedPins-д хадгалаад буцаана.

        generatedPins.add(pin);
        return pin;
    }

    public boolean wasGenerated(String pin) {
        // TODO 3: generatedPins дотор pin байгаа эсэхийг .equals()-ээр шалгана уу
        for (String existing : generatedPins) {
            if (existing.equals(pin)) {
                return true;
            }
        }
        return false;
    }

    public int getTotalGenerated() {
        return generatedPins.size();
    }
}