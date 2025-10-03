package entity;

public class Movie {
    private int movieId;
    private String title;
    private String genre;
    private String lang;
    private int duration;

    public Movie(int movieId, String title, String genre, String lang, int duration) {
        this.movieId = movieId;
        this.title = title;
        this.genre = genre;
        this.lang = lang;
        this.duration = duration;
    }

    public int getmovieId() {
        return movieId;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public String getLang() {
        return lang;
    }

    public int getDuration() {
        return duration;
    }

    public void setmovieId(int movieId) {
        this.movieId = movieId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setLang(String lang) {
        this.lang = lang;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }
}
