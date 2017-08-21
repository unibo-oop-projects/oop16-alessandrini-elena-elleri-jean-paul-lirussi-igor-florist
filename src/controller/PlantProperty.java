package controller;

import model.Plant;
import view.IconsConfiguration;
import java.util.Optional;

import javax.swing.Icon;

/**
 * A public interface that contains all the {@link Plants} properties.
 *
 */
public interface PlantProperty {

    /**
     * Enumeration that contains all the {@link Plant} type.
     *
     */
    enum PlantType {
        ROSE("rose", IconsConfiguration.getIcons().
                getRoseIcon()), 
        TULIP("tulip", IconsConfiguration.getIcons()
                .getTulipIcon()), 
        SUNFLOWER("daisy", IconsConfiguration.getIcons().
                getSunflowerIcon()), 
        LILY("lily", IconsConfiguration.getIcons().
                getLilyIcon()), 
        GENERIC("generic plant type", IconsConfiguration.getIcons().
                getGreenhouseIcon());

        private final String name;
        private final Optional<Icon> iconPath;

        /**
         * 
         * @param name
         * @param icon
         */
        PlantType(final String name, 
                  final Optional<Icon> icon) {
            this.name = name;
            this.iconPath = icon;
        }

        public String getName() {
            return this.name;
        }

        public Optional<Icon> getIconPath() {
            return this.iconPath;
        }
    }
}
