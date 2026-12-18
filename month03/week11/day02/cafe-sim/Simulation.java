import java.util.Random;

/**
 * Simulation — цайны газрыг минут минутаар алхуулна.
 * Минут бүр: arrivalChance хувийн магадлалтай шинэ хүн ирнэ, лангуу нэг минут ажиллана.
 */
public class Simulation {
    private Cafe cafe;
    private Random random;
    private int arrivalChance;
    private int minute;
    private int arrived;
    private int served;
    private int longestLine;
    private Customer current;
    private int minutesLeft;

    /** seed-ээр санамсаргүй тоо үүсгэнэ; arrivalChance — минут бүр хүн ирэх магадлал (0–100). */
    public Simulation(long seed, int arrivalChance) {
        cafe = new Cafe();
        random = new Random(seed);
        this.arrivalChance = arrivalChance;
    }

    /** Дараалал (тестэд хүн шууд нэмэхэд). */
    public Cafe getCafe() {
        return cafe;
    }

    /** Хэдэн минут өнгөрсөн. */
    public int getMinute() {
        return minute;
    }

    /** Хэдэн хүн ирсэн. */
    public int getArrived() {
        return arrived;
    }

    /** Хэдэн хүнд үйлчилж дууссан. */
    public int getServed() {
        return served;
    }

    /** Дарааллын хамгийн их урт. */
    public int getLongestLine() {
        return longestLine;
    }

    /**
     * name нэртэй санамсаргүй төрлийн үйлчлүүлэгч: nextInt(4) нь 0 энгийн, 1 цай, 2 кофе, 3 хоол.
     */
    public Customer randomCustomer(String name) {
        int kind = random.nextInt(4);
        switch (kind) {
            case 1:
                return new TeaCustomer(name);
            case 2:
                return new CoffeeCustomer(name);
            case 3:
                return new LunchCustomer(name); 
            default:
                return new Customer(name);
        }
    }

    /**
     * Лангуу нэг минут ажиллана: хүнгүй бол дараагийнхыг авна, дуусвал served нэмэгдэнэ.
     */
    public void serveOneMinute() {
        if (current == null){
            current = cafe.serveNext();
            if (current == null){
                return;
        }
        minutesLeft = current.getServiceMinutes();
    }
    minutesLeft = minutesLeft - 1;
    if (minutesLeft == 0){
        served = served + 1;
        current = null;
    }
}

    /**
     * Нэг минут: магадлалаар хүн ирнэ, дарааллын уртыг тэмдэглэнэ, лангуу ажиллана.
     */
    public void step() {
        minute++;

        if (random.nextInt(100) < arrivalChance) {
            arrived++;
            cafe.join(randomCustomer("Uilchluulegch " + arrived));
        }

        int currentLine = cafe.getLineLength();
        if (currentLine > longestLine) {
            longestLine = currentLine;
        }

        serveOneMinute();
        minute++;
    }

    /**
     * minutes удаа step хийнэ.
     */
    public void run(int minutes) {
        for (int i = 0; i < minutes; i++) {
            step();
        }
    }
}