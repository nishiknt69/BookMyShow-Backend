package entity;

public class Seat {
    private int seatId;
    private int showId;
    private String SeatNumber;
    private boolean isBooked;

    public Seat(int seatId, int showId, String seatNumber, boolean isBooked) {
        this.seatId = seatId;
        this.showId = showId;
        SeatNumber = seatNumber;
        this.isBooked = isBooked;
    }

    public int getSeatId() {
        return seatId;
    }

    public int getShowId() {
        return showId;
    }

    public String getSeatNumber() {
        return SeatNumber;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public void setSeatId(int seatId) {
        this.seatId = seatId;
    }

    public void setShowId(int showId) {
        this.showId = showId;
    }

    public void setSeatNumber(String seatNumber) {
        SeatNumber = seatNumber;
    }

    public void setBooked(boolean booked) {
        isBooked = booked;
    }
}
