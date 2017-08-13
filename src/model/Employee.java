package model;

import java.time.LocalDate;

/**
 * the employee of the greenhouse.
 */
public class Employee extends PersonaImpl {

    /**
     * duties of employee.
     */
    public enum Duty {
        /**
         * take care of plants and flowers.
         */
        FLORIST,
        /**
         * take care of business.
         */
        MANAGER,
        /**
         * sell plants and flowers.
         */
        SELLER;
    }

    private Duty duty = Duty.FLORIST; //default is florist
    private int empCode;


    /**
     * 
     * @param name the name.
     * @param surname surname 
     * @param cf fiscal code
     * @param date born date
     */
    public Employee(final String name, final String surname, final String cf, final LocalDate date) {
        super(name, surname, cf, date);
    }

    /**
     * 
     * @return the employee code
     */
    public int getEmpCode() {
        return empCode;
    }

    /**
     * 
     * @return the duty of the employee
     */
    public Duty getDuty() {
        return duty;
    }

    /**
     * 
     * @param code the employee code 
     */
    public void setEmpCode(final int code) {
        this.empCode = code;
    }

    /**
     * 
     * @param duty the duty of the employee
     */
    public void setDuty(final Duty duty) {
        this.duty = duty;
    }
}
