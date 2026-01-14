// package com.railway.model;

public class Ticket {

    private int ticketId;
    private String passengerName;
    private int age;
    private String source;
    private String destination;

    public Ticket(int ticketId, String passengerName, int age,
            String source, String destination) {
        this.ticketId = ticketId;
        this.passengerName = passengerName;
        this.age = age;
        this.source = source;
        this.destination = destination;
    }

    public int getTicketId() {
        return ticketId;
    }

    public void display() {
        System.out.println(ticketId + "\t" + passengerName + "\t" +
                age + "\t" + source + "\t" + destination);
    }
}
