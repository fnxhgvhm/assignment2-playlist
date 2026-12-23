public class LabTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {
        Artist aru = new Artist("Aru Nova", "pop", 2018);

        // normal
        Song a = new Song("A", aru, 185);
        a.play();
        check("1. play", a.getPlays() == 1);
        check("2. like after play", a.like() && a.getLikes() == 1);
        check("3. duration", a.duration().equals("3:05"));

        Playlist list = new Playlist("test", 5);
        Song b = new Song("B", aru, 100);
        list.add(a);
        list.add(b);
        check("4. add two", list.getCount() == 2);
        check("5. total seconds", list.totalSeconds() == 285);

        // boundary
        check("6. second like without play", a.like() == false);
        check("7. debut year 1900", new Artist("x", "y", 1900).getDebutYear() == 1900);
        check("8. length 3600", new Song("x", aru, 3600).getSeconds() == 3600);
        check("9. length 3601", new Song("x", aru, 3601).getSeconds() == 0);
        check("10. capacity 101", new Playlist("x", 101).getCapacity() == 100);

        Playlist small = new Playlist("small", 1);
        small.add(a);
        check("11. full playlist", small.add(b) == false);

        // invalid
        check("12. blank name", new Artist(" ", "pop", 2000).getName().equals("Unknown artist"));
        check("13. null artist", new Song("x", null, 10).getArtist().getName().equals("Unknown artist"));
        check("14. add null", list.add(null) == false);
        check("15. add duplicate", list.add(a) == false);
        check("16. get -5", list.get(-5) == null);
        check("17. moveUp 0", list.moveUp(0) == false);

        // copy
        Song[] copy = list.getSongs();
        copy[0] = null;
        check("18. getSongs returns a copy", list.get(0) == a);

        System.out.println("passed: " + passed + ", failed: " + failed);
    }
}
