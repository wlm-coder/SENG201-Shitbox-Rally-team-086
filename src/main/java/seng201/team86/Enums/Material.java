package seng201.team86.Enums;

import javafx.scene.paint.Color;

public enum Material {
    DIRT,
    GRAVEL,
    ASPHALT,
    OFF_TRACK;

    /**
     * Static method to get the Material as an Enum from a String
     * @param s The string to convert to an enum
     * @return An enum representing the material.
     */
    public static Material fromString(String s) {
        return switch (s.toUpperCase()){
            case "DIRT" -> DIRT;
            case "GRAVEL" -> GRAVEL;
            case "ASPHALT" -> ASPHALT;
            case "OFF_ROAD" -> OFF_TRACK;
            default -> throw new RuntimeException(String.format("Material %s does not exist",s));
        };
    }

    /**
     * Get the color of a material for rendering.
     * @return The javafx.scene.paint Color of this material.
     */
    public Color getColor() {
        return switch (this) {
            case DIRT -> Color.SADDLEBROWN; // Brownish color for dirt
            case GRAVEL -> Color.GRAY;      // Grayish color for gravel
            case ASPHALT -> Color.BLACK;    // Dark color for asphalt
            case OFF_TRACK -> Color.PINK; // No road should ever be OFF_ROAD and hence is a nice bug pink.
        };
    }

    /**
     * Get the traction coefficient of the material for physics simulations. (Friction coefficient)
     * @return The coefficient of traction (friction) of the material. Between 0-1.
     */
    public double getTractionCoeffecient(){
        return switch (this) { // 0-1 scale
            case DIRT -> 0.65; // Brownish color for dirt
            case GRAVEL -> 0.82;      // Grayish color for gravel
            case ASPHALT -> .95;    // Dark color for asphalt
            case OFF_TRACK -> .45;
        };
    }

    /**
     * Check if the Material is an on or off-road type material. (For car modifiers.)
     * @return Boolean; True if the material is off-road, False if on a road (Like asphalt)
     */
    public boolean isOffRoad(){
        return switch (this) {
            case DIRT,GRAVEL, OFF_TRACK -> true;
            case ASPHALT -> false;
        };
    }

    /**
     * Get the color for the center line of the road.
     * @return The center line color.
     */
    public Color getCetnerLineColor() {
        return switch (this){
            case DIRT -> Color.SANDYBROWN;
            case GRAVEL -> Color.WHITE;
            case ASPHALT -> Color.YELLOW;
            case OFF_TRACK -> Color.PURPLE;
        };
    }
}
