import java.util.Random;

public class DeckShuffler {
    private String[] items;
    private int nextIndex;
    private Random rand;

    public DeckShuffler(String[] sourceItems) {
        // TODO 1: sourceItems массивыг хуулж items-д хадгална, nextIndex = 0, rand = new Random()
        if (sourceItems == null) {
            items = new String[0];
        } else {
            items = new String[sourceItems.length];
            for (int i = 0; i < sourceItems.length; i++) {
                items[i] = sourceItems[i];
            }
        }
        nextIndex = 0;
        rand = new Random();
    }

    public void shuffle() {
        // TODO 2: Fisher-Yates алгоритмаар items массивыг хольж, nextIndex = 0 болгоно уу
        // Санамж: i нь items.length - 1 ээс 1 хүртэл ухарна, j = rand.nextInt(i + 1)
        for (int i = items.length - 1; i >= 1; i--) {
            int j = rand.nextInt(i + 1);
            String temp = items[i];
            items[i] = items[j];
            items[j] = temp;
        }
        nextIndex = 0;
    }

    public String drawNext() {
        // TODO 3: nextIndex < items.length бол тухайн элементийг буцааж nextIndex-ийг нэмнэ
        if (nextIndex < items.length) {
            String card = items[nextIndex];
            nextIndex = nextIndex + 1;
            return card;
        }
        return null;
    }

    public int getRemainingCount() {
        return items.length - nextIndex;
    }
}