package controller;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.Map.Entry;

import org.junit.experimental.theories.Theories;
import org.omg.CORBA.OBJ_ADAPTER;

import com.google.common.base.FinalizablePhantomReference;

import model.Employee;
import view.EmployeesViewImpl;

/**
 * This class implements {@link EmployeeController} interface. 
 *
 */
public final class EmployeeControllerImpl implements EmployeeController {

    private final static int NUMCOL = 7;
    private final static String PATH = System.getProperty("user.home")
                                + System.getProperty("file.separator")
                                + ".thebloomingflorist"
                                + System.getProperty("file.separator")
                                + "employee.dat";
    private static final EmployeeControllerImpl SINGLETON = new EmployeeControllerImpl();
    private final EmployeeManager employeeM;
    private EmployeesViewImpl view;
    private Optional<Employee> select;

    /**
     * This builder is used for update {@link EmployeesView} 
     * and {@link EmployeeManager}.
     * 
     */
    private EmployeeControllerImpl() {
        this.employeeM = new EmployeeManagerImpl();
        //TODO funzione che mi serve nel model per caricare da file gli Employee
        this.employeeM.loadSavedEmployee(this.load());
        this.view = EmployeesViewImpl(this, this.getEmployeeTable());
        this.select = Optional.empty();
    }

    /**
     * This method check if all {@link EmployeeInfo} are 
     * correctly inserted.
     * 
     * @param empl
     *      {@link Employee}'s info to check
     * @return {@link Boolean}
     */
    private boolean checkFields(final Map<EmployeeInfo, String> empl) {
        for (final Map.Entry<EmployeeInfo, String> e : empl.entrySet()) {
            if (!e.getKey().getValidity().test(e.getValue())) {
                this.view.showMessage(e.getKey().getErrorMsg(), this.view);
                return false;
            }
        }
        return true;
    }

    /**
     * This method check if select variable contains a 
     * reference to a {@link Employee}.
     * 
     */
    private void checkIfSelection() {
        if (!this.select.isPresent()) {
            this.view.showMessage("Nothing selected", this.view);
        }
    }

    /**
     * This method saves to file all the {@link Employee}.
     * 
     */
    private void store() {
        try (ObjectOutputStream out = new ObjectOutputStream(
                new BufferedOutputStream(new FileOutputStream(PATH)))) {
            out.writeObject(this.employeeM.getAll());
        } catch (IOException e) {
            this.view.showError("employee.dat not found", this.view);
        }
    }

    /**
     * This method load from file all the {@link Employee} stored.
     * 
     * @return Set<{@link Employee}>
     */
    @SuppressWarnings("unchecked")
    private Set<Employee> load() {
        try (ObjectInputStream in = new ObjectInputStream(
                new BufferedInputStream(new FileInputStream(PATH)))) {
            return (Set<Employee>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            this.view.showError("employee.dat not found", this.view);
        }
        final Set<Employee> set = new HashSet<>();
        return set;
    }

    /**************************************************************************/
    @Override
    public void addEmployee(final Map<EmployeeInfo, final String> empl) {
        try {
            this.employeeM.add(EmployeeBuilder.build(
                    empl.get(NAME),
                    empl.get(SURNAME),
                    empl.get(FISCALCODE),
                    empl.get(CITY),
                    empl.get(ADDRESS),
                    Optional.ofNullable(empl.get(PHONENUM)),
                    Optional.ofNullable(empl.get(MAIL))));
            this.view.clearAll(Optional.empty());
            this.store();
            this.view.updateTable(this.getEmployeeTable());
        } catch(final IllegalArgumentException e) {
            this.view.showError("Invalid insertion: " + 
                    e.getMessage(),this.view);
        } catch (IllegalStateException e) {
            this.view.showError("Employee already exist",this.view);
        }
    }

    @Override
    public void removeEmployee() {
        this.checkIfSelection();
        if(this.select.isPresent()) {
            this.employeeM.removeEmployee(this.select);
            this.select = Optional.empty();
            this.store();
            this.view.updateTable(this.getEmployeeTable());
        }
    }

    @Override
    public void selectEmployee(int pos) {
        this.select = Optional.of(this.getAllEmployee().get(pos));
    }

    @Override
    public void confirm(final Map<EmployeeInfo, String> empl) {
        if(this.checkFields(empl)) {
            this.addEmployee(empl);
        } else {
            this.view.showMessage("Something went wrong", this.view);
        }
    }

    @Override
    public List<Employee> getAllEmployee() {
        return this.employeeM.getAll().stream().collect(Collectors.toList());       
    }

    @Override
    public Object[][] getEmployeeTable() {
        final List<Employee> list = this.getAllEmployee();
        final Object[][] table = new Object[list.size()][NUMCOL];
        
        for(int i = 0; i < list.size(); i++) {
            final Employee e = list.get(i);
            table[i][0] = e.getName();
            table[i][1] = e.getSurname();
            table[i][2] = e.getCf();
            table[i][3] = e.getCity();
            table[i][4] = e.getAddress();
            table[i][5] = e.getPhoneNum();
            table[i][6] = e.getMail();
        }
        return table;
    }
    
    public static EmployeeControllerImpl getInstance() {
        return SINGLETON;
    }
    
    public EmployeesViewImpl getEmployeeView() {
        return this.view;
    }
}
