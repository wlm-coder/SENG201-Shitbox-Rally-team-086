package seng201.team0.services;

import java.util.ArrayList;
import java.util.List;

import static seng201.team0.services.Weather.*;

/**
 * the enum for controlling all of the different track layouts
 * @author sam
 */
public enum Route {

        itaR1GR,
        itaR1GRreversed,
        itaR1TR,
    itaR1TRreversed,
    itaR2GR,
    itaR2GRreversed,
    itaR2TR,
    itaR2TRreversed,
    itaR3GR,
    itaR3GRreversed,
    itaR3TR,
    itaR3TRreversed,
    jpR1DR,
    jpR1DRreversed,
    jpR1GR,
    jpR1GRreversed,
    jpR1TR,
    jpR1TRreversed,
    jpR2DR,
        jpR2DRreversed,
    jpR2TR,
    jpR2TRreversed,
    jpR3DR,
    jpR3DRreversed,
    jpR3TR,
    jpR3TRreversed,
    nzR1GR,
    nzR1GRreversed,
    nzR1GR2,
    nzR1GR2reversed,
    nzR2DR2,
    nzR2DR2reversed,
    nzR2GR,
    nzR2GRreversed,
    nzR2TR,
    nzR2TRreversed,
    nzR3GR,
    nzR3GRreversed,
    nzR3TR,
    nzR3TRreversed,
    nzR3TR2,
    nzR3TR2reversed;

        public String getImagePath() {
            String imagePath = this.toString();
            if (imagePath.endsWith("reversed")){imagePath.replace("reversed","");}
            return "resources/gameData/RouteImages/"+ imagePath;
        }
        
