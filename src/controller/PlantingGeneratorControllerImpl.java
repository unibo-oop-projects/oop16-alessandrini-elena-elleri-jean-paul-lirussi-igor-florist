package controller;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.List;
import java.util.Optional;

import model.Employee;
import model.Plant;
import view.PlantingGeneratorView;
import model.PlantImpl;
import model.Planting;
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
    private final LocalDate from;
    private final LocalDate to;

    /**
     * A simple builder for {@link PlantingGeneratorControllerImpl}.
     * 
     * @param from
     *            {@link LocalDate}
     * @param to
     *            {@link LocalDate}
     * @param plant
     *            {@link Plant} to plant.
     */
    public PlantingGeneratorControllerImpl(final LocalDate from, final LocalDate to, final PlantImpl plant) {
        this.from = from;
        this.to = to;
        this.plantPosition = plant;
        this.selectedEmployee = Optional.empty();
        this.empl = EmployeeControllerImpl.getInstance().getAllEmployee();
        Object[][] table = EmployeeControllerImpl.getInstance().getEmployeeTable();
        final String stringFrom = this.from.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT));
        final String stringTo = this.from.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT));

        // make all that i do effectives on {@link PlantingGeneratorView}
        this.view = new PlantingGeneratorView(stringFrom, stringTo, this.plantPosition, table);
        this.view.selectController(this);
        this.view.init();
    }

    @Override
    public void updatePlant(final Plant pl) {
        this.selectedPlant = this.plantPosition;
        this.updatePlanting();
    }

    @Override
    public void updatePlanting() {
        final Employee empl = Optional.of(this.selectedEmployee);
        PlantingImpl pl = new PlantingImpl(this.selectedPlant, empl, this.from, this.to);
        this.planting = pl;

    }

    @Override
    public void updateEmployee(final int pos) {
        this.selectedEmployee = Optional.of(this.empl.get(pos));
        this.updatePlanting();
    }

    @Override
    public void confirm() {
        GreenhouseControllerImpl.getInstance().addAPlant(this.planting);
        this.view.exit();
    }
}
