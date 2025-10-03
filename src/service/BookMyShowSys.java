package service;

import config.DataBaseConfig;

import javax.swing.plaf.nimbus.State;
import javax.xml.crypto.Data;
import javax.xml.transform.Result;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class BookMyShowSys {
    Scanner sc = new Scanner(System.in);
    int userId = -1;
    public int userId(String name, String phone){
        try{
            Connection con = DataBaseConfig.getConnection();
            PreparedStatement stmt = con.prepareStatement("select user_id from users\n" +
                    "where name = ? and phone = ?;");

            stmt.setString(1,name);
            stmt.setString(2,phone);

            ResultSet rs = stmt.executeQuery();
            if(rs.next()){
                userId = rs.getInt("user_id");
            }
            else{
                System.out.println("User not found!");
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }

        return userId;
    }

    public void userInfo(String name, String phone){
        try{
            Connection con = DataBaseConfig.getConnection();
            String query = "insert into users(name, phone) values\n" +
                    "(?, ?);";

            PreparedStatement stmt = con.prepareStatement(query);
            stmt.setString(1,name);
            stmt.setString(2,phone);

            stmt.executeUpdate();
        }
        catch (SQLException e){
            e.printStackTrace();
        }
    }

    public void displayMovies(String city){
        try{
            String query = "select distinct t.city, m.title, m.movie_id\n" +
                    "from movies m\n" +
                    "join shows s on s.movie_id = m.movie_id\n" +
                    "join theaters t on t.theater_id = s.theater_id\n" +
                    "where t.city = 'Agra'\n" +
                    "order by m.movie_id, m.title;";

            Connection con = DataBaseConfig.getConnection();
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            System.out.println("_________________________Available Movies___________________________");

            while(rs.next()){
                System.out.println(rs.getInt("movie_id")+". "+rs.getString("title"));
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }

    void displayTheater(int movieId){

        try{
            Connection con = DataBaseConfig.getConnection();
            String query = "select distinct s.show_id, s.movie_id, t.theater_id, t.name, s.timing, s.available_seats \n" +
                    "from shows s\n" +
                    "join theaters t on s.theater_id = t.theater_id\n" +
                    "where s.movie_id = "+movieId+"\n" +
                    "order by s.show_id;";

            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            System.out.println("-------------------Available Theater____________________");

            System.out.println("Id  | Theater Name     | Timing   | Available Seats");
            while(rs.next()){
                System.out.println(rs.getInt("show_id")+"    | "+rs.getString("name")+
                                    "          | "+rs.getString("timing")+
                                    "    | "+rs.getInt("available_seats"));
            }

        }
        catch (SQLException e){
            e.printStackTrace();
        }

    }

    void displaySeat(String name, int showId){
        try{
            Connection con = DataBaseConfig.getConnection();
            PreparedStatement stmt = con.prepareStatement("select s.seat_number\n" +
                    "from seat s\n" +
                    "join shows sh on sh.show_id = s.show_id\n" +
                    "join movies m on m.movie_id = sh.movie_id\n" +
                    "where sh.show_id = ?\n" +
                    "order by s.price;");
            stmt.setInt(1,showId);
            ResultSet rs = stmt.executeQuery();

            System.out.println("Available Seats are Classic, Prime, Premium Recliner");
            int inc = 0;
            while(rs.next()){
                if(inc % 4 == 0) System.out.println();
                System.out.print(rs.getString("seat_number")+", ");
                inc++;
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }

    }

    void bookTicket(int showId, int userId, List<String> selectedSeats){
        try{
            Connection con = DataBaseConfig.getConnection();
            con.setAutoCommit(false);
            boolean alreadyBookedSeat = false;

            // check seat are available or not
            for(String seat : selectedSeats){
                PreparedStatement stmt = con.prepareStatement("select is_booked from seat\n" +
                        "where show_id = ? and seat_number = ?;");
                stmt.setInt(1,showId);
                stmt.setString(2,seat);
                ResultSet rs = stmt.executeQuery();
                if(rs.next() && rs.getBoolean("is_booked")){
                    alreadyBookedSeat = true;
                    System.out.println("Seat "+seat+" is already booked. Choose another seat");
                    break;
                }
            }

            if(alreadyBookedSeat == true){
                System.out.println("Booking Failed! Some seat are already booked.");
                con.rollback();
                return;
            }

            for(String seat : selectedSeats){
                PreparedStatement stmt = con.prepareStatement("update seat set is_booked=true where seat_number = ? and show_id = ?");
                stmt.setString(1,seat);
                stmt.setInt(2,showId);
                stmt.executeUpdate();
            }

            double totalPrice = 0;
            for(String seat : selectedSeats){
                PreparedStatement stmt = con.prepareStatement("select price from seat\n" +
                        "where show_id = ? and seat_number = ?;");

                stmt.setInt(1,showId);
                stmt.setString(2,seat);
                ResultSet rs = stmt.executeQuery();

                if(rs.next()){
                    double seatPrice = rs.getDouble("price");
                    totalPrice += seatPrice;
                    System.out.println("Seat: "+seat+" Price: "+seatPrice);
                }
                else{
                    System.out.println("Seat: "+seat+" not found.");
                }
            }

            PreparedStatement stmt = con.prepareStatement("insert into bookings (user_id,show_id,seats_booked,total_price) values (?,?,?,?)");
            stmt.setInt(1,userId);
            stmt.setInt(2,showId);
            stmt.setString(3,String.join(",",selectedSeats));
            stmt.setDouble(4,totalPrice);

            stmt.executeUpdate();
            con.commit();
            System.out.println("Booking Successful,Seats: "+selectedSeats+" | Total Price: "+totalPrice);
        }
        catch(SQLException e){
            e.printStackTrace();
        }

    }

//    public static void main(String[] args) {
//        BookMyShowSys obj = new BookMyShowSys();
////        obj.displayMovies("Agra");
////        obj.displayTheater(1);
//        obj.displaySeat("Bhawna", 2);
////        List<String> l = new ArrayList<>();
////        l.add("A9");
////        l.add("A2");
////        obj.bookTicket(1,2,l);
//
////        obj.userInfo("Pappu", "9292929292");
//    }

}
