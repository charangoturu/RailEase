package com.railease.app;

import com.railease.model.Train;
import com.railease.service.BookingService;
import com.railease.service.TrainService;
import com.railease.service.UserService;
import com.railease.model.User;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Scanner;


public class App {

    private static final Scanner sc = new Scanner(System.in);
    private static final UserService userService = new UserService();
    private static final TrainService trainService = new TrainService();
    private static User loggedInUser = null;

    public static void main(String[] args) {

        System.out.println("=== RailEase User Module ===");
        while(true){
            System.out.println("\n1. Sign Up\n2. Login\n3. Train Management\n4. Book Train \n5. View My Bookings\n6. Logout\n7. Exit");
            System.out.print("choose Option: ");
            int choice = readInt();
            sc.nextLine();

            switch (choice){
                case 1 -> signUp();
                case 2 -> {
                    System.out.print("Enter email: ");
                    String email = sc.nextLine();
                    System.out.print("Enter password: ");
                    String password = sc.nextLine();

                    User user = userService.login(email, password);

                    if(user != null){
                        loggedInUser = user;   // ✅ **THIS LINE IS WHAT WE NEEDED**
                        System.out.println("Welcome, " + loggedInUser.getName() + "!");
                    } else {
                        System.out.println("Invalid credentials!");
                    }
                }
                case 3 -> {
                    if(loggedInUser == null) System.out.println("Please login first!");
                    else trainMenu();
                }
                case 4 -> {
                    if (loggedInUser == null) System.out.println("Please login first!");
                    else bookTrain();
                }
                case 5 -> {
                    if(loggedInUser == null) System.out.println("Please login first!");
                    else viewMyBookings();
                }
                case 6 -> {loggedInUser = null; System.out.println("Logged out.");}
                case 7 -> {System.out.println("Exit."); System.exit(0);}
                default -> System.out.println("Invalid Option.");
            }
        }
    }

    public static void signUp(){
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter email: ");
        String email = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        boolean success = userService.register(name, email, password);
        System.out.println(success ? "Register Success!" : "Register Failed!");
    }

    private static void login(){
        System.out.print("Enter email: ");
        String email = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        User user = userService.login(email, password);
        if(user != null){
            System.out.println("Welcome, " + user.getName()+"!");
        }else{
            System.out.println("Invalid credentials!");
        }
    }

    private static void trainMenu(){
        if(loggedInUser == null){
            System.out.println("Please Login as admin or user to manage/view trains.");
            return;
        }
        while(true){
            System.out.println("\n--- Train Menu ---");
            System.out.println("1. Add Train (Admin)\n2. List All Trains\n3. Search Trains\n4. Delete Train (Admin)\n5. Back");
            System.out.print("choose Option: ");
            int opt = readInt();
            switch (opt){
                case 1 -> addTrain();
                case 2 -> listTrains();
                case 3 -> searchTrains();
                case 4 -> deleteTrain();
                case 5 -> {return;}
                default -> System.out.println("Invalid Option.");
            }
        }
    }

    private static void addTrain(){
        System.out.print("Enter Train name: ");
        String name = sc.nextLine();
        System.out.print("source: ");
        String src =  sc.nextLine();
        System.out.print("destination: ");
        String dest =  sc.nextLine();
        System.out.print("Travel Date (YYYY-MM-DD): )");
        LocalDate date = LocalDate.parse(sc.nextLine().trim());
        System.out.print("Departure Time (HH:MM): ");
        LocalTime time = LocalTime.parse(sc.nextLine().trim());
        System.out.print("Price: ");
        double price = Double.parseDouble(sc.nextLine().trim());
        System.out.print("Seats Available: ");
        int seats = Integer.parseInt(sc.nextLine().trim());

        Train t = new Train(name, src, dest, date, time, price, seats);
        boolean ok = trainService.addTrain(t);
        System.out.println(ok ? "Train added successfully!" : "Failed to add train!");
    }

    private static void listTrains(){
        List<Train> trains = trainService.getAllTrains();
        if(trains.isEmpty()) System.out.println("No trains available!");
        else trains.forEach(System.out::println);
    }

    public static void searchTrains(){
        System.out.print("source: ");
        String src = sc.nextLine();
        System.out.print("destination: ");
        String dest = sc.nextLine();
        List<Train> trains = trainService.searchTrains(src, dest);
        if(trains.isEmpty()) System.out.println("No trains found!");
        else trains.forEach(System.out::println);
    }

    public static void deleteTrain(){
        System.out.print("Enter Train id to delete: ");
        int id = readInt();
        boolean ok = trainService.deleteTrain(id);
        System.out.println(ok ? "Train deleted successfully!" : "Failed to delete train!");
    }

    private static void bookTrain() {
        System.out.print("Enter Train ID to book: ");
        int trainId = readInt();
        System.out.print("Enter number of seats: ");
        int seats = readInt();

        boolean ok = new com.railease.service.BookingService().bookSeats(loggedInUser.getId(), trainId, seats);
        System.out.println(ok ? "Booking successful!" : "Booking failed!");
    }

    public static void viewMyBookings(){
        List<String> bookings = new BookingService().getUserBookings(loggedInUser.getId());
        System.out.println("\n=== My Bookings ===");
        if(bookings.isEmpty()) System.out.println("No Bookings found!");
        bookings.forEach(System.out::println);
    }


    //safe integer read helper
    public static int readInt(){
        while(true){
            String line = sc.nextLine().trim();
            if(!line.isEmpty()) {
                try {
                    return Integer.parseInt(line);
                } catch (Exception ignored) {}
            }
            System.out.print("Enter a valid number: ");
        }
    }
}
