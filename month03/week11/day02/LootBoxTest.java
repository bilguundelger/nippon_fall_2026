import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class LootBoxTest {

    @Test
    public void testInitialState() {
        LootBox box = new LootBox();
        assertEquals(0, box.getTotalOpens());
        assertEquals(0, box.getLegendaryCount());
    }

    @Test
    public void testOpenBoxReturnsValidReward() {
        // TODO: LootBox объект үүсгэж, openBox() методыг 200 удаа дуудна уу.
        LootBox box = new LootBox();
        int manualLegendary = 0;

        for (int i = 0; i < 200; i++) {
            String reward = box.openBox();
            assertNotNull(reward);
            assertTrue(
            reward.equals("Энгийн сэлэм") ||
            reward.equals("Ховор бамбай") ||
            reward.equals("Домогт титэм")
            );
            // "Домогт титэм" унасан тоо нь getLegendaryCount()-тэй тэнцүү эсэхийг,

            if (reward.equals("Домогт титэм")) {
                manualLegendary++;
            }
        }
        // мөн getTotalOpens() == 200 болсныг шалгана уу.

        assertEquals(manualLegendary, box.getLegendaryCount());
        assertEquals(200, box.getTotalOpens());
    }
}