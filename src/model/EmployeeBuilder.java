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
     * @param n the name of the employee.
     * @return this
     */
    public EmployeeBuilder name(final String n) {
        this.newname = n;
        return this;
    }

    /**
     * 
     * @param sn the surname of the employee.
     * @return this
     */
    public EmployeeBuilder surname(final String sn) {
        this.newsurname = sn;
        return this;
    }

    /**
     * 
     * @param cf the fiscal code of the employee.
     * @return this
     */
    public EmployeeBuilder cf(final String cf) {
        this.newcf = cf;
        return this;
    }

    /**
     * 
     * @param city the city of the employee.
     * @return this
     */
    public EmployeeBuilder city(final String city) {
        this.newcity = city;
        return this;
    }

    /**
     * 
     * @param address the address of the employee.
     * @return this
     */
    public EmployeeBuilder address(final String address) {
        this.newaddress = address;
        return this;
    }


    /**
     * 
     * @param phonenumber the phonenumber of the employee.
     * @return this
     */
    public EmployeeBuilder phonenumber(final String phonenumber) {
        this.newphonenumber = phonenumber;
        return this;
    }


    /**
     * 
     * @param mail the mail of the employee.
     * @return this
     */
    public EmployeeBuilder mail(final String mail) {
        this.newmail = mail;
        return this;
    }

    /**
     *  build for employee.
     * @return employee
     */
    public Employee build() {
        return new Employee(this.newname, this.newsurname, this.newcf, this.newcity,
                this.newaddress, this.newphonenumber, this.newmail);
    }

}
