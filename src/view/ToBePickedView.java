package view;

import java.awt.BorderLayout;
import java.awt.Image;
import java.awt.List;
import java.awt.Panel;
import java.util.ArrayList;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JToggleButton;
import javax.swing.border.TitledBorder;

import controller.GreenhouseControllerImpl;
import model.PlantImpl;

/**
 * frame that contains every plant that has to be picked today.
 */
public class ToBePickedView extends JFrame {
    /**
     * 
     */
    private static final long serialVersionUID = 7529931410458800694L;
    private static final int DIMENSION = 70;
    private JScrollPane scrollPane;
    private JPanel scrollPnl;
    private JPanel plants;
    private GreenhouseControllerImpl controller = new GreenhouseControllerImpl();
    private ArrayList<JToggleButton> plantsBtns;
    private ButtonGroup flowersBtnGroup; 
    /**
     * builder.
     */
    public ToBePickedView() {
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(new TitledBorder("Plants to pick today"));
        content.setBackground(Colors.getBackgroundColor());
        JLabel text = new JLabel("These are the plants that have to be picked today");
        text.setBackground(Colors.getBackgroundColor());
        JButton pickAll = new JButton("Pick All");
        scrollPnl = new JPanel();
        content.add(text);
        content.add(scrollPnl);
        content.add(pickAll);
        pickAll.addActionListener(l -> this.controller.clearAll());

        this.scrollPane = new JScrollPane(this.plants);
        this.plants = new JPanel();
        this.plants.setLayout(new BoxLayout(this.plants, BoxLayout.Y_AXIS));

        //create button and add info of the plant to the button
        /*
        Stream.of(this.controller.getPlantsToPickToday()).foreach(e -> {
                 JToggleButton btn = null;
                 btn.setLayout(new BorderLayout());
                 btn.setIcon(getPlantIcon(e));
                 btn.setText(e);
        });
        */
        //create button group of plants
        this.plantsBtns.forEach(b -> {
            flowersBtnGroup.add(b);
        });
        //set plant status color
        for (final JToggleButton btn : plantsBtns) {
            this.plants.add(btn);
        }
        this.scrollPnl.add(scrollPane);
        this.setBackground(Colors.getGreenhouseColor());

        this.setContentPane(content);
        this.pack();
        this.setVisible(true);
    }
    /**
     * gets the right icon associated to the plant button.
     * @param plant
     *              plant containing info
     * @return icon
     */
    public ImageIcon getPlantIcon(final PlantImpl plant) {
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
