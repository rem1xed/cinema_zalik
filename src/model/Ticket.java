package model;

import model.enums.TicketStatus;

public class Ticket {
    private Session session;
    private Integer seatNumber;
    private Integer price;
    private TicketStatus status;

    public Ticket(Session session, Integer seatNumber, Integer price, TicketStatus status) {
        this.session = session;
        this.seatNumber = seatNumber;
        this.price = price;
        this.status = status;
    }
}
