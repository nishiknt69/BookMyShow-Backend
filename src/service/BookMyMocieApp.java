package service;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BookMyMocieApp {
    public static void main(String[] args) {
        BookMyShowSys mbs = new BookMyShowSys();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.next();
        System.out.print("Enter your PhoneNum: ");
        String phone = sc.next();

        mbs.userInfo(name, phone);

        System.out.print("Enter the city: ");
        String city = sc.next();

        System.out.println();
        mbs.displayMovies(city);

        System.out.print("Select the movie id: ");
        int movieId = sc.nextInt();

        System.out.println();
        mbs.displayTheater(movieId);

        System.out.println();
        System.out.println("Enter the TheaterId: ");
        int TheaterId = sc.nextInt();

        mbs.displaySeat(name, TheaterId);
        System.out.println();

        List<String> selectedSeats = new ArrayList<>();
        System.out.println();
        System.out.print("How many SEATS, You want to book: ");
        int totalSeat = sc.nextInt();
        for (int i = 0 ; i < totalSeat ; i++){
            System.out.println("Select your "+i+1+" seat: ");
            String seatSel = sc.next();

            selectedSeats.add(seatSel);
        }

        int userId = mbs.userId(name,phone);
        mbs.bookTicket(TheaterId,userId,selectedSeats);

    }
}
