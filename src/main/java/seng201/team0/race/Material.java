package seng201.team0.race;

import javafx.scene.paint.Color;

public enum Material {
    DIRT,
    GRAVEL,
    ASPHALT,
    OFF_ROAD;

    public Color getColor() {
        return switch (this) {
            case DIRT -> Color.SADDLEBROWN; // Brownish color for dirt
            case GRAVEL -> Color.GRAY;      // Grayish color for gravel
            case ASPHALT -> Color.BLACK;    // Dark color for asphalt
            case OFF_ROAD -> Color.PINK; // No road should ever be OFF_ROAD and hence is a nice bug pink.
        };
    }

    public double getTractionCoeffecient(){
        return switch (this) {
            case DIRT -> 0.5; // Brownish color for dirt
            case GRAVEL -> 0.8;      // Grayish color for gravel
            case ASPHALT -> .95;    // Dark color for asphalt
            case OFF_ROAD -> .2;    // Dark color for asphalt
        };
    }public double getSlippingCoeffecient(){
        return switch (this) {
            case DIRT -> 0.5; // Brownish color for dirt
            case GRAVEL -> 0.4;      // Grayish color for gravel
            case ASPHALT -> 0;    // Dark color for asphalt
            case OFF_ROAD -> 0;    // Dark color for asphalt
        };
    }

}
