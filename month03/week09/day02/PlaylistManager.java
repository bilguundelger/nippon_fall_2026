import java.util.ArrayList;
/**
 * Write a description of class PlaylistManager here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.ArrayList;

public class PlaylistManager {
    private ArrayList<Song> tracks;

    public PlaylistManager() {

        this.tracks = new ArrayList<>();
    }

    public void addTrack(Song s) {

        if (s != null) {
            tracks.add(s);
        }
    }

    public ArrayList<Song> getSongsByArtist(String artist) {

        ArrayList<Song> result = new ArrayList<>();
        if (artist == null) {
            return result;
        }

        for (Song s : tracks) {
            if (s.getArtist().equals(artist)) {
                result.add(s);
            }
        }
        return result;
    }

    public int removeShortSongs(int minSeconds) {

        int removedCount = 0;
        for (int i = tracks.size() - 1; i >= 0; i--) {
            if (tracks.get(i).getSeconds() < minSeconds) {
                tracks.remove(i);
                removedCount++;
            }
        }
        return removedCount;
    }
}