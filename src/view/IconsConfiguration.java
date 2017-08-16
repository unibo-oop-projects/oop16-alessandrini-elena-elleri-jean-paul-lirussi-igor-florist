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

    private static final String PATH = "res/";
    private static final IconsConfiguration ICONS = new IconsConfiguration();

    private final Optional<Image> tbfIcon;
    private final Optional<Icon> employeesIcon;
    private final Optional<Icon> greenhouseIcon;
    private final Optional<Icon> infoIcon;
    private final Optional<Icon> lilyIcon;
    private final Optional<Icon> roseIcon;
    private final Optional<Icon> settingsIcon;
    private final Optional<Icon> sunflowerIcon;
    private final Optional<Icon> tulipIcon;

    private IconsConfiguration() {
        this.tbfIcon = createImage(PATH.concat("the_blooming_florist.png"));
        this.employeesIcon = createIcon(PATH.concat("employees.png"));
        this.greenhouseIcon = createIcon(PATH.concat("greenhouse_view.png"));
        this.infoIcon = createIcon(PATH.concat("info.png"));
        this.lilyIcon = createIcon(PATH.concat("lily.png"));
        this.roseIcon = createIcon(PATH.concat("rose.png"));
        this.settingsIcon = createIcon(PATH.concat("settings.png"));
        this.sunflowerIcon = createIcon(PATH.concat("sunflower.png"));
        this.tulipIcon = createIcon(PATH.concat("tulip.png"));

    }

    private Optional<Image> createImage(final String path) {
        return Optional.ofNullable(new ImageIcon(this.getClass().getResource(path)).getImage());
    }

    //creates an icon given a path
    private Optional<Icon> createIcon(final String path) {
        return Optional.ofNullable(new ImageIcon(this.getClass().getResource(path)));
    }


    public Optional<Image> getTbfIcon() {
        return this.tbfIcon;
    }

    public Optional<Icon> getEmployeesIcon() {
        return this.employeesIcon;
    }

    public Optional<Icon> getGreenhouseIcon() {
        return this.greenhouseIcon;
    }

    public Optional<Icon> getInfoIcon() {
        return this.infoIcon;
    }

    public Optional<Icon> getLilyIcon() {
        return this.lilyIcon;
    }

    public Optional<Icon> getRoseIcon() {
        return this.roseIcon;
    }

    public Optional<Icon> getSettingsIcon() {
        return this.settingsIcon;
    }

    public Optional<Icon> getSunflowerIcon() {
        return this.sunflowerIcon;
    }

    public Optional<Icon> getTulipIcon() {
        return this.tulipIcon;
    }

    public static IconsConfiguration getIcons() {
        return ICONS;
    }

}
