package seng201.team0.services;

public enum Weather {
    SUNNY,
    CLOUDY,
    OVERCAST,
    RAINY,
    STORMY,
    HURRICANE;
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
