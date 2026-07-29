package edu.nachhilfe;

public class Tagesticket extends Ticket {

    private static final double GRUNDPREIS = 7.00;
    private static final double PREIS_PRO_WEITERE_ZONE = 2.00;

    public Tagesticket(
            int ticketNummer,
            String fahrgastName,
            int anzahlZonen
    ) {
        super(ticketNummer, fahrgastName, anzahlZonen);
    }

    @Override
    public double berechnePreis() throws Exception {
        int weitereZonen = getAnzahlZonen() - 1;

        return GRUNDPREIS
                + weitereZonen * PREIS_PRO_WEITERE_ZONE;
    }
}