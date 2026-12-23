public class Main {
    public static void main(String[] args) {
        // 2 artists and 4 songs
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        Artist steppe = new Artist("Steppe Echo", "rock", 2012);

        Song s1 = new Song("Zhanel", aru, 185);
        Song s2 = new Song("Winter Road", aru, 210); // same artist object as s1
        Song s3 = new Song("Night Train", steppe, 240);
        Song s4 = new Song("Golden Field", steppe, 199);

        // invalid data is stored as unknown
        System.out.println("--- Invalid input ---");
        Artist badArtist = new Artist("  ", null, 1800);
        Song badSong = new Song("", null, -5);
        System.out.println(badArtist);
        System.out.println(badSong);

        // two playlists share the song s1
        Playlist study = new Playlist("Study", 10);
        study.add(s1);
        study.add(s2);
        study.add(s3);

        Playlist road = new Playlist("Road trip", 5);
        road.add(s4);
        road.add(s1);

        study.playAll();
        study.playAll();
        road.playAll();

        s1.like();
        s1.like();
        s3.like();

        System.out.println();
        System.out.println("--- Reports ---");
        study.printReport();
        road.printReport();

        System.out.println();
        System.out.println("--- Shared song ---");
        System.out.println("Plays in Study: " + study.get(0).getPlays());
        System.out.println("Plays in Road trip: " + road.get(1).getPlays());
        System.out.println("Same object: " + (study.get(0) == road.get(1)));

        System.out.println();
        System.out.println("--- moveUp, remove, mostPlayed ---");
        study.moveUp(2);
        System.out.println("After moveUp(2):");
        study.printReport();
        System.out.println("Removed: " + study.remove(0));
        study.printReport();
        System.out.println("Most played: " + study.mostPlayed());

        System.out.println();
        System.out.println("--- getSongs() returns a copy ---");
        Song[] copy = study.getSongs();
        copy[0] = null;
        System.out.println("copy[0]: " + copy[0]);
        System.out.println("study.get(0): " + study.get(0));
    }
}