        public Weather getWeather(){
            return switch (this){
                case itaR1GR, itaR1GRreversed, itaR1TR, itaR1TRreversed, itaR2GR, itaR2GRreversed, itaR3TR,
                     itaR3TRreversed, jpR2DRreversed -> SUNNY;
                case itaR2TR, itaR2TRreversed, jpR1GR, jpR1GRreversed, jpR2DR -> CLOUDY;
                case itaR3GR, nzR3TRreversed, nzR3TR, nzR2TR, nzR2GRreversed, itaR3GRreversed, jpR1TR, jpR1TRreversed,
                     jpR3DR, jpR3DRreversed, nzR1GR, nzR1GRreversed, nzR2DR2reversed, nzR2GR -> OVERCAST;
                case jpR1DR, nzR3TR2reversed, nzR3GRreversed, jpR1DRreversed, nzR1GR2, nzR1GR2reversed, nzR2DR2 -> RAINY;
                case jpR2TR, nzR3TR2, jpR2TRreversed -> STORMY;
                case jpR3TR, nzR3GR, nzR2TRreversed, jpR3TRreversed -> HURRICANE;
            };
        }
        public String getWeatherString(){
return switch (this.getWeather()){
    case SUNNY -> "Sunny";
    case CLOUDY -> "Cloudy";
    case OVERCAST -> "Overcast";
    case RAINY -> "Rainy";
    case STORMY-> "Stormy";
    case HURRICANE -> "Hurricane";
    
};
        }
        public List<String> getStats(){
            List<String> stats = new ArrayList<>();
            switch (this){
                case itaR1GR ->{
                        String difficulty = "Difficulty: easy";
                        String flavour = "1st italian route";
                        String roadType = "Road Type: Gravel";
                        String Weather = "Weather: " +this.getWeatherString(); 
                        String Length = "Length: 10KM";
                        String noOfPetrol = "0";
                        stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }


                case itaR1GRreversed -> {
                    String difficulty = "Difficulty: easy";
                    String flavour = "1st italian route reversed";
                    String roadType = "Road Type: Gravel";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case itaR1TR -> {
                    String difficulty = "Difficulty: easy";
                    String flavour = "1st italian route";
                    String roadType = "Road Type: Asphalt";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case itaR1TRreversed -> {
                    String difficulty = "Difficulty: easy";
                    String flavour = "st italian route";
                    String roadType = "Road Type: Asphalt";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case itaR2GR -> {
                    String difficulty = "Difficulty: easy";
                    String flavour = "2nd italian route";
                    String roadType = "Road Type: Gravel";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case itaR2GRreversed -> {
                    String difficulty = "Difficulty: easy";
                    String flavour = "2nd italian route reversed";
                    String roadType = "Road Type: Gravel";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case itaR2TR -> {
                    String difficulty = "Difficulty: easy";
                    String flavour = "2nd italian route";
                    String roadType = "Road Type: Asphalt";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case itaR2TRreversed -> {
                    String difficulty = "Difficulty: easy";
                    String flavour = "2nd italian route reversed";
                    String roadType = "Road Type: Asphalt";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case itaR3GR -> {
                    String difficulty = "Difficulty: easy";
                    String flavour = "3rd italian route";
                    String roadType = "Road Type: Gravel";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case itaR3GRreversed -> {
                    String difficulty = "Difficulty: easy";
                    String flavour = "3rd italian route reversed";
                    String roadType = "Road Type: Gravel";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case itaR3TR -> {
                    String difficulty = "Difficulty: easy";
                    String flavour = "3rd italian route";
                    String roadType = "Road Type: Asphalt";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case itaR3TRreversed -> {
                    String difficulty = "Difficulty: easy";
                    String flavour = "3rd italian route reversed";
                    String roadType = "Road Type: Asphalt";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case jpR1DR -> {
                    String difficulty = "Difficulty: Medium";
                    String flavour = "1st Japanese Route";
                    String roadType = "Road Type: Dirt";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case jpR1DRreversed -> {
                    String difficulty = "Difficulty: Medium";
                    String flavour = "1st Japanese Route Reversed";
                    String roadType = "Road Type: Dirt";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case jpR1GR -> {
                    String difficulty = "Difficulty: Medium";
                    String flavour = "1st Japanese Route";
                    String roadType = "Road Type: Gravel";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case jpR1GRreversed -> {
                    String difficulty = "Difficulty: Medium";
                    String flavour = "1st Japanese Route reversed";
                    String roadType = "Road Type: Gravel";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case jpR1TR -> {
                    String difficulty = "Difficulty: Medium";
                    String flavour = "1st Japanese Route";
                    String roadType = "Road Type: Asphalt";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case jpR1TRreversed -> {
                    String difficulty = "Difficulty: Medium";
                    String flavour = "11st Japanese Route reversed";
                    String roadType = "Road Type: Asphalt";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case jpR2DR -> {
                    String difficulty = "Difficulty: Hard";
                    String flavour = "2nd Japanese Route";
                    String roadType = "Road Type: Dirt";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case jpR2DRreversed -> {
                    String difficulty = "Difficulty: Hard";
                    String flavour = "2nd Japanese Route reversed";
                    String roadType = "Road Type: Dirt";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case jpR2TR -> {
                    String difficulty = "Difficulty: Medium";
                    String flavour = "2nd Japanese Route";
                    String roadType = "Road Type: Asphalt";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case jpR2TRreversed -> {
                    String difficulty = "Difficulty: Medium";
                    String flavour = "2nd Japanese Route reversed";
                    String roadType = "Road Type: Asphalt";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case jpR3DR -> {
                    String difficulty = "Difficulty: Hard";
                    String flavour = "3rd Japanese Route";
                    String roadType = "Road Type: Dirt";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case jpR3DRreversed -> {
                    String difficulty = "Difficulty: Hard";
                    String flavour = "3rd Japanese Route reversed";
                    String roadType = "Road Type: Dirt";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case jpR3TR -> {
                    String difficulty = "Difficulty: Hard";
                    String flavour = "3rd Japanese Route";
                    String roadType = "Road Type: Asphalt";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case jpR3TRreversed -> {
                    String difficulty = "Difficulty: Hard";
                    String flavour = "3rd Japanese Route reversed";
                    String roadType = "Road Type: Asphalt";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case nzR1GR -> {
                    String difficulty = "Difficulty: Medium";
                    String flavour = "1st kiwi route";
                    String roadType = "Road Type: Gravel";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case nzR1GRreversed -> {
                    String difficulty = "Difficulty: Medium";
                    String flavour = "1st kiwi route reversed";
                    String roadType = "Road Type: Gravel";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case nzR1GR2 -> {
                    String difficulty = "Difficulty: Hard";
                    String flavour = "1st kiwi route option 2";
                    String roadType = "Road Type: Gravel";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case nzR1GR2reversed -> {
                    String difficulty = "Difficulty: Hard";
                    String flavour = "1st kiwi route option 2 reversed";
                    String roadType = "Road Type: Gravel";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case nzR2DR2 -> {
                    String difficulty = "Difficulty: Medium";
                    String flavour = "2nd kiwi route";
                    String roadType = "Road Type: Dirt";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case nzR2DR2reversed -> {
                    String difficulty = "2nd kiwi route reversed";
                    String flavour = "1st italian route";
                    String roadType = "Road Type: Dirt";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case nzR2GR -> {
                    String difficulty = "Difficulty: Hard";
                    String flavour = "2nd kiwi route";
                    String roadType = "Road Type: Gravel";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case nzR2GRreversed -> {
                    String difficulty = "Difficulty: Hard";
                    String flavour = "2nd kiwi route";
                    String roadType = "Road Type: Gravel";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case nzR2TR -> {
                    String difficulty = "Difficulty: Hard";
                    String flavour = "2nd kiwi route";
                    String roadType = "Road Type: Asphalt";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case nzR2TRreversed -> {
                    String difficulty = "Difficulty: Medium";
                    String flavour = "2nd kiwi route reversed";
                    String roadType = "Road Type: Asphalt";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case nzR3GR -> {
                    String difficulty = "Difficulty: Hard";
                    String flavour = "3rd kiwi route";
                    String roadType = "Road Type: Gravel";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case nzR3GRreversed -> {
                    String difficulty = "Difficulty: Hard";
                    String flavour = "3rd kiwi route reversed";
                    String roadType = "Road Type: Gravel";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case nzR3TR -> {
                    String difficulty = "Difficulty: Medium";
                    String flavour = "3rd kiwi route";
                    String roadType = "Road Type: Asphalt";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case nzR3TRreversed -> {
                    String difficulty = "Difficulty: Hard";
                    String flavour = "3rd kiwi route reversed";
                    String roadType = "Road Type: Asphalt";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case nzR3TR2 -> {
                    String difficulty = "Difficulty: Hard";
                    String flavour = "3rd kiwi route option 2";
                    String roadType = "Road Type: Asphalt";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
                case nzR3TR2reversed -> {
                    String difficulty = "Difficulty: Hard";
                    String flavour = "3rd kiwi route option 2 reversed";
                    String roadType = "Road Type: Asphalt";
                    String Weather = "Weather: " +this.getWeatherString();
                    String Length = "Length: 10KM";
                    String noOfPetrol = "0";
                    stats = List.of(difficulty,flavour,roadType,Weather,Length,noOfPetrol);
                }
            }
            return stats;
        }

public String getName(){
            return switch (this){
                case itaR1GR -> "Ita R1 gravel";
                case itaR1GRreversed -> "Ita R1 gravel reversed";
                case itaR1TR -> "Ita R1 Ashpalt";
                case itaR1TRreversed -> "Ita R1 Ashpalt reversed";
                case itaR2GR -> "Ita R2 gravel";
                case itaR2GRreversed -> "Ita R2 gravel reversed";
                case itaR2TR -> "Ita R2 Ashpalt";
                case itaR2TRreversed -> "Ita R2 Ashpalt reversed";
                case itaR3GR -> "Ita R3 gravel";
                case itaR3GRreversed -> "Ita R3 gravel reversed";
                case itaR3TR -> "Ita R3 Ashpalt";
                case itaR3TRreversed -> "Ita R3 Ashpalt reversed";
                case jpR1DR -> "JP R1 gravel";
                case jpR1DRreversed -> "JP R1 gravel reversed";
                case jpR1GR -> "JP R1 gravel reversed";
                case jpR1GRreversed -> "JP R1 gravel reversed";
                case jpR1TR -> "JP R1 Ashpalt";
                case jpR1TRreversed ->  "JP R1 Ashpalt reversed";
                case jpR2DR -> "JP R2D gravel";
                case jpR2DRreversed -> "JP R2D gravel reversed";
                case jpR2TR -> "JP R2 Ashpalt";
                case jpR2TRreversed -> "JP R2 Ashpalt reversed";
                case jpR3DR -> "JP R3D gravel";
                case jpR3DRreversed -> "JP R3D gravel reversed";
                case jpR3TR -> "JP R3 Ashpalt";
                case jpR3TRreversed -> "JP R3 Ashpalt reversed";
                case nzR1GR -> "NZ R1 gravel";
                case nzR1GRreversed -> "NZ R1 gravel reversed";
                case nzR1GR2 -> "NZ R1 gravel reversed";
                case nzR1GR2reversed -> "NZ R1 gravel reversed";
                case nzR2DR2 -> "NZ R2D gravel";
                case nzR2DR2reversed -> "NZ R2D gravel reversed";
                case nzR2GR -> "NZ R2 gravel";
                case nzR2GRreversed -> "NZ R2 gravel reversed";
                case nzR2TR -> "NZ R2 Ashpalt";
                case nzR2TRreversed -> "NZ R2 Ashpalt reversed";
                case nzR3GR -> "NZ R3 gravel";
                case nzR3GRreversed -> "NZ R3 gravel reversed";
                case nzR3TR -> "NZ R3 Ashpalt";
                case nzR3TRreversed ->  "NZ R3 Ashpalt reversed";
                case nzR3TR2 -> "NZ R3 Ashpalt";
                case nzR3TR2reversed -> "NZ R3 Ashpalt reversed";
            };
}

}
