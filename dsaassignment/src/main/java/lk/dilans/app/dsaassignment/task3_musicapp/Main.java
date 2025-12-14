package lk.dilans.app.dsaassignment.task3_musicapp;

public class Main {
    public static void main(String[] args) {

        RecentSongPlayer recentSongs = new RecentSongPlayer();

        recentSongs.enqueue("Believer");
        recentSongs.enqueue("Perfect");
        recentSongs.enqueue("Shape of You");
        recentSongs.enqueue("Let Me Down Slowly");
        recentSongs.enqueue("Stay");

        System.out.println(recentSongs);

        System.out.println("Most Recent Song: " + recentSongs.getMostRecent() + "\n");

        System.out.println("Oldest entry removing when new song is added (Total > 10):");
        recentSongs.enqueue("Test Song 6");
        recentSongs.enqueue("Test Song 7");
        recentSongs.enqueue("Test Song 8");
        recentSongs.enqueue("Test Song 9");
        recentSongs.enqueue("Test Song 10");
        // 11th song triggers removal of "Believer" (Song 1)
        recentSongs.enqueue("Test Song 11");

        System.out.println(recentSongs);
    }
}
