package week4;

class Song {
    String title;
    String artist;

    Song(String t, String a) {
        this.title = t;
        this.artist = a;
    }

    void play() {
        System.out.println(title + " is playing... Artist: " + artist);
    }
}

class PopSong extends Song {

    PopSong(String t, String a) {
        super(t, a);
    }

    @Override
    void play() {
        System.out.println("POP SONG");
        super.play();
    }
}

class RockSong extends Song {

    RockSong(String t, String a) {
        super(t, a);
    }

    @Override
    void play() {
        System.out.println("ROCK SONG");
        super.play();
    }
}

class JazzSong extends Song {

    JazzSong(String t, String a) {
        super(t, a);
    }

    @Override
    void play() {
        System.out.println("JAZZ SONG");
        super.play();
    }
}

public class MusicApp {
    public static void main(String[] args) {

        Song[] songs = {
            new PopSong("Billie Jean", "Michael Jackson"),
            new RockSong("Babydoll", "Dominic Fike"),
            new JazzSong("Fly me to the Moon", "Frank Sinatra")
        };

        for (Song s : songs) {
            s.play();
            System.out.println();
        }
    }
}