package controller;

import model.Sunflower;
import model.GenericPT;
import model.Lily;
import model.Plant;
import model.Rose;
import model.Tulip;
import view.IconsConfiguration;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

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
        ROSE("rose", IconsConfiguration.getConfig().
                getRoseIcon(), 0, 40, pt -> new Rose(pt)), 
        TULIP("tulip", IconsConfiguration.getConfig().
                getTulipIcon(), 0, 40, pt -> new Tulip(pt)), 
        SUNFLOWER("daisy", IconsConfiguration.getConfig().
                getSunflowerIcon(), 0, 40, pt -> new Sunflower(pt)), 
        LILY("lily", IconsConfiguration.getConfig().
                getLilyIcon(), 0, 40, pt -> new Lily(pt)), 
        GENERIC("generic plant type", IconsConfiguration.getConfig().
                getGenericPlantIcon(), 0, 40, pt -> new GenericPlant(pt));

        private final String name;
        private final Optional<Icon> iconPath;
        private final int startValue, maxValue;
        private final Function<Plant, Plant> decoration;

        /**
         * 
         * @param name
         * @param icon
         * @param startValue
         * @param maxValue
         * @param decoration
         */
        PlantType(final String name, 
                  final Optional<Icon> icon, 
                  final int startValue, 
                  final int maxValue,
                  final Function<Plant, Plant> decoration) {
            this.name = name;
            this.iconPath = icon;
            this.startValue = startValue;
            this.maxValue = maxValue;
            this.decoration = decoration;
        }

        public String getName() {
            return this.name;
        }

        public Optional<Icon> getIconPath() {
            return this.iconPath;
        }

        public int getMaxValue() {
            return this.maxValue;
        }

        public Function<Plant, Plant> getDecoration() {
            return this.decoration;
        }

        public int getStartValue() {
            return startValue;
        }
    }
}
