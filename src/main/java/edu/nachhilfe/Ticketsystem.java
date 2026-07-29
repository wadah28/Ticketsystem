package edu.nachhilfe;

import java.util.ArrayList;
import java.util.List;

public class Ticketsystem {

    public static void main(String[] args) throws Exception {

        List<Ticket> tickets = new ArrayList<>();
        Ticket et = new Einzelticket(121 ,"sdsc" ,1);

        tickets.add(
                new Einzelticket(
                        1001,
                        null,
                        1
                )
        );

        tickets.add(
                new Tagesticket(
                        1002,
                        "Mariam",
                        3
                )
        );

        tickets.add(
                new Studententicket(
                        1003,
                        "Lukas",
                        3
                )
        );

        tickets.add(
                new Einzelticket(
                        1004,
                        "Sara",
                        1
                )
        );

        for (Ticket ticket : tickets) {
            System.out.println(
                    "Ticketnummer: "
                            + ticket.getTicketNummer()
            );

            System.out.println(
                    "Fahrgast: "
                            + ticket.getFahrgastName()
            );

            System.out.println(
                    "Ticketart: "
                            + ticket.getClass().getSimpleName()
            );

            System.out.println(
                    "Zonen: "
                            + ticket.getAnzahlZonen()
            );

            System.out.printf(
                    "Preis: %.2f €%n",
                    ticket.berechnePreis()
            );

            System.out.println("--------------------");
        }
    }
}