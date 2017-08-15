package view;

import java.util.Map;
import java.util.Optional;

import model.EmployeeInfo;

/**
 * interface of the view Employee.
 *
 */
public interface EmployeesView {

    /**
     * used when the table undergoes a change.
     * 
     * @param info contains each employee's information
     */
    void rebuildTable(Object[][] info);

    /**
     * resets the jtextfields.
     * @param einfo
     *             strings that may be present in a jtextfield
     */
    void resetTextFields(Optional<Map<controller.EmployeeInfo, String>> einfo);
}