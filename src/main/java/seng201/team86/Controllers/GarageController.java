package seng201.team86.Controllers;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.beans.value.ChangeListener;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.beans.value.ObservableValue;

import seng201.team86.CarParts.*;
import seng201.team86.services.DataServiceController;
import seng201.team86.services.GarageServices;
import seng201.team86.services.SceneSwitcher;


import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.Objects;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

/**
 * The main Garage controller. a lot of stuff is directly done here
 * instead of dealing with the service as its a new one every time you load it
 * if stuff needs to be permanant its stored throught the DSC and all its services
 */

public class GarageController implements Initializable {
    enum parts {car, engine, suspension, fuel_tanks, tyres, brakes}

@FXML
private Button Retire;
    @FXML
    private Label racesRemaining;
    @FXML
    private ImageView Reference_Image;
    @FXML
    private Button RaceButton;
    @FXML
    private Button BuySell;
    @FXML
    private Label Current_Car;
    @FXML
    private Label MONEYYYYYY;
    @FXML
    private ListView<String> Parts_Picker;
    @FXML
    private ListView<String> Typre_Picker;
    @FXML
    private ListView<String> stats;
    @FXML
    private Label Flavour_txt;
    @FXML
    private Button secondRaceButton;
    private String imagePathString;


    // for all of the various part options
    private GarageServices services = DataServiceController.garageServices;
    private final String[] parts_picker_list = {"Cars", "Engines", "Suspension", "Fuel Tanks", "Tyres", "Brakes"};
    //these are directly linked on purpose as there is a new garage created every time, but the parts lists stay the same.
    public List<Car> Cars_List = services.carList;
    public List<Suspension> Suspension_List = services.suspensionList;
    public List<Fuel_tanks> Fuel_tanks_list = services.fuelTanksList;
    public List<Engine> Engine_List = services.engineList;
    public List<brakes> Brakes_list = services.brakesList;
    public List<Tyres> Tyres_list = services.tyresList;
    private List<String> Picker_List;
    private parts Part_Type;
    //this one is just used for quickly saving the part info if its not the car
    private Car_parts temp_part;

    private int Index_Pos;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        racesRemaining.setText("Races: " + DataServiceController.User.getCurrentRaceNumber() + "/" + DataServiceController.User.getNoOfRaces());
        MONEYYYYYY.setText("Money: " + DataServiceController.User.getMoney());
        Current_Car.setText("Current Car: " + DataServiceController.User.getCurrentCar().getCarName());
        imagePathString = DataServiceController.Mirage.getImagePath();
        RaceButton.setDisable(true);
        BuySell.setDisable(true);

