package model;


/**
 * builder for employee.
 */
public class EmployeeBuilder {

    private String newname;
    private String newsurname;
    private String newcf;
    private String newcity;
    private String newaddress;
    private String newphonenumber;
    private String newmail;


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
     * @param city the city of the person.
     * @return this
     */
    public EmployeeBuilder city(final String city) {
        this.newcity = city;
        return this;
    }

    /**
     * 
     * @param address the address of the person.
     * @return this
     */
    public EmployeeBuilder address(final String address) {
        this.newaddress = address;
        return this;
    }


    /**
     * 
     * @param phonenumber the phonenumber of the person.
     * @return this
     */
    public EmployeeBuilder phonenumber(final String phonenumber) {
        this.newphonenumber = phonenumber;
        return this;
    }


    /**
     * 
     * @param mail the mail of the person.
     * @return this
     */
    public EmployeeBuilder mail(final String mail) {
        this.newmail = mail;
        return this;
    }

    /**
     *  build for guest.
     * @return person
     */
    public Employee build() {
        return new Employee(this.newname, this.newsurname, this.newcf, this.newcity,
                this.newaddress, this.newphonenumber, this.newmail);
    }

}
