package controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import model.Employee;
import model.Plant;
import view.PlantingGeneratorView;
import model.PlantImpl;
import model.PlantingImpl;

/**
 * This class implements {@link PlantingGeneratorController}.
 *
 */
public class PlantingGeneratorControllerImpl implements PlantingGeneratorController {

    private final PlantingGeneratorView view;

    private final PlantImpl plantPosition;
    private PlantImpl selectedPlant;

    private final List<Employee> empl;
    private Optional<Employee> selectedEmployee;

    private PlantingImpl planting;
    private LocalDate from;
    private LocalDate to;

    /**
     * A simple builder for {@link PlantingGeneratorControllerImpl}.
     * 
     */
    public PlantingGeneratorControllerImpl() {
        this.plantPosition = null;
        this.from = LocalDate.now();
        this.selectedEmployee = Optional.empty();
        this.empl = EmployeeControllerImpl.getInstance().getAllEmployee();
        // make all that i do effectives on {@link PlantingGeneratorView}
        this.view = new PlantingGeneratorView(this);
        this.view.init();
    }

    @Override
    public void updatePlant(final PlantImpl pl) {
        this.selectedPlant = this.plantPosition;
        this.updatePlanting();
    }

    @Override
    public void updatePlanting() {
        final Employee empl = this.selectedEmployee.orElse(null);
        PlantingImpl pl = new PlantingImpl(this.selectedPlant, empl, this.from, this.to);
        this.planting = pl;
    }

    @Override
    public void updateDate(final LocalDate to) {
        this.to = to;
        this.updatePlanting();
    }

    @Override
    public void updateEmployee(final int pos) {
        this.selectedEmployee = Optional.of(this.empl.get(pos));
        this.updatePlanting();
    }

    @Override
    public void confirm() {
        GreenhouseControllerImpl.getInstance().addAPlant(this.planting);
        this.view.close();
    }
}
