package edu.nachhilfe;

public abstract class Ticket {

    private final int ticketNummer;
    private final String fahrgastName;
    private final int anzahlZonen;

    public Ticket(
            int ticketNummer,
            String fahrgastName,
            int anzahlZonen
    ) {


        if (anzahlZonen < 1) {
            throw new IllegalArgumentException(
                    "Die Anzahl der Zonen muss mindestens 1 sein."
            );
        }


        if (fahrgastName == null) {
            throw new NullPointerException("Der Fahrgastname darf nicht null sein.");
        }

        this.ticketNummer = ticketNummer;
        this.fahrgastName = fahrgastName;
        this.anzahlZonen = anzahlZonen;
    }

    public int getTicketNummer() {
        return ticketNummer;
    }

    public String getFahrgastName() {
        return fahrgastName;
    }

    public int getAnzahlZonen() throws Exception {
        if (anzahlZonen < 1) {
            Exception e = new IllegalArgumentException("Zonenanzahl falsch");
            throw e;
        }
        return anzahlZonen;
    }

    public abstract double berechnePreis() throws Exception;
}