package seng201.team0.race;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Car;
import seng201.team0.services.DataServiceController;
import seng201.team0.services.GarageServices;
import seng201.team0.services.Username;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
public class garageTest {
    /**
     * test the backend of the garage
     *
     */
    @BeforeEach
void setUp() {
        DataServiceController dataServiceController = new DataServiceController();
        DataServiceController.Init_Go("Test Username", 1, 5);
    }


    @Test
    void testBuy() {

        DataServiceController.garageServices.buyItem(DataServiceController.Quatro);
        assertEquals(700, DataServiceController.User.getMoney());
}

    /**
     * tests both buying and selling cars is not the same
     */
    @Test void testSell(){
        DataServiceController.garageServices.buyItem(DataServiceController.Quatro);
        DataServiceController.garageServices.buyItem(DataServiceController.Quatro);

    assertEquals(825, DataServiceController.User.getMoney());
}
@Test
    void testUpdate(){
        DataServiceController.garageServices.updateShop();
        assertEquals(310, DataServiceController.Quatro.getBuyPrice());
}


}
