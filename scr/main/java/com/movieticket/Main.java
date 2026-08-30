package com.movieticket;

import com.movieticket.dao.*;
import com.movieticket.model.*;
import com.movieticket.service.BookingService;
import java.sql.SQLException;
import java.util.*;

public class Main {
    static Scanner sc=new Scanner(System.in);
    static MovieDAO movieDAO=new MovieDAO();
    static ShowDAO showDAO=new ShowDAO();
    static BookingService service=new BookingService();

    public static void main(String[] args) {
        System.out.println("\n==============================================");
        System.out.println("      MOVIE TICKET BOOKING MANAGEMENT");
        System.out.println("==============================================");
        while(true) {
            System.out.println("\n1. View Movies\n2. View Shows\n3. View Seats\n4. Book Ticket\n5. View Bookings\n6. Cancel Booking\n0. Exit");
            int choice=readInt("Enter choice: ");
            try {
                switch(choice) {
                    case 1 -> movies();
                    case 2 -> shows();
                    case 3 -> seats();
                    case 4 -> book();
                    case 5 -> bookings();
                    case 6 -> cancel();
                    case 0 -> { System.out.println("Thank you!"); return; }
                    default -> System.out.println("Invalid choice.");
                }
            } catch(SQLException|IllegalArgumentException e) {
                System.out.println("Error: "+e.getMessage());
            }
        }
    }

    static void movies() throws SQLException {
        System.out.println("\nID  Title                     Genre              Language Rating");
        movieDAO.findAll().forEach(System.out::println);
    }

    static void shows() throws SQLException {
        System.out.println("\nID   Movie                     Date         Time       Screen     Price");
        for(Show s:showDAO.findAll())
            System.out.printf("%-4d %-25s %-12s %-10s %-10s ₹%.2f%n",
                s.getShowId(),s.getMovieTitle(),s.getShowDate(),s.getShowTime(),
                s.getScreenName(),s.getTicketPrice());
    }

    static void seats() throws SQLException {
        int id=readInt("Enter show ID: ");
        for(Seat s:service.getSeats(id))
            System.out.printf("%s [%s]  ",s.getSeatNumber(),s.getStatus());
        System.out.println();
    }

    static void book() throws SQLException {
        shows();
        int showId=readInt("\nEnter show ID: ");
        Show show=service.getShow(showId);
        if(show==null){System.out.println("Show not found.");return;}

        List<Seat> seats=service.getSeats(showId);
        System.out.println("\nAvailable seats:");
        seats.stream().filter(s->"AVAILABLE".equals(s.getStatus()))
             .forEach(s->System.out.print(s.getSeatNumber()+" "));
        System.out.println();

        String no=readText("Enter seat number: ").toUpperCase();
        Seat selected=seats.stream().filter(s->s.getSeatNumber().equalsIgnoreCase(no))
                           .findFirst().orElse(null);
        if(selected==null||!"AVAILABLE".equals(selected.getStatus())){
            System.out.println("Invalid or unavailable seat."); return;
        }

        String name=readText("Customer name: ");
        String phone=readText("Customer phone: ");
        int id=service.book(name,phone,showId,selected.getSeatId());

        System.out.println("\n========== BOOKING CONFIRMED ==========");
        System.out.println("Booking ID : "+id);
        System.out.println("Customer   : "+name);
        System.out.println("Movie      : "+show.getMovieTitle());
        System.out.println("Seat       : "+selected.getSeatNumber());
        System.out.println("Show       : "+show.getShowDate()+" "+show.getShowTime());
        System.out.printf("Amount     : ₹%.2f%n",show.getTicketPrice());
        System.out.println("========================================");
    }

    static void bookings() throws SQLException {
        List<Booking> list=service.getBookings();
        if(list.isEmpty()){System.out.println("No bookings found.");return;}
        System.out.println("\nID   Customer            Movie                 Seat   Status");
        for(Booking b:list)
            System.out.printf("%-4d %-19s %-21s %-6s %s%n",
                b.getBookingId(),b.getCustomerName(),b.getMovieTitle(),
                b.getSeatNumber(),b.getStatus());
    }

    static void cancel() throws SQLException {
        service.cancel(readInt("Enter booking ID: "));
        System.out.println("Booking cancelled and seat released.");
    }

    static int readInt(String msg) {
        while(true) {
            try { System.out.print(msg); return Integer.parseInt(sc.nextLine().trim()); }
            catch(NumberFormatException e){System.out.println("Enter a valid number.");}
        }
    }

    static String readText(String msg) {
        System.out.print(msg); return sc.nextLine().trim();
    }
}
