package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.time.LocalDate;
import java.util.ArrayList;

import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JToggleButton;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import com.toedter.calendar.JCalendar;

import controller.DateUtility;
import controller.EmployeeControllerImpl;
import controller.PlantingGeneratorControllerImpl;
import model.GenericPT;
import model.Lily;
import model.PlantImpl;
import model.Rose;
import model.Sunflower;
import model.Tulip;
/**
 * view used to add a plant to the greenhouse.
 */
public class PlantingGeneratorView extends JFrame implements EmployeesView, View {
    /**
     * 
     */
    private static final long serialVersionUID = 325895284120010040L;
    private static final String[] TABLE_COLUMNS = { "Nome", "Cognome" };
    private static final int DIMENSION = 70;
    private JTable employeeTable;
    private JPanel employeePnl;
    private PlantingGeneratorControllerImpl controller;
    private EmployeeControllerImpl employeeController;
    private JScrollPane tableScroll;
    private final JPanel content = new JPanel();
    private final ChoosingPanelImpl cPanel = new ChoosingPanelImpl();
    private final ArrayList<JToggleButton> selectBtn = new ArrayList<>();
    private final ButtonGroup flowersBtnGroup = new ButtonGroup(); 
    private final JButton confirm;

    /**
     * 
     * @param ctrl
     *              controller
     */
    public PlantingGeneratorView(PlantingGeneratorControllerImpl ctrl) {
        this.controller = ctrl;
        Object[][] table = EmployeeControllerImpl.getInstance().getEmployeeTable();
        //panel to select type of plant
        JPanel selectType = new JPanel();
        selectType.setBorder(new TitledBorder("Select type of plant:"));
        selectType.setLayout(new GridLayout(1, 5));

        ImageIcon sunflowerIcn = new ImageIcon(new ImageIcon("res/sunflower.png").getImage().getScaledInstance(DIMENSION, DIMENSION, 
                Image.SCALE_DEFAULT));
        JToggleButton sunflowerBtn = new JToggleButton();
        sunflowerBtn.setIcon(sunflowerIcn);
        sunflowerBtn.setText("Sunflower");
        sunflowerBtn.setBackground(Colors.getDarkGreen());
        sunflowerBtn.addActionListener(l -> {
            //////////////////////////////////////////////////////////////////////////////////
            PlantImpl sunflower = new Sunflower(0);
            try {
                this.controller.updatePlant(1);
            } catch (NullPointerException e) {
                System.out.println("NullPointerException selectType");
            }
        });

        ImageIcon roseIcn = new ImageIcon(new ImageIcon("res/rose.png").getImage().getScaledInstance(DIMENSION, DIMENSION,
                Image.SCALE_DEFAULT));
        JToggleButton roseBtn = new JToggleButton();
        roseBtn.setIcon(roseIcn);
        roseBtn.setText("Rose");
        roseBtn.setBackground(Colors.getDarkGreen());
        roseBtn.addActionListener(l -> {
            ////////////////////////////////////////////////////////////////////////////////////
            PlantImpl rose = new Rose(0);
            try {
                this.controller.updatePlant(0);
            } catch (NullPointerException e) {
                System.out.println("NullPointerException selectType");
            }
        });

        ImageIcon lilyIcn = new ImageIcon(new ImageIcon("res/lily.png").getImage().getScaledInstance(DIMENSION, DIMENSION,
                Image.SCALE_DEFAULT));
        JToggleButton lilyBtn = new JToggleButton();
        lilyBtn.setIcon(lilyIcn);
        lilyBtn.setText("Lily");
        lilyBtn.setBackground(Colors.getDarkGreen());
        lilyBtn.addActionListener(l -> {
            PlantImpl lily = new Lily(0);
            try {
                this.controller.updatePlant(3);
            } catch (NullPointerException e) {
                System.out.println("NullPointerException selectType");
            }
        });

        ImageIcon tulipIcn = new ImageIcon(new ImageIcon("res/tulip.png").getImage().getScaledInstance(DIMENSION, DIMENSION,
                Image.SCALE_DEFAULT));
        JToggleButton tulipBtn = new JToggleButton();
        tulipBtn.setIcon(tulipIcn);
        tulipBtn.setText("Tulip");
        tulipBtn.setBackground(Colors.getDarkGreen());
        tulipBtn.addActionListener(l -> {
            PlantImpl tulip = new Tulip(0);
            try {
                this.controller.updatePlant(2);
            } catch (NullPointerException e) {
                System.out.println("NullPointerException selectType");
            }
        });

        ImageIcon genericIcn = new ImageIcon(new ImageIcon("res/generic.png").getImage().getScaledInstance(DIMENSION, DIMENSION,
                Image.SCALE_DEFAULT));
        JToggleButton genericBtn = new JToggleButton();
        genericBtn.setIcon(genericIcn);
        genericBtn.setText("Generic");
        genericBtn.setBackground(Colors.getDarkGreen());
        genericBtn.addActionListener(l -> {
            PlantImpl generic = new GenericPT(0);
            try {
                this.controller.updatePlant(4);
            } catch (NullPointerException e) {
                System.out.println("NullPointerException selectType");
            }
        });

        //create a buttongroup containing previous buttons
        selectBtn.add(roseBtn);
        selectBtn.add(sunflowerBtn);
        selectBtn.add(tulipBtn);
        selectBtn.add(lilyBtn);
        selectBtn.add(genericBtn);
        this.selectBtn.forEach(b -> {
            flowersBtnGroup.add(b);
        });

        for (JToggleButton btn : selectBtn) {
            selectType.add(btn);
        }

        selectType.setBackground(Colors.getBackgroundColor());

        //panel to choose date to pick up the plant
        JPanel chooseDate = new JPanel();
        chooseDate.setBorder(new TitledBorder("Choose date to pick it up:"));
        JCalendar calendar = new JCalendar();
        calendar.addPropertyChangeListener(l -> this.controller.updateDate(DateUtility.convert(calendar.getDate())));
        chooseDate.add(calendar);
        chooseDate.setBackground(Colors.getBackgroundColor());

        //panel to select employee
        JPanel selectEmpl = new JPanel();
        selectEmpl.setBorder(new TitledBorder("Select an employee:"));
        this.employeePnl = new JPanel(new FlowLayout());
        selectEmpl.add(employeePnl, BorderLayout.NORTH);
        selectEmpl.setBackground(Colors.getBackgroundColor());
        selectEmpl.setMaximumSize(new Dimension(Integer.MAX_VALUE, selectEmpl.getMinimumSize().height));
        this.rebuildTable(table);

        //button to confirm or cancel
        JPanel addplant = new JPanel(new GridLayout(1, 2));
        confirm = new JButton("Add Plant");
        confirm.addActionListener(e -> {
            try {
                this.controller.updatePlanting();
                this.controller.confirm();
            } catch (NullPointerException e2) {
                showError(this, "No plant type selected");
            }
            
        });
        confirm.setBackground(Colors.getDarkGreen());
        JButton cancel = new JButton("Cancel");
        cancel.addActionListener(e -> this.close());

        cancel.setBackground(Colors.getDarkGreen());
        addplant.add(confirm);
        addplant.add(cancel);
        addplant.setBackground(Colors.getBackgroundColor());

        cPanel.add(selectType);
        cPanel.add(chooseDate);
        cPanel.add(selectEmpl);
        cPanel.add(addplant);


        this.setLayout(new BorderLayout());

        this.setContentPane(cPanel);

        this.setBackground(Colors.getBackgroundColor());
        this.setLocationByPlatform(true);
        this.pack();
        this.setResizable(false);
        this.setVisible(true);

    }

