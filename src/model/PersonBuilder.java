package model;

import java.time.LocalDate;

/**
 * builder for person.
 */
public class PersonBuilder {

    private String newname;
    private String newsurname;
    private String newcf;
    private LocalDate newdate;



    /**
     * 
     * @param n the name of the person
     * @return this
     */
    public PersonBuilder name(final String n) {
        this.newname = n;
        return this;
    }

    /**
     * 
     * @param sn the surname of the person.
     * @return this
     */
    public PersonBuilder surname(final String sn) {
        this.newsurname = sn;
        return this;
    }

    /**
     * 
     * @param cf the fiscal code of the person.
     * @return this
     */
    public PersonBuilder cf(final String cf) {
        this.newcf = cf;
        return this;
    }

    /**
     * 
     * @param date the born date of the person.
     * @return this
     */
    public PersonBuilder date(final LocalDate date) {
        this.newdate = date;
        return this;
    }

}
