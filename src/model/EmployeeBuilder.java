package model;

import java.time.LocalDate;

/**
 * builder for employee.
 */
public class EmployeeBuilder {

    private String newname;
    private String newsurname;
    private String newcf;
    private LocalDate newdate;



    /**
     * 
     * @param n the name of the person
     * @return this
     */
    public EmployeeBuilder name(final String n) {
        this.newname = n;
        return this;
    }

    /**
     * 
     * @param sn the surname of the person.
     * @return this
     */
    public EmployeeBuilder surname(final String sn) {
        this.newsurname = sn;
        return this;
    }

    /**
     * 
     * @param cf the fiscal code of the person.
     * @return this
     */
    public EmployeeBuilder cf(final String cf) {
        this.newcf = cf;
        return this;
    }

    /**
     * 
     * @param date the born date of the person.
     * @return this
     */
    public EmployeeBuilder date(final LocalDate date) {
        this.newdate = date;
        return this;
    }

    /**
     *  build for guest.
     * @return person
     */
    public Employee build() {
        return new Employee(this.newname, this.newsurname, this.newcf, this.newdate);
    }

}
