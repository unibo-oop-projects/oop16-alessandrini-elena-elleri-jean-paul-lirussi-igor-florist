package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Image;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JToggleButton;
import javax.swing.border.TitledBorder;

import com.toedter.calendar.JCalendar;

import controller.EmployeeControllerImpl;
import controller.GreenhouseControllerImpl;
import controller.PlantingGeneratorControllerImpl;
import model.Plant;
import model.PlantImpl;
import model.PlantingImpl;
import model.Rose;



/**
 * main view of the program. Shows the state of the greenhouse.
 *
 */
public class GreenhouseViewImpl extends JPanel implements GreenhouseView, View {

    /**
     * 
     */
    private static final long serialVersionUID = 6568500909251069681L;
    private static final int DIMENSION = 40;
    private List<JToggleButton> plantsBtns = new ArrayList<>(); //list of buttons representing the flowers in the greenhouse
    private ButtonGroup flowersBtnGroup = new ButtonGroup();
    private JPanel scrollPnl = new JPanel();
    private final JScrollPane scrollPane;
    private JPanel plants = new JPanel();
    private ChoosingPanelImpl cPanel = new ChoosingPanelImpl();
    private JPanel greenhouse = new JPanel();
    private JButton addPlant;
    private GreenhouseControllerImpl controller;
    private EmployeeControllerImpl employeeController;
    private PlantingGeneratorView addPlantFrame;
    private ToBePickedView toBePickedFrame = new ToBePickedView();
    /**
     * builder.
     * @param ctrl
     *              controller
     */
    public GreenhouseViewImpl(final GreenhouseControllerImpl ctrl) {
        this.controller = ctrl;
        this.employeeController = EmployeeControllerImpl.getInstance();
        //panel to show greenhouse status
        JPanel showGH = new JPanel(new BorderLayout());
        showGH.setBorder(new TitledBorder("Show Greenhouse"));
        showGH.setBackground(Colors.getBackgroundColor());

        //jcalendar to choose date
        JPanel calendarPnl = new JPanel(new BorderLayout());
        JCalendar calendar = new JCalendar();
        //calendar.setBackground(c1);
        calendarPnl.add(calendar, BorderLayout.CENTER);
        calendarPnl.setBackground(Colors.getBackgroundColor());

        //button to update view
        JPanel updatePnl = new JPanel();
        JButton update = new JButton("Update View");
        update.addActionListener(l -> this.controller.update());
        update.setBackground(Colors.getDarkGreen());
        updatePnl.add(update);
        updatePnl.setBackground(Colors.getBackgroundColor());
        updatePnl.setMaximumSize(new Dimension(Integer.MAX_VALUE, updatePnl.getMinimumSize().height));

        //add every component needed by showGH to it
        showGH.add(calendarPnl);
        showGH.add(update, BorderLayout.AFTER_LAST_LINE);
        showGH.setMaximumSize(new Dimension(Integer.MAX_VALUE, showGH.getMinimumSize().height));

        //panel to show plants that need to be picked up today
        JPanel toPick = new JPanel(new GridLayout(2, 1));
        toPick.setBorder(new TitledBorder("Show plants to pick today"));
        JLabel info = new JLabel("Click on the button if you want to see the plants to be picked today.");
        JButton show = new JButton("Show Plants");
        show.addActionListener(l -> this.toBePickedFrame.setVisible(true));
        show.setBackground(Colors.getDarkGreen());
        toPick.add(info);
        toPick.add(show);
        toPick.setBackground(Colors.getBackgroundColor());
        toPick.setVisible(true);
        toPick.setMaximumSize(new Dimension(Integer.MAX_VALUE, toPick.getMinimumSize().height));

        //panel to manage plants
        final JPanel manage = new JPanel(new GridLayout(2, 1));
        manage.setBorder(new TitledBorder("Manage plants"));
        final JLabel info3 = new JLabel("Select a space, then click the button to add a plant.");
        this.addPlant = new JButton("Add Plant");
        this.addPlant.addActionListener(l -> {
            new PlantingGeneratorControllerImpl();
        });
        this.addPlant.setBackground(Colors.getDarkGreen());

        manage.add(info3);
        manage.add(addPlant);

        manage.setBackground(Colors.getBackgroundColor());
        manage.setVisible(true);
        manage.setMaximumSize(new Dimension(Integer.MAX_VALUE, manage.getMinimumSize().height));

        this.cPanel.add(showGH);
        this.cPanel.add(manage);
        this.cPanel.add(toPick);

        //create scrollpane to add plants
        this.scrollPane = new JScrollPane(plants);
        this.plants.setLayout(new BoxLayout(plants, BoxLayout.Y_AXIS));
        /*
        //create button and add info of the plant to the button
        try {
            this.controller.getAllPlant().forEach(e -> {
                JToggleButton btn = new JToggleButton();
                btn.setLayout(new BorderLayout());
                btn.setIcon(getPlantIcon(e.getPlant()));
                btn.setText(e.getName() + e.getAge() + e.getBloomigTime() + e.getCondition() + e.getDate());
                this.plantsBtns.add(btn);
           });
        } catch (NullPointerException e2) {
            System.out.println("NullPointerException GreenhouseView");
            JLabel text = new JLabel("The greenhouse is empty");
            plants.add(text);
           // this.plantsBtns.add(btn);
        }
    */

        //create button group of plants
        this.plantsBtns.forEach(b -> {
            this.flowersBtnGroup.add(b);
        });

        //set plant status color
        for (final JToggleButton btn : plantsBtns) {
            if (btn.getText().equals("Empty space ")) {
                btn.setBackground(Colors.getFreeStatusColor());
                }
            else {
                btn.setBackground(Colors.getPlantedStatusColor());
                }
           // btn.addMouseListener(this.controller.selectPlant());
            this.plants.add(btn);
        }

        //this.scrollPnl.add(this.scrollPane, BorderLayout.NORTH);
        this.greenhouse.add(scrollPane);
        this.greenhouse.setBorder(new TitledBorder("Greenhouse"));
        this.greenhouse.setBackground(Colors.getGreenhouseColor());

        this.setLayout(new BorderLayout());

        this.add(cPanel, BorderLayout.WEST);
        this.add(greenhouse, BorderLayout.CENTER);

    }

