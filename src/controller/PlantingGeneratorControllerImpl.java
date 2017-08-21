package controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import model.Employee;
import model.GenericPT;
import model.Lily;
import model.Plant;
import view.PlantingGeneratorView;
import model.PlantImpl;
import model.PlantingImpl;
import model.Rose;
import model.Sunflower;
import model.Tulip;

/**
 * This class implements {@link PlantingGeneratorController}.
 *
 */
public class PlantingGeneratorControllerImpl implements PlantingGeneratorController {

    private final PlantingGeneratorView view;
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
    public PlantingGeneratorControllerImpl(final int posFree) {
        final int pos = posFree;
        this.from = LocalDate.now();
        this.selectedEmployee = Optional.empty();
        this.empl = EmployeeControllerImpl.getInstance().getAllEmployee();
        // make all that i do effectives on {@link PlantingGeneratorView}
        this.view = new PlantingGeneratorView(this);
        this.view.init();
    }

    @Override
    public void updatePlant(final int pos) {
        switch (pos) {
        case 0: this.selectedPlant = new Rose(pos); break;
        case 1: this.selectedPlant = new Sunflower(pos); break;
        case 2: this.selectedPlant = new Tulip(pos); break;
        case 3: this.selectedPlant = new Lily(pos); break;
        case 4: this.selectedPlant = new GenericPT(pos); break;
        default: System.out.println("Error occured");
    }
        this.updatePlanting();
    }

    @Override
    public void updatePlanting() {
        final Employee empl = this.selectedEmployee.orElse(null);
        PlantImpl plant = this.selectedPlant;
        PlantingImpl pl = new PlantingImpl(plant, empl, this.from, this.to);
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
