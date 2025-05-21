package seng201.team86.RaceSimulation;


import org.junit.jupiter.api.Test;
import seng201.team86.Enums.Route;

/**
 * this makessure that all enum returns that have Strings link to the correct files
 *IE no typos in the flavour text
 */
public class enumTest {
    @Test
    public void enumRoadTypeTest() {
        for (Route i :
             Route.values()) {
            String route = i.toString();
            if (route.contains("GR")) {
                assert i.getStats().get(2).contains("Gravel");
            }
            else if (route.contains("TR")) {
                assert i.getStats().get(2).contains("Asphalt");
            }
            else if (route.contains("DR")) {
                assert i.getStats().get(2).contains("Dirt");
            }

        }
    }
}
