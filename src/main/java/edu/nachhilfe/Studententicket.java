package edu.nachhilfe;

public class Studententicket extends Ticket {

    private static final double GRUNDPREIS = 2.50;
    private static final double PREIS_PRO_WEITERE_ZONE = 1.20;
    private static final double RABATT = 0.30;

    public Studententicket(
            int ticketNummer,
            String fahrgastName,
            int anzahlZonen
    ) {
        super(ticketNummer, fahrgastName, anzahlZonen);
    }

    @Override
    public double berechnePreis() throws Exception {
        int weitereZonen = getAnzahlZonen() - 1;

        double normalpreis =
                GRUNDPREIS
                        + weitereZonen * PREIS_PRO_WEITERE_ZONE;

        return normalpreis * (1 - RABATT);
    }
}