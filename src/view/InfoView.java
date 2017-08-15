package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Image;

import javax.swing.Box;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
/**
 * info view.
 *
 */
public class InfoView extends JPanel implements View {

    /**
     * 
     */
    private static final long serialVersionUID = -1849749696533486845L;
    /**
     * 
     */
    public InfoView() {

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(10, 1));

        ImageIcon imageIcon = new ImageIcon(new ImageIcon("res/the_blooming_florist.png").getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT));
        JLabel ciao = new JLabel();
        ciao.setIcon(imageIcon);

        JLabel title = new JLabel("THE BLOOMING FLORIST");
        title.setHorizontalAlignment(JLabel.CENTER);

        JLabel text = new JLabel("Created and develop by");
        text.setHorizontalAlignment(JLabel.CENTER);
        JLabel name = new JLabel("Alessandrini Elena");
        name.setHorizontalAlignment(JLabel.CENTER);
        JLabel name1 = new JLabel("Elleri Jean Paul");
        name1.setHorizontalAlignment(JLabel.CENTER);
        JLabel name2 = new JLabel("Lirussi Igor");
        name2.setHorizontalAlignment(JLabel.CENTER);


        panel.add(Box.createVerticalGlue());
        panel.add(title, BorderLayout.CENTER);
        panel.add(Box.createVerticalGlue());

        panel.add(text, BorderLayout.CENTER);
        panel.add(name, BorderLayout.CENTER);
        panel.add(name1, BorderLayout.CENTER);
        panel.add(name2, BorderLayout.CENTER);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, panel.getMinimumSize().height));
        panel.setBackground(Colors.getBackgroundColor());

        this.add(ciao, BorderLayout.CENTER);
        this.add(panel, BorderLayout.CENTER);
        this.setBackground(Colors.getBackgroundColor());



    }

    @Override
    public void init() {
        this.setVisible(true);
    }

}