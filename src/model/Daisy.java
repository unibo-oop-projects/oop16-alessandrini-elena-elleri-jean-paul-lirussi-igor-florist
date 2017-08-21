package model;

import java.time.Period;

/**
 * implements plant Margherita.
 */
public class Daisy extends PlantImpl {


    private static final int FIORITURA = 8; //giorni di fioritura

    private static final String NAME = "Margherita";
    private static final Color COLORE = Color.WHITE;
    private static final String PATHDESCRIPTION = "res/model.descriptions/des-rose.txt"; // descrizione da file
    private static final String IMAGEDESCRIPTION = "res/model.images/img-rose.jpg"; // immagine da file
    private static final Period BTIME = Period.ofDays(FIORITURA);
    private final int pos;

    /**
     * serial number.
     */
    private static final long serialVersionUID = -7621827224672334219L;

    /**
     * costruttore.
     */
    public Daisy(int pos) {
        super(NAME, COLORE, PATHDESCRIPTION, IMAGEDESCRIPTION, BTIME);
        this.pos = pos;
    }
    
    /**
     * 
     * @return
     */
    public int getPosition() {
        return this.pos;
    }
}
