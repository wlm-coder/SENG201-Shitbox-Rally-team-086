package seng201.team0.services;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import seng201.team0.gui.OpeningScreen;
import seng201.team0.models.*;

import java.io.IOException;

/**
 * Data Service Controller, or DSC
 * Controls all of the incoming and outcoming data instead of passing it from scene to scene.
 * makes life a whole lot easier when dealing with the usenames and such, as its only init'ed once
 * at the start and can be modified by any scene
 *
 * @author sam
 * <p>
 * Global variables - William
 * @author William
 */


public class DataServiceController extends Application {

    /**
     * Opens the gui with the fxml content specified in resources/fxml/main.fxml
     *
     * @param primaryStage The current fxml stage, handled by javaFX Application class
     * @throws IOException if there is an issue loading fxml file
     */

    // initialising all the STOCK parts
    public static Engine Stock_Engine = new Engine("Stock engine", "stock engine", 0, 0, 0, 1, 1, 1, "location");
    public static Suspension Stock_Suspension = new Suspension("Stock Suspension", "stock Suspension", 0, 0, 0, 1, "location");
    public static Tyres Stock_Tyres = new Tyres("Stock Tyres", "stock Tyres", 0, 0, 0, 1, 1, "location");
    public static Fuel_tanks Stock_Fuel_Tanks = new Fuel_tanks("Stock Fuel tanks", "stock Fuel tanks", 0, 0, 0, 0, "location");
    public static brakes Stock_brakes = new brakes("Stock brakes", "stock brakes", 0, 0, 0, 1, "location");
    // this is used in case the current car is null
    public static Car Stock_Car = new Car("No car", "No car", 0, 0, 0, 0, 0, 0, 0, 0, 0, "location","location");
    // initialising all the CARS
    public static Car Quatro = new Car("Antons Quatro", "Once a Group B legend, Now your friends main car. works most of the time, and still can rally the windy gravel farm roads you always dreamed about",
            180, 1.5, 1, 2, 125, 0.75, 129, 300, 125, "/ImageIcons/Materials/quatro_garage.png", "/ImageIcons/Materials/Quatro_topdown.png");
    public static Car Mirage = new Car("Mums Mirage", "Somehow this old thing Still works. Rolled at least once, and has more holes than rust. Not advised to be taken off paved roads for safety reasons",
            100, 3, 0.5, 1, 75, 0.5, 75, 150, 50, "/ImageIcons/Materials/Mirage_image.png", "/ImageIcons/Materials/mirage_topdown.png");
    public static Car Porche = new Car("Dads 924", "Found in an old shed and running a Van engine, this thing is not the fastest car on the road, however it is a sports car, and still is a menace behind the right driver."
            , 200, 2, 3, 1.25, 140, 0.8, 124, 500, 300, "/ImageIcons/Materials/924_image.png", "/ImageIcons/Materials/porche_topdown.png");
    public static Car Supra = new Car("Marks Supra", "Famous through both a Movie series and an Anime, this thing packs one serious punch. Best driven to girlypop "
            , 250, 2, 1.25, 3, 210, 0.7, 141, 600, 500, "/ImageIcons/Materials/Supra_Image.png", "/ImageIcons/Materials/Supara_topdown.png");
    public static Car Legacy = new Car("Tonies Legacy", "A legendary mid 90s rally car that won several world championships. this one has been kitted out to blow car alarms while winning any rally thrown at it.",
            270, 3, 3, 3, 150, 0.9, 146, 1000, 750, "/ImageIcons/Materials/Subaru_Image.png", "/ImageIcons/Materials/Legacy_topdown.png");
    // initialising all the ENGINES
    public static Engine V6 = new Engine("Inline V6", "the most basic engine you could think of, thrown into pretty much every car you could think of.",
            100, 90, 20, 1.5, 1, 1.5, "/ImageIcons/Materials/v6_image.png");
    public static Engine V8 = new Engine("Inline V8", "now this packs some serious power, mainly seen in Muscle cars and JDM but at a higher fuel consumption than a V6"
            , 250, 225, 25, 2, 0.9, 2, "/ImageIcons/Materials/v8_image.png");
    public static Engine V10 = new Engine("Inline V10", "Aproaching Supercar levels of power, might be hard to control in the wrong car.",
            600, 500, 30, 5, 0.8, 3, "/ImageIcons/Materials/V10_image.png");
    public static Engine Two_Rotor = new Engine("Two Rotor", "The spinning doritos sacrifices all resemblance of fuel efficiency for maximum power output.\n"
            , 150, 125, 10, 4, 0.8, 2, "/ImageIcons/Materials/R1.png");
    public static Engine Three_Rotor = new Engine("Three Engine", "More rotors, more power, more fuel burnt\n"
            , 300, 200, 15, 5, 0.75, 3.5, "/ImageIcons/Materials/R2.png");
    public static Engine Four_Rotor = new Engine("Four Rotor", "This engine Won the 1991 Le Man with its eye watering power, so just be a bit careful with it\n"
            , 800, 600, 20, 6, 0.7, 5, "/ImageIcons/Materials/R3.png");
    public static Engine Hybrid = new Engine("Straight 4 Hybrid", "if you want fuel efficiency, go with a hybrid\n",
            75, 25, 25, 1, 2, 1, "/ImageIcons/Materials/hybrid_base_image.png");
    public static Engine EE_Hybrid = new Engine("Straight 4 EE", "an even more efficient variant of the Straight 4\n",
            150, 75, 30, 1, 3, 1.5, "/ImageIcons/Materials/hybrid_V2_image.png");
    public static Engine Max_Hybrid = new Engine("Straight 6 Hybrid:\n", "The most efficient Hybrid engine on the market right now\n"
            , 500, 250, 35, 1, 4, 2, "/ImageIcons/Materials/hybrid_V3_image.png");
    // initialising all the TYRES
    public static Tyres gen_tyres = new Tyres("General Purpose Tyres", "Nice, well made tyres for wherever you want to drive\n"
            , 250, 50, 5, 2, 2, "/ImageIcons/Materials/general_tyre.png");
    public static Tyres off_tyres = new Tyres("Off-Road Tyres", "If your not too sure if theres even going to be a road where your going, take these\n",
            300, 25, 5, 0.5, 5, "/ImageIcons/Materials/off_road_tyre.png");
    public static Tyres on_tyres = new Tyres("Street tyres", "When you need grip, speed and not a lot of potholes\n",
            300, 50, 5, 5, 0.5, "/ImageIcons/Materials/Street_tyre_image.png");
    // initialising all the FUEL TANKS
    public static Fuel_tanks tank = new Fuel_tanks("Fuel Tanks", "An extra tank or two in the back cant hurt!\n",
            50, 25, 10, 50, "/ImageIcons/Materials/fuel_can_base.png");
    public static Fuel_tanks big_tank = new Fuel_tanks("Extra fuel tanks", "maybe a custom one is in order\n",
            100, 25, 15, 100, "/ImageIcons/Materials/fuel_can_upgraded_se.png");
    public static Fuel_tanks massive_tank = new Fuel_tanks("Extra Extra Fuel Tanks", "now this might be a bit much\n",
            300, 25, 20, 250, "/ImageIcons/Materials/fuel_can_max_se.png");
    // initialising all the SUSPENSION
    public static Suspension sus_street = new Suspension("Street Suspension", "A basic upgrade meant for a 17 year old\n",
            100, 50, 5, 2, "/ImageIcons/Materials/sus_base_image.png");
    public static Suspension track_sus = new Suspension("Track Suspension", "Suspension meant for the slightly more sophisticated Mechanic\n",
            200, 150, 2, 3, "/ImageIcons/Materials/sus_mk2_image.png");
    public static Suspension rally_sus = new Suspension("Rally Suspension", "For when you really have money to burn\n"
            , 400, 350, 3, 5, "/ImageIcons/Materials/sus_mk3_image.png");
    //initialising all the BRAKES
    public static brakes drum_brakes = new brakes("Drum Brakes", "good old school brakes are better than bad modern ones",
            25, 25, 5, 2, "/ImageIcons/Materials/drum_brakes_image.png");
    public static brakes disc_brakes = new brakes("Disc Brakes", "more modern, efficient brakes that allow for faster decceleration\n",
            50, 45, 5, 4, "/ImageIcons/Materials/disc_brakes.png");
    public static brakes elec_brakes = new brakes("electric disk brakes", "highly complicated, perfectly engineered brakes\n",
            100, 80, 5, 8, "/ImageIcons/Materials/electric_brakes.png");

