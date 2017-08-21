package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Image;
import java.awt.List;
import java.awt.Panel;
import java.util.ArrayList;
import java.util.stream.Stream;

import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JToggleButton;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import controller.GreenhouseControllerImpl;
import controller.PlantsToPickTodayTable;
import model.PlantImpl;

//import controller.GreenhouseControllerImpl;

//import model.GreenhouseControllerImpl;
/**
 * View used to easily access to a list of plants that have to
 * be picked today and allows to pick them.
 */
public class ToBePickedView extends JFrame {

    private static final long serialVersionUID = 7529931410458800694L;
    private static final int DIMENSION = 40;
    private JScrollPane scrollPane;
    private JPanel plants = new JPanel();
    private GreenhouseControllerImpl controller;
    private ArrayList<JToggleButton> plantsBtns = new ArrayList<>();
    private ButtonGroup flowersBtnGroup = new ButtonGroup(); 
    private static final String[] TABLE_COLUMNS = { "Name", "Picking Date"};
    private JTable table;
    private final JPanel tablePnl;
    //private PlantsToPickTodayTable plantsToPickTodayTable;

    /**
     * 
     */
    public ToBePickedView() {
        //this.plantsToPickTodayTable = this.controller.getPlantsToPickToday();
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(new TitledBorder("Plants to pick today"));
        content.setBackground(Colors.getBackgroundColor());
        JPanel textPnl = new JPanel();
        JLabel text = new JLabel("These are the plants that have to be picked today");
        textPnl.add(text);
        textPnl.setBackground(Colors.getBackgroundColor());
        JPanel pickBtn = new JPanel(new BorderLayout());
        pickBtn.setBackground(Colors.getBackgroundColor());
        JButton pickAll = new JButton("Pick All");
        pickAll.setBackground(Colors.getDarkGreen());
        pickBtn.add(pickAll);
        pickBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, pickBtn.getMinimumSize().height));

        
        this.scrollPane = new JScrollPane(this.plants);
        this.plants.setLayout(new BorderLayout());
        /*
        try {
            this.controller.getAllPlant().forEach(e -> {
                if (e.getCondition().equals(true)) {
                    JToggleButton btn = new JToggleButton();
                    btn.setLayout(new BorderLayout());
                    btn.setIcon(getPlantIcon(e.getPlant()));
                    btn.setText(e.getName());
                    btn.setEnabled(false);
                    this.plantsBtns.add(btn);
                }
           });
        } catch (NullPointerException e2) {
            System.out.println("NullPointerException toBePickedView");
            JToggleButton btn = new JToggleButton();
            btn.setText("There are no plants to pick");
            btn.setEnabled(false);
            this.plantsBtns.add(btn);
            pickAll.setEnabled(false);
        }
        

        //create button group of plants
        this.plantsBtns.forEach(b -> {
            flowersBtnGroup.add(b);
            this.plants.add(b);
        });
        //set plant status color
        for (JToggleButton btn : plantsBtns) {
            this.plants.add(btn);
        }
        */
        this.tablePnl = new JPanel(new BorderLayout());
        this.plants.add(tablePnl, BorderLayout.NORTH);
        content.add(textPnl);
        content.add(scrollPane);
        content.add(pickBtn);
        pickAll.addActionListener(l -> this.controller.clearAll());

        this.setBackground(Colors.getGreenhouseColor());
        this.setContentPane(content);
        this.pack();
        this.setVisible(false);
        try {
            this.rebuildTable(GreenhouseControllerImpl.getInstance().getPlantsToPickToday().getToPickTable());
        } catch (NullPointerException e) {
            JToggleButton btn = new JToggleButton();
            btn.setText("There are no plants to pick");
            btn.setEnabled(false);
            this.plants.add(btn);
            pickAll.setEnabled(false);
            }
        }
    
    
    public void rebuildTable(final Object[][] plantsToPick) {
        final DefaultTableModel dtm = new DefaultTableModel(plantsToPick, TABLE_COLUMNS) {
            /**
             * 
             */
    
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(final int row, final int column) {
                return false;
            }
        };
        this.table = new JTable(dtm);
        this.table.getSelectionModel().addListSelectionListener(x -> {
            final int row = this.table.convertRowIndexToModel(this.table.getSelectedRow());
            this.controller.selectPlant(row);
        });
        this.tablePnl.removeAll();
        JScrollPane tableScrollPane = new JScrollPane(this.table);
        tableScrollPane.setBackground(Colors.getBackgroundColor());
        this.tablePnl.add(tableScrollPane, BorderLayout.NORTH);
        tablePnl.setBackground(Colors.getBackgroundColor());
        this.validate();
        this.repaint();
    }

}

