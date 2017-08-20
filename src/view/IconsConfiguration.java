package view;

import java.awt.Image;
import java.util.Optional;

import javax.swing.Icon;
import javax.swing.ImageIcon;
/**
 * configures the icon used inside the program.
 *
 */
public final class IconsConfiguration {

    private static final String PATH = System.getProperty("file.separator");
    private static final IconsConfiguration SINGLETON = new IconsConfiguration();

    private final Optional<Image> tbfIcon;
    private final Optional<Icon> employeesIcon;
    private final Optional<Icon> greenhouseIcon;
    private final Optional<Icon> infoIcon;
    private final Optional<Icon> lilyIcon;
    private final Optional<Icon> roseIcon;
    private final Optional<Icon> sunflowerIcon;
    private final Optional<Icon> tulipIcon;

    /**
     * A easy builder for all the {@link Icons}.
     * 
     */
    private IconsConfiguration() {
        //this.tbfIcon = createImage("res" + System.getProperty("file.separator") + "the_booming_florist.png");
        this.tbfIcon = createImage(PATH.concat("the_blooming_florist.png"));
        this.employeesIcon = createIcon(PATH.concat("employees.png"));
        this.greenhouseIcon = createIcon(PATH.concat("generic.png"));
        this.infoIcon = createIcon(PATH.concat("info.png"));
        this.lilyIcon = createIcon(PATH.concat("lily.png"));
        this.roseIcon = createIcon(PATH.concat("rose.png"));
        this.sunflowerIcon = createIcon(PATH.concat("sunflower.png"));
        this.tulipIcon = createIcon(PATH.concat("tulip.png"));
    }

    /**
     * This method create an {@link Image} given in path.
     * 
     * @param path
     *      used for create the {@link Image}
     * @return
     *      the {@link Image}
     */
    private Optional<Image> createImage(final String path) {
        
        return Optional.ofNullable(new ImageIcon(this.getClass().getResource(path)).getImage());
    }

    /**
     * This method creates an {@link Icon} given a path.
     * 
     * @param path
     *      used for create the {@link Icon}
     * @return
     *      the {@link Icon}
     */
    private Optional<Icon> createIcon(final String path) {
        return Optional.ofNullable(new ImageIcon(this.getClass().getResource(path)));
    }


    /**
     * This method return the "The Blooming Florist" {@link Icon}.
     * 
     * @return
     *      the {@link Icon}
     */
    public Optional<Image> getTbfIcon() {
        return this.tbfIcon;
    }

    /**
     * This method return the "Employee" {@link Icon}.
     * 
     * @return
     *      the {@link Icon}
     */
    public Optional<Icon> getEmployeesIcon() {
        return this.employeesIcon;
    }

    /**
     * This method return the "Greenhouse" {@link Icon}.
     * 
     * @return
     *      the {@link Icon}
     */
    public Optional<Icon> getGreenhouseIcon() {
        return this.greenhouseIcon;
    }

    /**
     * This method return the "Info" {@link Icon}.
     * 
     * @return
     *      the {@link Icon}
     */
    public Optional<Icon> getInfoIcon() {
        return this.infoIcon;
    }

    /**
     * This method return the "Lily" {@link Icon}.
     * 
     * @return
     *      the {@link Icon}
     */
    public Optional<Icon> getLilyIcon() {
        return this.lilyIcon;
    }

    /**
     * This method return the "Rose" {@link Icon}.
     * 
     * @return
     *      the {@link Icon}
     */
    public Optional<Icon> getRoseIcon() {
        return this.roseIcon;
    }

    /**
     * This method return the "Sunflower" {@link Icon}.
     * 
     * @return
     *      the {@link Icon}
     */
    public Optional<Icon> getSunflowerIcon() {
        return this.sunflowerIcon;
    }

    /**
     * This method return the "Tulip" {@link Icon}.
     * 
     * @return
     *      the {@link Icon}
     */
    public Optional<Icon> getTulipIcon() {
        return this.tulipIcon;
    }

    /**
     * This method return the SINGLETON.
     * 
     * @return
     *      the SINGLETON
     */
    public static IconsConfiguration getIcons() {
        return IconsConfiguration.SINGLETON;
    }

}
