package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.ScrollPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import javax.sound.midi.VoiceStatus;
import javax.swing.AbstractButton;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.Icon;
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
    private static final int DIMENSION = 50;
    private static final int NUM_PLANTS = 40;
    private JToggleButton[] plantsBtns = new JToggleButton[NUM_PLANTS]; //list of buttons representing the flowers in the greenhouse
    private JPanel[] plantsPanels = new JPanel[NUM_PLANTS]; //list of buttons representing the flowers in the greenhouse

    private ButtonGroup flowersBtnGroup = new ButtonGroup();
    private JPanel scrollPnl = new JPanel();
    private JPanel plants = new JPanel();
    private final JScrollPane scrollPane = new JScrollPane(plants);
    private ChoosingPanelImpl cPanel = new ChoosingPanelImpl();
    private JPanel greenhouse = new JPanel();
    private JButton addPlant;
    private GreenhouseControllerImpl controller;
    private EmployeeControllerImpl employeeController;
    private PlantingGeneratorView addPlantFrame;
    private ToBePickedView toBePickedFrame = new ToBePickedView();
    private PlantImpl select;
    /**
     * builder.
     * @param ctrl
     *              controller
     */
    public GreenhouseViewImpl(final GreenhouseControllerImpl ctrl) {
        this.greenhouse.setLayout(new BorderLayout());
        this.scrollPane.setSize(greenhouse.getSize());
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
        final JLabel info3 = new JLabel("Click the button to add a plant.");
        this.addPlant = new JButton("Add Plant");
        this.addPlant.addActionListener(l -> {
            ctrl.openPlantingGenerator();
        });
        this.addPlant.setBackground(Colors.getDarkGreen());

        manage.add(info3);
        manage.add(addPlant);

        manage.setBackground(Colors.getBackgroundColor());
        manage.setVisible(true);
        manage.setMaximumSize(new Dimension(Integer.MAX_VALUE, manage.getMinimumSize().height));
        
        final JPanel remove = new JPanel(new GridLayout(2, 1));
        remove.setBorder(new TitledBorder("Remove plant"));
        final JLabel info4 = new JLabel("Click the button to remove a plant.");
        JButton removePlant = new JButton("Remove Plant");
        removePlant.addActionListener(l -> this.controller.deletePlant(controller.getInstance().getPlantingManager().getAll().get(select)));
        removePlant.setBackground(Colors.getDarkGreen());

        remove.add(info4);
        remove.add(removePlant);

        remove.setBackground(Colors.getBackgroundColor());
        remove.setVisible(true);
        remove.setMaximumSize(new Dimension(Integer.MAX_VALUE, remove.getMinimumSize().height));


        this.cPanel.add(showGH);
        this.cPanel.add(manage);
        this.cPanel.add(toPick);
        this.cPanel.add(remove);


        //create scrollpane to add plants
        this.plants.setLayout(new GridLayout(20, 2));

        for(int i = 0; i < NUM_PLANTS; i++){
            plantsBtns[i] = new JToggleButton("");
            plantsBtns[i].setText("Empty Space");
            plantsBtns[i].setBackground(Colors.getFreeStatusColor());
            plantsBtns[i].addActionListener(actionListener);
            this.flowersBtnGroup.add(plantsBtns[i]);
        }


        /*
        //create button and add info of the plant to the button
        try {
            this.controller.getAllPlant().forEach(e -> {
                JToggleButton btn = new JToggleButton();
                btn.setLayout(new BorderLayout());
                //btn.setIcon(getPlantIcon(e.getPlant()));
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
        /*
        this.plantsBtns.forEach(b -> {
            this.flowersBtnGroup.add(b);
            this.plants.add(b);
        });
        */

        //set plant status color
        for (final JToggleButton btn : plantsBtns) {
            /*
            if (btn.getText().equals("Empty Space")) {
                btn.setBackground(Colors.getFreeStatusColor());
                }
            else {
                btn.setBackground(Colors.getPlantedStatusColor());
                }
            * 
            */

            this.plants.add(btn);
        }

       // this.scrollPnl.add(this.scrollPane, BorderLayout.NORTH);
        
        this.plants.setBackground(Colors.getPlantedStatusColor());

        this.greenhouse.add(scrollPane);
        this.greenhouse.setBorder(new TitledBorder("Greenhouse"));
        this.greenhouse.setBackground(Colors.getBackgroundColor());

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
     * @param name
     *              name of the plant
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
     * @param pos
     *              index of the button
     */
    public void createPlantButton(final PlantingImpl plant, final int pos) {
        try {
            plantsBtns[pos].setLayout(new BorderLayout());
            plantsBtns[pos].setIcon(getPlantIcon(plant.getPlant().getName())); 
            plantsBtns[pos].setText(plant.getPlant().getName() + " - Picking Date: " + plant.getPlant().getDate());
            plantsBtns[pos].setBackground(Colors.getPlantedStatusColor());

        } catch (NullPointerException e) {
            showError(this, "No plant type selected");
        }

    }
    /**
     * removes the plant at the position pos.
     * @param pos
     *              index of the plant to remove
     */
    public void resetPlantButton(final int pos) {
        plantsBtns[pos].setText("Empty Space");
        plantsBtns[pos].setIcon(null);
    }

    private ActionListener actionListener = new ActionListener() {
        @Override
        public void actionPerformed(final ActionEvent actionEvent) {
            AbstractButton abstractButton = (AbstractButton) actionEvent.getSource();
            boolean selected = abstractButton.getModel().isSelected();
        }
      };
      /**
       * 
       * @param plant
       */
      public void setPlantSelected(PlantImpl plant) {
          this.select = plant;
      }

}