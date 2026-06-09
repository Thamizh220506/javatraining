import java.util.*;

public class PlaylistManager {
    public static void main(String args[]) {
        LinkedList<String> songs = new LinkedList<>();

        songs.add("Song1");
        songs.add("Song2");
        songs.add("Song3");

        songs.remove("Song2");

        System.out.println(songs);
    }
}