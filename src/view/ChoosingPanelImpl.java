package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Toolkit;

import javax.swing.BoxLayout;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;
/**
 * panel that allows the user to choose different options.
 *
 */
public class ChoosingPanelImpl extends JPanel implements ChoosingPanel {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    /**
     * used to set panel size.
     */
    public static final int PROPORTION = 4;
    /**
     * background color
     */
    private static final Color BACKGROUNDCOLOR = new Color(220, 237, 200);
    /**
     * constructor.
     */
    public ChoosingPanelImpl() {

        this.setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));
        this.setVisible(true);
        this.setBackground(BACKGROUNDCOLOR);
        final Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        final int sw = (int) screen.getWidth();
        final int sh = (int) screen.getHeight();
        this.setPreferredSize(new Dimension(sw / PROPORTION, sh));
        this.setMaximumSize(this.getPreferredSize());
        this.setMinimumSize(this.getPreferredSize());
    }
    /**
     * method that quickly allows to set a border name to the panel.
     */
    @Override
    public void setBorderName(final String name) {
        this.setBorder(new TitledBorder(name));

    }

}