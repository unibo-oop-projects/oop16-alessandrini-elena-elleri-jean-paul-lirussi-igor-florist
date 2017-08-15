package model;

import java.time.LocalDate;

/**
 * class for people, is abstract.
 */
public abstract class PersonaImpl implements Persona {

    private final String name;
    private final String surname;
    private final String fc;
    private final LocalDate date;

    /**
     * 
     * @param name name of person
     * @param surname surname of person
     * @param cf fiscal code of person
     * @param date birth date of person
     */
    public PersonaImpl(final String name, final String surname, final String cf, final LocalDate date) {
        super();
        this.name = name;
        this.surname = surname;
        this.fc = cf;
        this.date = date;
    }

    @Override
    public String getName() {
        return this.name;
    }


    @Override
    public String getSurname() {
        return this.surname;
    }


    @Override
    public String getFc() {
        return this.fc;
    }


    @Override
    public LocalDate getBirthDate() {
        return this.date;
    }

    @Override
    public int getAge() {
        return date.until(LocalDate.now()).getYears();
    }

}
