public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }

    public static void main(String[] args) {
        // NORMAL CASES
        Artist a1 = new Artist("Aru Nova", "pop", 2018);
        check("Normal: Artist valid fields and isActiveIn",
                a1.getName().equals("Aru Nova")
                        && a1.getGenre().equals("pop")
                        && a1.getDebutYear() == 2018
                        && a1.isActiveIn(2020));

        Song s1 = new Song("Skyline", a1, 185);
        s1.play();
        s1.play();
        boolean liked = s1.like();
        check("Normal: Song play, like, likeRate and duration",
                liked && s1.getPlays() == 2 && s1.getLikes() == 1
                        && s1.likeRate() == 0.5
                        && s1.duration().equals("3:05"));

        Playlist pl = new Playlist("Favorites", 5);
        Song s2 = new Song("Sunset", a1, 200);
        check("Normal: Playlist add, totalSeconds and moveUp",
                pl.add(s1) && pl.add(s2)
                        && pl.getCount() == 2
                        && pl.totalSeconds() == 385
                        && pl.moveUp(1)
                        && pl.get(0) == s2);

        Song removed = pl.remove(0);
        check("Normal: Playlist remove shifts remaining songs left",
                removed == s2 && pl.getCount() == 1 && pl.get(0) == s1);

        // BOUNDARY CASES
        Artist boundaryArtist = new Artist("Retro", "rock", 1900);
        check("Boundary: Artist debutYear 1900 and isActiveIn same year",
                boundaryArtist.getDebutYear() == 1900
                        && boundaryArtist.isActiveIn(1900)
                        && !boundaryArtist.isActiveIn(1899));

        Song edgeSong = new Song("Max", a1, 3600);
        edgeSong.play();
        boolean firstLike = edgeSong.like();
        boolean secondLike = edgeSong.like();
        check("Boundary: Song max seconds 3600 and at most one like per play",
                edgeSong.getSeconds() == 3600 && edgeSong.duration().equals("60:00")
                        && firstLike && !secondLike && edgeSong.getLikes() == 1);

        Playlist tiny = new Playlist("Tiny", 1);
        tiny.add(s1);
        check("Boundary: Playlist capacity 1 rejects extra add and moveUp(0)",
                tiny.getCapacity() == 1 && !tiny.add(s2) && !tiny.moveUp(0));
        // INVALID CASES
        Artist invalidArtist = new Artist("   ", null, 2050);
        check("Invalid: Artist replaces blank/null/bad year with defaults",
                invalidArtist.getName().equals("Unknown artist")
                        && invalidArtist.getGenre().equals("other")
                        && invalidArtist.getDebutYear() == 0
                        && !invalidArtist.isActiveIn(2026));

        Song invalidSong = new Song("", null, -50);
        check("Invalid: Song replaces bad inputs and handles 0 plays",
                invalidSong.getTitle().equals("Untitled")
                        && invalidSong.getArtist().getName().equals("Unknown artist")
                        && invalidSong.getSeconds() == 0
                        && invalidSong.duration().equals("-:--")
                        && invalidSong.likeRate() == 0.0
                        && !invalidSong.like());

        Playlist badPl = new Playlist(null, 500);
        check("Invalid: Playlist caps capacity at 100, rejects null and bad index",
                badPl.getName().equals("New playlist")
                        && badPl.getCapacity() == 100
                        && !badPl.add(null)
                        && badPl.get(-1) == null
                        && badPl.remove(10) == null
                        && badPl.mostPlayed() == null);

        Song[] copy = pl.getSongs();
        copy[0] = null;
        check("Copy check: modifying getSongs() array does not change Playlist",
                copy.length == 1 && pl.get(0) == s1 && pl.getCount() == 1);

        System.out.println("\nSummary: " + passed + " passed, " + failed + " failed");
    }
}