        Parts_Picker.getItems().addAll(parts_picker_list);
        Parts_Picker.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<String>() {


            // this is all for changing the second list view thing, i know it looks like yandere sim levels of if else statements but it works
            @Override
            public void changed(ObservableValue<? extends String> arg0, String arg1, String arg2) {
                if (Objects.equals(Parts_Picker.getSelectionModel().getSelectedItem(), "Cars")) {
                    Picker_List = Cars_List.stream().map(Car::getCarName).collect(Collectors.toList());
                    Typre_Picker.getItems().clear();
                    Typre_Picker.getItems().addAll(Picker_List);
                    Part_Type = parts.car;
                    Car_Preloader(Cars_List);
                } else if (Objects.equals(Parts_Picker.getSelectionModel().getSelectedItem(), "Engines")) {
                    Picker_List = Engine_List.stream().map(Engine::getName).collect(Collectors.toList());
                    Typre_Picker.getItems().clear();
                    Typre_Picker.getItems().addAll(Picker_List);
                    Part_Type = parts.engine;
                    Preloader(Engine_List.getFirst());

                } else if (Objects.equals(Parts_Picker.getSelectionModel().getSelectedItem(), "Suspension")) {
                    Picker_List = Suspension_List.stream().map(Suspension::getName).collect(Collectors.toList());
                    Typre_Picker.getItems().clear();
                    Typre_Picker.getItems().addAll(Picker_List);
                    Part_Type = parts.suspension;
                    Preloader(Suspension_List.getFirst());

                } else if (Objects.equals(Parts_Picker.getSelectionModel().getSelectedItem(), "Fuel Tanks")) {
                    Picker_List = Fuel_tanks_list.stream().map(Fuel_tanks::getName).collect(Collectors.toList());
                    Typre_Picker.getItems().clear();
                    Typre_Picker.getItems().addAll(Picker_List);
                    Part_Type = parts.fuel_tanks;
                    Preloader(Fuel_tanks_list.getFirst());
                } else if (Objects.equals(Parts_Picker.getSelectionModel().getSelectedItem(), "Tyres")) {
                    Picker_List = Tyres_list.stream().map(Tyres::getName).collect(Collectors.toList());
                    Typre_Picker.getItems().clear();
                    Typre_Picker.getItems().addAll(Picker_List);
                    Part_Type = parts.tyres;
                    Preloader(Tyres_list.getFirst());
                } else if (Objects.equals(Parts_Picker.getSelectionModel().getSelectedItem(), "Brakes")) {
                    Picker_List = Brakes_list.stream().map(brakes::getName).collect(Collectors.toList());
                    Typre_Picker.getItems().clear();
                    Typre_Picker.getItems().addAll(Picker_List);
                    Part_Type = parts.brakes;
                    Preloader(Brakes_list.getFirst());
                }
            }

        });
        Typre_Picker.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> arg5, String arg3, String arg4) {
                Index_Pos = Typre_Picker.getSelectionModel().getSelectedIndex();
                switch (Part_Type) {
                    case parts.car: {
                        Switch_item(Cars_List.get(Index_Pos));
                        Switch_buttons(Cars_List.get(Index_Pos));
                        break;
                    }
                    case parts.engine: {
                        temp_part = Engine_List.get(Index_Pos);
                        Switch_item(temp_part);
                        Switch_buttons(temp_part);
                        break;
                    }
                    case parts.suspension: {
                        temp_part = Suspension_List.get(Index_Pos);
                        Switch_item(temp_part);
                        Switch_buttons(temp_part);
                        break;
                    }
                    case parts.fuel_tanks: {
                        temp_part = Fuel_tanks_list.get(Index_Pos);
                        Switch_item(temp_part);
                        Switch_buttons(temp_part);
                        break;
                    }
                    case parts.tyres: {
                        temp_part = Tyres_list.get(Index_Pos);
                        Switch_item(temp_part);
                        Switch_buttons(temp_part);

                        break;
                    }
                    case parts.brakes: {
                        Switch_item(Brakes_list.get(Index_Pos));
                        Switch_buttons(Brakes_list.get(Index_Pos));
                        break;
                    }
                }
            }
        });
    }

    /**
     * the buy button for the garage
     * it doesnt matter if its a part or a car, it will figure it out
     * @param event
     */
    @FXML
    void BuySell(ActionEvent event) {
        if (Part_Type == parts.car) {
            // checks if its the stock car and automatically switches it out so you dont have to equip it
            if(DataServiceController.User.getCurrentCar().equals(DataServiceController.Stock_Car)){
                DataServiceController.User.changeCurrentCar(Cars_List.get(Index_Pos));
                Current_Car.setText("Current Car: " + DataServiceController.User.getCurrentCar().getCarName());
            }
            services.buyItem(Cars_List.get(Index_Pos));
            Switch_buttons(Cars_List.get(Index_Pos));
            Switch_item(Cars_List.get(Index_Pos));
        } else {
            services.buyItem(temp_part);
            Switch_item(temp_part);
            Switch_buttons(temp_part);
        }

    }

    /**
     * the equip button acts as the equip, select and race button for cars and parts
     * @param event
     * @throws IOException
     */
    @FXML
    void EquipRace(ActionEvent event) throws IOException {
        //first checks if its a car, if not it will think its a part and will equip it onto the current car
        if ((Part_Type == parts.car) && RaceButton.getText().equals("Select")) {
            DataServiceController.User.changeCurrentCar(Cars_List.get(Index_Pos));
            Current_Car.setText("Current Car: " + DataServiceController.User.getCurrentCar().getCarName());
            Switch_buttons(DataServiceController.User.getCurrentCar());
        } else if ((Part_Type == parts.car) && RaceButton.getText().equals("Race")) {
            SceneSwitcher.switchToMap();
        }
        else if (RaceButton.getText().equals("Repair")) {
            DataServiceController.garageServices.repairCar(Cars_List.get(Index_Pos));
            Switch_buttons(Cars_List.get(Index_Pos));
        }
        else {
            try {
                switch (Part_Type) {
                    case parts.engine: {
                        DataServiceController.User.getCurrentCar().changePart((Engine) temp_part);
                        break;
                    }
                    case parts.suspension: {
                        DataServiceController.User.getCurrentCar().changePart((Suspension) temp_part);
                        break;
                    }
                    case parts.brakes: {
                        DataServiceController.User.getCurrentCar().changePart((brakes) temp_part);
                        break;
                    }
                    case parts.tyres: {
                        DataServiceController.User.getCurrentCar().changePart((Tyres) temp_part);
                        break;
                    }
                    case parts.fuel_tanks: {
                        DataServiceController.User.getCurrentCar().changePart((Fuel_tanks) temp_part);
                    }

                }
                Switch_item(temp_part);
                Switch_buttons(temp_part);
            } catch (Exception e) {
                Flavour_txt.setText("null pointer caught, please select a car first");
            }

        }



    }

    @FXML
    void retireEarly(ActionEvent event) throws IOException {
        DataServiceController.gameOverService.updateReasonForGameOver("You Chose to Retire");
        SceneSwitcher.switchToGameOver();
    }
    @FXML
    void raceSecond(ActionEvent event) throws IOException {
        if (DataServiceController.User.getCurrentCar()!=(DataServiceController.Stock_Car)) {
            SceneSwitcher.switchToMap();
        }
    }



    /**
     * switches the image, text and name of the currently selected part
     * @param part
     */
    private void Switch_item(Car_parts part) {
        //switches all of the text stuff for car parts
        stats.getItems().clear();
        stats.getItems().addAll(part.getStatString());
        Flavour_txt.setText(part.getFlavourText());
        Image thing = new Image(getClass().getResourceAsStream(part.getImage()));
        Reference_Image.setImage(thing);
    }

    /**
     * switches the image, text and name of the currently selected car
     * @param car
     */
    private void Switch_item(Car car) {
        //switches all of the text stuff for cars
        stats.getItems().clear();
        stats.getItems().addAll(car.getStatString());
        Flavour_txt.setText(car.getFlavourText());
        Image thing = new Image(getClass().getResourceAsStream(car.getImagePath()));
        Reference_Image.setImage(thing);
    }