    @Override
    public void changeStatusColor(final int pos, final boolean status) {
        // TODO Auto-generated method stub

    }

    @Override
    public void setPlantable(final boolean status) {
        //if space is empty (status is free)
        if (status) {
            this.addPlant.setEnabled(true);
        }

    }
    /**
     * gets the right icon associated with the plant.
     * @param plant
     *              plant in the greenhouse
     * @return
     *          right icon for the plants
     */

    public ImageIcon getPlantIcon(final String name) {

        switch (name) {
        case "Rose":
            final ImageIcon roseIcn = new ImageIcon(new ImageIcon("res/rose.png").getImage().getScaledInstance(DIMENSION, DIMENSION, Image.SCALE_DEFAULT));
            return roseIcn;
        case "Sunflower":
            final ImageIcon sunflowerIcn = new ImageIcon(new ImageIcon("res/sunflower.png").getImage().getScaledInstance(DIMENSION, DIMENSION, Image.SCALE_DEFAULT));
            return sunflowerIcn;
        case "Tulip":
            final ImageIcon tulipIcn = new ImageIcon(new ImageIcon("res/tulip.png").getImage().getScaledInstance(DIMENSION, DIMENSION, Image.SCALE_DEFAULT));
            return tulipIcn;
        case "Lily":
            final ImageIcon lilyIcn = new ImageIcon(new ImageIcon("res/lily.png").getImage().getScaledInstance(DIMENSION, DIMENSION, Image.SCALE_DEFAULT));
            return lilyIcn;
        default:
            final ImageIcon genericIcn = new ImageIcon(new ImageIcon("res/generic.png").getImage().getScaledInstance(DIMENSION, DIMENSION, Image.SCALE_DEFAULT));
            return genericIcn;
        }
    }


    @Override
    public void init() {
        // TODO Auto-generated method stub
    }
    /**
     * creates the plant button with the given information.
     * @param plant
     *              plant with its information
     */
    public void createPlantButton(PlantingImpl plant){
        JToggleButton button = new JToggleButton();
        button.setLayout(new BorderLayout());
        button.setIcon(getPlantIcon(plant.getPlant().getName()));
        button.setText(plant.getPlant().getName() + plant.getPlant().getAge() + plant.getPlant().getBloomigTime() 
                + plant.getPlant().getCondition() + plant.getPlant().getDate());
        this.plantsBtns.add(button);

    }
    

}