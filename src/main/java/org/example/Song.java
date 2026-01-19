package org.example;

public class Song {

    private final String artist;
    private final String release_year;
    private final String album;
    private final String title;

    public Song(String artist, String release_year, String album, String title) {
        this.artist = artist;
        this.release_year = release_year;
        this.album = album;
        this.title = title;
    }

    public String getArtist() {
        return artist;
    }

    public String getRelease_year() {
        return release_year;
    }

    public String getAlbum() {
        return album;
    }

    public String getTitle() {
        return title;
    }


}
