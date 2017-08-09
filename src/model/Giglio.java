package model;

import java.time.Period;

/**
 * implements plant giglio.
 */
public class Giglio extends PlantImp {


    private static final int FIORITURA = 3; //giorni di fioritura

    private static final String NAME = "Giglio";
    private static final Color COLORE = Color.ORANGE;
    private static final String DESCRIPTION = "giglioarancio"; //aggiungere descrizione da file
    private static final Period BTIME = Period.ofDays(FIORITURA);


    /**
     * serial number.
     */
    private static final long serialVersionUID = -7621827224672334219L;



    /**
     * costruttore.
     */
    public Giglio() {
        super(NAME, COLORE, DESCRIPTION, BTIME);
    }
}
