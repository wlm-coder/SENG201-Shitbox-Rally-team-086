package seng201.team0.services;


/**
 * An enum for controlling the weather for all the maps
 * used for both strings and for checking to see if a storm blows over the track
 * @author sam
 */

public enum Weather {
    SUNNY,
    CLOUDY,
    OVERCAST,
    RAINY,
    STORMY,
    HURRICANE;

    /**
     * converts the string into a number for the routes
     * @return double
     */
    public double getWeatherDouble() {
        return switch (this){
            case SUNNY -> 0.0;
            case CLOUDY -> 0.2;
            case OVERCAST -> 0.3;
            case RAINY -> 0.5;
            case STORMY -> 0.9;
            case HURRICANE -> 1.0;
        };
    }

}
