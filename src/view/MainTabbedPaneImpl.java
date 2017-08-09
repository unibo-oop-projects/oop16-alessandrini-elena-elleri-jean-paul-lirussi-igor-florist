package view;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Toolkit;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import javax.imageio.ImageIO;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
/**
 * main tabbed view of the program.
 *
 */
public class MainTabbedPaneImpl extends JFrame implements MainTabbedPane, View {

    /**
     * 
     */
    private static final long serialVersionUID = 5997570723709134592L;
    private final JTabbedPane tabbedPane; //main tabbed pane
    private final List<JPanel> tabs; //list of the tabs of the tabbed pane, each one can be accessed by pushing associated button
    /**
     * constructor.
     */
    public MainTabbedPaneImpl() {

        this.tabs = new ArrayList<>(); //new array of tabs
        this.tabbedPane = new JTabbedPane(JTabbedPane.LEFT); //creates the tabbed pane
        this.getContentPane().add(tabbedPane); //adds content to the JTabbedPane
        this.setSize(Toolkit.getDefaultToolkit().getScreenSize()); //sets the size according to the screen size
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setTitle("The Blooming Florist");
        //sets the icon of the program
        try {
            this.setIconImage(ImageIO.read(new File("res/the_blooming_florist.png")));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static JPanel setTab(final String title, final Icon icon) {
        JPanel button = new JPanel(new GridLayout()); //main JPanel
        JLabel titleLabel = new JLabel(title); //title of the panel
        JLabel icn = new JLabel(icon); //icon of the panel
        titleLabel.setHorizontalAlignment(JLabel.CENTER); //sets position of the title
        button.add(titleLabel, BorderLayout.LINE_START); //adds the title to the panel
        button.add(icn, BorderLayout.LINE_END); //sets position of the icon
        //button.setAlignmentX(JPanel.CENTER_ALIGNMENT); //aligns the JPanel on the x-axis
        //button.setAlignmentY(JPanel.CENTER_ALIGNMENT); //aligns the JPanel on the y-axis
        return button;
    }
    //method that adds the tab to the tabbed pane
    @Override
    public void addTab(final JPanel tab, final String title, final Icon icon) {
        this.tabs.add(tab); //adds tab to the array of tabs
        this.tabbedPane.addTab(title, tab); //adds tabs to the tabbed pane
        this.tabbedPane.setComponentAt(this.tabbedPane.getTabCount() - 1, setTab(title, icon)); //sets the tabs as components of the tabbed pane
        this.validate();
    }
    @Override
    public void goToTab(final Component selectedTab) {
        this.tabbedPane.setSelectedComponent(selectedTab);
    }
    @Override
    public void replaceTab(final Component nextTab, final Component previousTab) {
        final int index = tabbedPane.indexOfComponent(previousTab);
        final Component prevoiusTabContent = this.tabbedPane.getComponentAt(index);
        this.tabs.set(index, (JPanel) nextTab);
        this.tabbedPane.remove(previousTab);
        this.tabbedPane.add(nextTab, index);
        this.tabbedPane.setTabComponentAt(index, prevoiusTabContent);
        this.validate();
    }

    @Override
    public void init() {
        // TODO Auto-generated method stub
    }

}
