package seng201.team0;
//* this is where everything is loaded from
import seng201.team0.services.DataServiceController;
import seng201.team0.services.ShitboxRallyInitialiser;

/**
 * Default entry point class
 * @author seng201 teaching team
 */
public class App {

    /**
     * Entry point which runs the javaFX application
     * Due to how JavaFX works we must call DataServiceController.launchWrapper() from here,
     * trying to run DataServiceController itself will cause an error
     * @param args program arguments from command line
     */
    public static void main(String[] args) {
        ShitboxRallyInitialiser.launchWrapper(args);
    }
}
