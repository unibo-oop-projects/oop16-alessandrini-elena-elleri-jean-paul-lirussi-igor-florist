package model;

import java.time.Period;

/**
 * implements plant Orchidea.
 */
public class Orchidea extends PlantImp {


    private static final int FIORITURA = 27; //giorni di fioritura

    private static final String NAME = "Orchidea";
    private static final Color COLORE = Color.PURPLE;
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
    public Orchidea() {
        super(NAME, COLORE, PATHDESCRIPTION, IMAGEDESCRIPTION, BTIME);
    }
}
