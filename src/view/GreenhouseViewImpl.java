package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Toolkit;
import java.util.List;
import java.util.stream.Stream;

import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JToggleButton;
import javax.swing.border.TitledBorder;

import com.google.common.base.FinalizablePhantomReference;
import com.toedter.calendar.JCalendar;

import controller.GreenhouseControllerImpl;
import model.EmployeeController;
import model.PlantImpl;
/**
 * main view of the program. Shows the state of the greenhouse.
 *
 */
public class GreenhouseViewImpl extends JPanel implements GreenhouseView, View {

    /**
     * 
     */
    private static final long serialVersionUID = 6568500909251069681L;
    private static final Dimension SCREEN_SIZE = Toolkit.getDefaultToolkit().getScreenSize();
    private static final int DIMENSION = 70;
    private final List<JToggleButton> plantsBtns; //list of buttons representing the flowers in the greenhouse
    private final ButtonGroup flowersBtnGroup;
    private JPanel scrollPnl;
    private final JScrollPane scrollPane;
    private final JPanel plants;
    private ChoosingPanelImpl cPanel = new ChoosingPanelImpl();
    private JPanel greenhouse;
    private JButton addPlant;
    private GreenhouseControllerImpl controller = new GreenhouseViewImpl();
    private EmployeeController employeeController = new EmployeeController();
    private PlantingView addPlantFrame;
    private ToBePickedView toBePickedFrame = new ToBePickedView();
    /**
     * builder.
     */
    public GreenhouseViewImpl() {

        //panel to show greenhouse status
        JPanel showGH = new JPanel(new BorderLayout());
        showGH.setBorder(new TitledBorder("Show Greenhouse"));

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
        JPanel manage = new JPanel(new GridLayout(4, 1));
        manage.setBorder(new TitledBorder("Manage plants"));
        JLabel info3 = new JLabel("Select a space, then click the button to add a plant.");
        this.addPlant = new JButton("Add Plant");
        this.addPlant.addActionListener(l -> this.addPlantFrame.setVisible(true));
        this.addPlant.setBackground(Colors.getDarkGreen());
        this.addPlant.setEnabled(false);
        JLabel info2 = new JLabel("Select a plant, then click the button to remove it.");
        JButton removePlant = new JButton("Remove");
        removePlant.addActionListener(l -> this.controller.removePlant());
        removePlant.setBackground(Colors.getDarkGreen());
        manage.add(info3);
        manage.add(addPlant);
        manage.add(info2);
        manage.add(removePlant);
        manage.setBackground(Colors.getBackgroundColor());
        manage.setVisible(true);
        manage.setMaximumSize(new Dimension(Integer.MAX_VALUE, manage.getMinimumSize().height));

        this.cPanel.add(showGH);
        this.cPanel.add(manage);
        this.cPanel.add(toPick);

        //create scrollpane to add plants
        this.scrollPane = new JScrollPane(plants);
        this.plants = new JPanel();
        this.plants.setLayout(new BoxLayout(plants, BoxLayout.Y_AXIS));
        //create button and add info of the plant to the button
        Stream.of(GreenhouseControllerImpl.getAllPlantAsString()).foreach(e -> {
             JToggleButton btn = null;
             btn.setLayout(new BorderLayout());
             btn.setIcon(getPlantIcon(e));
             btn.setText(e);
        });
        //create button group of plants
        this.plantsBtns.forEach(b -> {
            this.flowersBtnGroup.add(b);
        });
        //set plant status color
        for (JToggleButton btn : plantsBtns) {
            if (btn.getText() == "Empty space "){
                btn.setBackground(Colors.getFreeStatusColor());
            }
            else {
                btn.setBackground(Colors.getPlantedStatusColor());
            }
            btn.addMouseListener(this.controller.selectPlant());
            this.plants.add(btn);
        }
        this.scrollPnl.add(this.scrollPane, BorderLayout.NORTH);
        this.greenhouse.add(scrollPnl);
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
     * @return
     */
    public ImageIcon getPlantIcon(final PlantImpl plant){

        switch (plant.getName()) {
        case "Rose":
            ImageIcon roseIcn = new ImageIcon(new ImageIcon("res/rose.png").getImage().getScaledInstance(DIMENSION, DIMENSION, Image.SCALE_DEFAULT));
            return roseIcn;
        case "Sunflower":
            ImageIcon sunflowerIcn = new ImageIcon(new ImageIcon("res/sunflower.png").getImage().getScaledInstance(DIMENSION, DIMENSION, Image.SCALE_DEFAULT));
            return sunflowerIcn;
        case "Tulip":
            ImageIcon tulipIcn = new ImageIcon(new ImageIcon("res/tulip.png").getImage().getScaledInstance(DIMENSION, DIMENSION, Image.SCALE_DEFAULT));
            return tulipIcn;
        case "Lily":
            ImageIcon lilyIcn = new ImageIcon(new ImageIcon("res/lily.png").getImage().getScaledInstance(DIMENSION, DIMENSION, Image.SCALE_DEFAULT));
        default:
            ImageIcon genericIcn = new ImageIcon(new ImageIcon("res/generic.png").getImage().getScaledInstance(DIMENSION, DIMENSION, Image.SCALE_DEFAULT));
            return genericIcn;
        }
    }
}
