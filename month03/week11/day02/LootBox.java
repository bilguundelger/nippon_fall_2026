import java.util.Random;

public class LootBox {
    private Random rand;
    private int legendaryCount;
    private int totalOpens;

    public LootBox() {
        // TODO 1: rand болон тоолууруудыг эхлүүлнэ үү
        rand = new Random();
        legendaryCount = 0;
        totalOpens = 0;
    }

    public String openBox() {
        // TODO 2: totalOpens-ийг нэмэгдүүлж, rand.nextDouble() ашиглан
        // 60% "Энгийн сэлэм", 30% "Ховор бамбай", 10% "Домогт титэм" буцаана уу
        totalOpens = totalOpens + 1;
        double roll = rand.nextDouble();
        if (roll < 0.60) {
            return "Энгийн сэлэм";
        }
        if (roll < 0.90) {
            return "Ховор бамбай";
        }
        legendaryCount = legendaryCount + 1;
        return "Домогт титэм";
    }

    public int getLegendaryCount() {
        return legendaryCount;
    }

    public int getTotalOpens() {
        return totalOpens;
    }
}