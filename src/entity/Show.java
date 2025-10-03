package entity;

public class Show {
    private int showId;
    private int movieId;
    private int theaterId;
    private String timing;
    private int available_seat;

    public Show(int showId, int movieId, int theaterId, String timing, int available_seat) {
        this.showId = showId;
        this.movieId = movieId;
        this.theaterId = theaterId;
        this.timing = timing;
        this.available_seat = available_seat;
    }

    public int getshowId() {
        return showId;
    }

    public int getmovieId() {
        return movieId;
    }

    public int gettheaterId() {
        return theaterId;
    }

    public String getTiming() {
        return timing;
    }

    public int getAvailable_seat() {
        return available_seat;
    }

    public void setshowId(int showId) {
        this.showId = showId;
    }

    public void setmovieId(int movieId) {
        this.movieId = movieId;
    }

    public void settheaterId(int theaterId) {
        this.theaterId = theaterId;
    }

    public void setTiming(String timing) {
        this.timing = timing;
    }

    public void setAvailable_seat(int available_seat) {
        this.available_seat = available_seat;
    }
}
