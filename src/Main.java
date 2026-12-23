public class Main {
    public static void main(String[] args) {
        Artist a1 = new Artist("Kdot", "hip-hop", 2018);
        Artist a2 = new Artist("MJ", "pop", 2021);

        Song s1 = new Song("Real", a1, 340);
        Song s2 = new Song("Sing about me, I am dying of thirst", a1, 800);
        Song s3 = new Song("Heaven can wait", a2, 195);
        Song s4 = new Song("Beat it", a2, 240);

        System.out.println("=== Invalid Objects ===");
        Artist invalidArtist = new Artist("   ", null, 2050);
        Song invalidSong = new Song("", null, -10);
        System.out.println("Invalid artist: " + invalidArtist);
        System.out.println("Invalid song:   " + invalidSong);
        System.out.println();

        Playlist p1 = new Playlist("Favourite music", 5);
        Playlist p2 = new Playlist("Workout Mix", 5);

        p1.add(s1);
        p1.add(s2);
        p1.add(s3);

        p2.add(s1);
        p2.add(s4);

        p1.playAll();
        p1.playAll();
        p2.playAll();

        s1.like();
        s1.like();
        s2.like();
        s3.like();

        System.out.println("=== Playlist 1 Report ===");
        p1.printReport();
        System.out.println();

        System.out.println("=== Playlist 2 Report ===");
        p2.printReport();
        System.out.println();

        System.out.println("=== Shared Song Proof ===");
        System.out.println("Plays of s1 in p1: " + p1.get(0).getPlays());
        System.out.println("Plays of s1 in p2: " + p2.get(0).getPlays());
        System.out.println("Same object (==): " + (p1.get(0) == p2.get(0)));
        System.out.println();

        System.out.println("=== Playlist Operations (moveUp, remove, mostPlayed) ===");
        System.out.println("Most played in p1: " + p1.mostPlayed());
        System.out.println("moveUp(2) in p1: " + p1.moveUp(2));
        System.out.println("Removed index 1 from p1: " + p1.remove(1));
        System.out.println();
        p1.printReport();
        System.out.println();

        System.out.println("=== Defensive Copy Proof ===");
        Song[] copy = p1.getSongs();
        copy[0] = null;
        System.out.println("After setting copy[0] = null:");
        System.out.println("copy[0] = " + copy[0]);
        System.out.println("p1.get(0) = " + p1.get(0));
    }
}