package controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import model.Employee;
import model.Plant;
import view.PlantingGeneratorView;
import model.PlantImpl;
import model.Planting;

/**
 * This class represents the {@link Planting} generator controller used for 
 * create a new {@link Planting} and add it to {@link PlantingManager}.
 * 
 */
public class PlantingGeneratorController {

    private final PlantingGeneratorView view;

    private final PlantImpl plantPosition;
    private PlantImpl selectedPlant;

    private final List<Employee> empl;
    private Optional<Employee> selectedEmployee;

    private Planting planting;
    private final LocalDate from;
    private final LocalDate to;

    /**
     * 
     * @param from
     * @param to
     * @param plant
     */
    public PlantingGeneratorController(final LocalDate from, 
                                       final LocalDate to,
                                       final Plant plant) {
        this.from = from;
        this.to = to;
        this.plantPosition = plant;
        this.selectedEmployee = Optional.empty();
        this.empl = EmployeeControllerImpl.getInstance().getAllEmployee();
        
    }
    
    
    
    
    
}
