package view;

import java.awt.Dimension;
import java.awt.Toolkit;

import javax.swing.BoxLayout;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;

public class ChoosingPanelImpl extends JPanel implements ChoosingPanel {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public static int PROPORTION = 4;
		
	public ChoosingPanelImpl() {

		this.setLayout(new BoxLayout(this, BoxLayout.PAGE_AXIS));
		this.setVisible(true);
		this.setBackground(Colors.getBackgroundColor());
		final Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        final int sw = (int) screen.getWidth();
        final int sh = (int) screen.getHeight();
		this.setPreferredSize(new Dimension(sw / PROPORTION, sh));
		this.setMaximumSize(this.getPreferredSize()); 
		this.setMinimumSize(this.getPreferredSize());
	}

	@Override
	public void setBorderName(String name) {
		this.setBorder(new TitledBorder(name));
		
	}

	
	
}
	
