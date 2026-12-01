

import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import org.junit.jupiter.api.Test;
public class PlaylistManagerTest {
 @Test

 public void testGetSongsByArtist() {
 PlaylistManager pm = new PlaylistManager();
 pm.addTrack(new Song("Улаанбаатарын үдэш", "Баяр", 210));
 pm.addTrack(new Song("Хайрын дуу", "Ану", 180));
 pm.addTrack(new Song("Салхи", "Баяр", 240));
 ArrayList<Song> bayarSongs = pm.getSongsByArtist(new
String("Баяр"));
 assertEquals(2, bayarSongs.size());
 }
 @Test
 public void testRemoveShortSongs() {
 // TODO: 45 сек, 30 сек, 180 сек урттай 3 дуу нэмээд
//removeShortSongs(60) дуудахад
 // 2 дуу устгагдаж (буцах утга 2), жагсаалтад зөвхөн 1 дуу үлдэхийг
//шалгана уу
 }
}