    //any other things that will be initialised
    public static Username User;
    public static GarageServices garageServices = new GarageServices();
    public static GameOverService gameOverService = new GameOverService();

    /**
     * this is where the actual app is loaded from when it's passed from APP
     *
     * @param primaryStage
     * @throws IOException
     */
    @Override
    public void start(Stage primaryStage) throws IOException {
        FXMLLoader baseLoader = new FXMLLoader(getClass().getResource("/fxml/OpeningScreen.fxml"));
        Parent root = baseLoader.load();

        OpeningScreen baseController = baseLoader.getController();
        baseController.init(primaryStage);
        SceneSwitcher.setPrimaryStage(primaryStage); // Parse the primaryStage for the scene switcher to use.

        // Setup the scene and main window.
        primaryStage.setTitle("Shitbox Rally");
        Scene scene = new Scene(root, 1920, 1080);
        primaryStage.setFullScreen(true);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * Initialsied the Users account to be acseesed through the DSC
     *
     * @param Username
     * @param Difficutly
     * @param races
     */
    public static void Init_Go(String Username, int Difficutly, int races) {
        User = new Username(Username, Difficutly, races);
    }

    /**
     * Launches the FXML application, this is called from App.java
     * errors out and does not run
     *
     * @param args command line arguments
     */
    public static void launchWrapper(String[] args) {
        System.out.println("Starting app...");
        System.out.println("The current working dir: " + System.getProperty("user.dir"));
        launch(args);
    }

    public static void mapList() {
        //i know this is broken, it'll be broken until the maps are added
//        return maps;
    }


}