    @Override
    public void rebuildTable(final Object[][] employee) {
        final DefaultTableModel dtm = new DefaultTableModel(employee, TABLE_COLUMNS) {
            /**
             * 
             */
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(final int row, final int column) {
                return false;
            }
        };
        this.employeeTable = new JTable(dtm); 
        this.employeeTable.getSelectionModel().addListSelectionListener(e -> {
            final int row = this.employeeTable.convertRowIndexToModel(this.employeeTable.getSelectedRow());
            EmployeeControllerImpl.getInstance().selectEmployee(row);
            this.controller.updateEmployee(row);
            this.tableScroll.setViewportView(this.employeeTable);

        });

        employeeTable.setPreferredScrollableViewportSize(employeeTable.getPreferredSize());
        employeeTable.setFillsViewportHeight(true);
        this.employeePnl.removeAll();
        this.tableScroll = new JScrollPane(this.employeeTable, 
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        this.employeePnl.add(this.tableScroll, BorderLayout.NORTH);
        this.employeePnl.setBackground(Colors.getBackgroundColor());

        this.validate();
        this.repaint();

    }

    /**
     * method used to hide the frame.
     */
    public void close() {
        this.setVisible(false);
    }
    /**
     * sets the controller used as a parameter.
     * @param ctrl
     *                  the controller itself
     */
    public void setController(final PlantingGeneratorControllerImpl ctrl) {
        this.controller = ctrl;
    }

    @Override
    public void resetTextFields() {

    }

    @Override
    public void init() {
        //this.confirm.setEnabled(false);
        this.setVisible(true);
    }

}
