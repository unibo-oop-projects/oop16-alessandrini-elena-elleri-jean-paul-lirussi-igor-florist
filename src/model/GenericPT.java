package model;

import java.time.Period;

/**
 * implements generic plant.
 */
public class GenericPT extends PlantImpl {


    private static final int FIORITURA = 7; //giorni di fioritura

    private static final String NAME = "Pianta generica";
    private static final Color COLORE = Color.GREEN;
    private static final String PATHDESCRIPTION = "res/des-gar.txt"; // description from file
    private static final String IMAGEDESCRIPTION = "res/des-gar.txt"; // image form file
    private static final Period BTIME = Period.ofDays(FIORITURA);


    /**
     * serial number.
     */
    private static final long serialVersionUID = -7621827224672334219L;



    /**
     * costruttore.
     */
    public GenericPT() {
        super(NAME, COLORE, PATHDESCRIPTION, IMAGEDESCRIPTION, BTIME);
    }
}
