// package com.railway.service;

// import com.railway.model.Ticket;
import java.util.*;

public class BookingService {

    private ArrayList<Ticket> tickets = new ArrayList<>();
    private int ticketCounter = 1001;

    public void bookTicket(Scanner sc) {

        System.out.print("Passenger Name: ");
        String name = sc.nextLine();

        System.out.print("Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Source: ");
        String source = sc.nextLine();

        System.out.print("Destination: ");
        String destination = sc.nextLine();

        Ticket t = new Ticket(ticketCounter++, name, age, source, destination);
        tickets.add(t);

        System.out.println("Ticket booked successfully!");
        System.out.println("Ticket ID: " + t.getTicketId());
    }

    public void viewTickets() {
        if (tickets.isEmpty()) {
            System.out.println("No tickets booked.");
            return;
        }

        System.out.println("\nID\tName\tAge\tFrom\tTo");
        for (Ticket t : tickets) {
            t.display();
        }
    }

    public void cancelTicket(Scanner sc) {
        System.out.print("Enter Ticket ID to cancel: ");
        int id = sc.nextInt();

        Iterator<Ticket> it = tickets.iterator();
        while (it.hasNext()) {
            Ticket t = it.next();
            if (t.getTicketId() == id) {
                it.remove();
                System.out.println("Ticket cancelled successfully.");
                return;
            }
        }
        System.out.println("Ticket ID not found.");
    }
}