/**
 * switches the buttons for the selected car
 * @param car
 */
    private void Switch_buttons(Car car) {
        //switches all buttons and money for cars
        MONEYYYYYY.setText("Money: " + DataServiceController.User.getMoney() + "");

        if (car.isitBought()) {
            BuySell.setText("Sell (" + car.getSellPrice() + ")");
            RaceButton.setDisable(false);
            try {


                if (DataServiceController.User.getCurrentCar() == car) {
                    RaceButton.setText("Race");
                    BuySell.setText("Cannot Sell Current Car");
                    BuySell.setDisable(true);
                } else {
                    RaceButton.setText("Select");
                    BuySell.setDisable(false);
                }
            } catch (Exception e) {
                RaceButton.setText("Select");
                BuySell.setDisable(false);
            }

        }
        else {
            BuySell.setText("Buy (" + car.getBuyPrice() + ")");
            BuySell.setDisable(false);
            RaceButton.setText("Buy First");
            RaceButton.setDisable(true);
        }
        //the car brake down is seperated as it can ovverite the select and race button
        if (car.isBroken()){
            RaceButton.setText("Repair");
        }

    }

    /**
     * switches the buttons for the car parts
     * @param part
     */
    private void Switch_buttons(Car_parts part) {
        //switches the buttons and money for all car parts
        MONEYYYYYY.setText("Money: " + DataServiceController.User.getMoney() + "");
        if (part.isBought()) {
            BuySell.setText("Sell (" + part.getSellPrice() + ")");
            if ((part.getLinkedCar().equals(DataServiceController.User.getCurrentCar()) && !DataServiceController.User.getCurrentCar().equals(DataServiceController.Stock_Car))) {
                RaceButton.setText("Equipped");
                RaceButton.setDisable(true);
                BuySell.setDisable(true);
                BuySell.setText("Cannot Sell Equipped Parts");

            } else {
                RaceButton.setText("Equip");
                RaceButton.setDisable(false);
                BuySell.setDisable(false);
                Switch_item(part);
            }
        } else if (DataServiceController.User.getCurrentCar().equals(DataServiceController.Stock_Car)) {
            BuySell.setText("Select a car first");
            RaceButton.setDisable(true);
            BuySell.setDisable(true);
            RaceButton.setText("Buy first");
        } else {
            BuySell.setText("Buy (" + part.getBuyPrice() + ")");
            RaceButton.setDisable(true);
            RaceButton.setText("Buy First");
            BuySell.setDisable(false);
        }

    }

    /**
     * preloads the car parts at the start of selection
     * @param part
     */
    private void Preloader(Car_parts part) {
        //all this does is stop the bug of the buttons not loading when first opening a list by making it always go to the first one
        temp_part = part;
        Switch_item(part);
        Switch_buttons(part);
    }

    /**
     * preloads the car at the start of selection
     * @param list
     */
    private void Car_Preloader(List<Car> list) {

        BuySell.setDisable(false);
        RaceButton.setDisable(true);
        Switch_item(list.getFirst());
        Switch_buttons(list.getFirst());
    }

}


