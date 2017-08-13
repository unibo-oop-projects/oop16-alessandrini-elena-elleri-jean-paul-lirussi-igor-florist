package model;

import java.time.Period;

/**
 * implements plant Genziana.
 */
public class Genziana extends PlantImp {


    private static final int FIORITURA = 5; //giorni di fioritura

    private static final String NAME = "Genziana";
    private static final Color COLORE = Color.BLUE;
    private static final String PATHDESCRIPTION = "res/des-gar.txt"; // descrizione da file
    private static final String IMAGEDESCRIPTION = "res/des-gar.txt"; // immagine da file
    private static final Period BTIME = Period.ofDays(FIORITURA);


    /**
     * serial number.
     */
    private static final long serialVersionUID = -7621827224672334219L;



    /**
     * costruttore.
     */
    public Genziana() {
        super(NAME, COLORE, PATHDESCRIPTION, IMAGEDESCRIPTION, BTIME);
    }
}
