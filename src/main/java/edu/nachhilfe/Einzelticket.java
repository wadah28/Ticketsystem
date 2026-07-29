package edu.nachhilfe;

public class Einzelticket extends Ticket {

    private static final double GRUNDPREIS = 2.50;
    private static final double PREIS_PRO_WEITERE_ZONE = 1.20;

    public Einzelticket(int ticketNummer,String fahrgastName,int anzahlZonen
    ) {
        super(ticketNummer, fahrgastName, anzahlZonen);
    }

    @Override
    public double berechnePreis() throws Exception {
        int weitereZonen = getAnzahlZonen() - 1;
        return GRUNDPREIS + weitereZonen * PREIS_PRO_WEITERE_ZONE;
    }
}