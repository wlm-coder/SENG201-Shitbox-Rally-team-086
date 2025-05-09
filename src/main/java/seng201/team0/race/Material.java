package seng201.team0.race;

import javafx.scene.paint.Color;

public enum Material {
    DIRT,
    GRAVEL,
    ASPHALT;

    public Color getColor() {
        return switch (this) {
            case DIRT -> Color.SADDLEBROWN; // Brownish color for dirt
            case GRAVEL -> Color.GRAY;      // Grayish color for gravel
            case ASPHALT -> Color.BLACK;    // Dark color for asphalt
        };
    }

    public double getTractionCoeffecient(){
        return switch (this) {
            case DIRT -> 0.5; // Brownish color for dirt
            case GRAVEL -> 0.8;      // Grayish color for gravel
            case ASPHALT -> .95;    // Dark color for asphalt
        };
    }

}
