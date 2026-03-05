class Spotify {

    static String songNames[] = {
        "Shape of You",
        "Blinding Lights",
        "Perfect",
        "Let Me Down Slowly",
        "Believer",
        "Senorita",
        "Love Story",
        "Happier",
        "Closer",
        "Levitating"
    };

    public static void getSongNames() {
        System.out.println("getSongNames invoked");

        for(String song : songNames) {
            System.out.println(song);
        }

        System.out.println("end of getSongNames");
    }
}