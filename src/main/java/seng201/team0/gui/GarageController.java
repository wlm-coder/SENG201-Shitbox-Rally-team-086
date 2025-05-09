package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.beans.value.ChangeListener;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;


import javafx.beans.value.ObservableValue;
import javafx.stage.Stage;
import seng201.team0.gui.DataServiceController;

import seng201.team0.models.*;
import seng201.team0.services.Username;


import java.io.IOException;
import java.net.URL;
import java.sql.Ref;
import java.util.List;
import java.util.Objects;
import java.util.ResourceBundle;
import java.util.stream.Collectors;



public class GarageController implements Initializable {
    enum parts {car, engine, suspension, fuel_tanks, tyres, brakes}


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

    private String imagePathString;


    // for all of the various part options
    private final String[] parts_picker_list = {"Cars", "Engines", "Suspension", "Fuel Tanks", "Tyres", "Brakes"};
public List<Car> Cars_List = List.of(DataServiceController.Quatro, DataServiceController.Mirage, DataServiceController.Porche, DataServiceController.Supra, DataServiceController.Legacy);
public List<Suspension> Suspension_List = List.of(DataServiceController.rally_sus, DataServiceController.sus_street, DataServiceController.track_sus);
public List<Fuel_tanks> Fuel_tanks_list = List.of(DataServiceController.tank, DataServiceController.big_tank, DataServiceController.massive_tank);
public List<Engine> Engine_List = List.of(DataServiceController.V6, DataServiceController.V8, DataServiceController.V10, DataServiceController.Two_Rotor, DataServiceController.Three_Rotor, DataServiceController.Four_Rotor, DataServiceController.Hybrid, DataServiceController.EE_Hybrid, DataServiceController.Max_Hybrid);
public List<brakes> Brakes_list = List.of(DataServiceController.drum_brakes, DataServiceController.disc_brakes, DataServiceController.elec_brakes);
public List<Tyres> Tyres_list = List.of(DataServiceController.gen_tyres, DataServiceController.off_tyres, DataServiceController.on_tyres);
 private List<String> Picker_List;
 private parts Part_Type;
private garage_Services services = new garage_Services();
//this one is just used for quickly saving the part info if its not the car
private Car_parts temp_part;

    private int Index_Pos;



    @Override
public void initialize(URL url, ResourceBundle resourceBundle) {
        racesRemaining.setText(DataServiceController.User.getCurrent_race_number()+"/"+DataServiceController.User.getNo_of_races());
        MONEYYYYYY.setText("Money: " +DataServiceController.User.getMoney());
        Current_Car.setText("Current Car: " + DataServiceController.User.getCurrentCar().getCarname());
        imagePathString = DataServiceController.Mirage.getImage_path();
        System.out.println(Reference_Image.getImage().getUrl());
        RaceButton.setDisable(true);
        BuySell.setDisable(true);

    Parts_Picker.getItems().addAll(parts_picker_list);
        Parts_Picker.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<String>() {


            // this is all for changing the second list view thing, i know it looks like yandere sim levels of if else statements but it works
            @Override
            public void changed(ObservableValue<? extends String> arg0, String arg1, String arg2) {
                if (Objects.equals(Parts_Picker.getSelectionModel().getSelectedItem(), "Cars")) {
                    Picker_List = Cars_List.stream().map(Car::getCarname).collect(Collectors.toList());
                    Typre_Picker.getItems().clear();
                    Typre_Picker.getItems().addAll(Picker_List);
                    Part_Type = parts.car;
                    Car_Preloader(Cars_List);
                }
                else if (Objects.equals(Parts_Picker.getSelectionModel().getSelectedItem(), "Engines")) {
                    Picker_List = Engine_List.stream().map(Engine::Get_Name).collect(Collectors.toList());
                    Typre_Picker.getItems().clear();
                    Typre_Picker.getItems().addAll(Picker_List);
                    Part_Type = parts.engine;
                    Preloader(Engine_List.getFirst());

                }
                else if (Objects.equals(Parts_Picker.getSelectionModel().getSelectedItem(), "Suspension")) {
                    Picker_List = Suspension_List.stream().map(Suspension::Get_Name).collect(Collectors.toList());
                    Typre_Picker.getItems().clear();
                    Typre_Picker.getItems().addAll(Picker_List);
                    Part_Type = parts.suspension;
                    Preloader(Suspension_List.getFirst());

                }
                else if (Objects.equals(Parts_Picker.getSelectionModel().getSelectedItem(), "Fuel Tanks")) {
                    Picker_List = Fuel_tanks_list.stream().map(Fuel_tanks::Get_Name).collect(Collectors.toList());
                    Typre_Picker.getItems().clear();
                    Typre_Picker.getItems().addAll(Picker_List);
                    Part_Type = parts.fuel_tanks;
                    Preloader(Fuel_tanks_list.getFirst());
                }
                else if (Objects.equals(Parts_Picker.getSelectionModel().getSelectedItem(), "Tyres")) {
                    Picker_List = Tyres_list.stream().map(Tyres::Get_Name).collect(Collectors.toList());
                    Typre_Picker.getItems().clear();
                    Typre_Picker.getItems().addAll(Picker_List);
                    Part_Type = parts.tyres;
                    Preloader(Tyres_list.getFirst());
                }
                else if (Objects.equals(Parts_Picker.getSelectionModel().getSelectedItem(), "Brakes")) {
                    Picker_List = Brakes_list.stream().map(brakes::Get_Name).collect(Collectors.toList());
                    Typre_Picker.getItems().clear();
                    Typre_Picker.getItems().addAll(Picker_List);
                    Part_Type = parts.brakes;
                    Preloader(Brakes_list.getFirst());
                }
            }

            });
        Typre_Picker.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> arg5, String arg3, String arg4){
                Index_Pos = Typre_Picker.getSelectionModel().getSelectedIndex();
                switch (Part_Type){case parts.car:{
                    Switch_item(Cars_List.get(Index_Pos));
                    Switch_buttons(Cars_List.get(Index_Pos));
                break;}
                case parts.engine:{
                    temp_part = Engine_List.get(Index_Pos);
                        Switch_item(temp_part);
                        Switch_buttons(temp_part);
                break;}
                    case parts.suspension:{
                        temp_part = Suspension_List.get(Index_Pos);
                        Switch_item(temp_part);
                        Switch_buttons(temp_part);
                    break;}
                    case parts.fuel_tanks:{
                        temp_part = Fuel_tanks_list.get(Index_Pos);
                        Switch_item(temp_part);
                        Switch_buttons(temp_part);
                    break;}
                    case parts.tyres:{
                        temp_part = Tyres_list.get(Index_Pos);
                       Switch_item(temp_part);
                       Switch_buttons(temp_part);

                    break;}
                    case parts.brakes:{
                        Switch_item(Brakes_list.get(Index_Pos));
                        Switch_buttons(Brakes_list.get(Index_Pos));
                        break;
                    }
                }
            }});
    }

    @FXML
    void BuySell(ActionEvent event) {
        if(Part_Type == parts.car){
            services.buy_Item(Cars_List.get(Index_Pos));
            Switch_buttons(Cars_List.get(Index_Pos));
            Switch_item(Cars_List.get(Index_Pos));
        }
        else{services.buy_Item(temp_part);
        Switch_item(temp_part);
        Switch_buttons(temp_part);}

    }
    @FXML
    void EquipRace(ActionEvent event) throws IOException {
        //first checks if its a car, if not it will think its a part and will equip it onto the current car
        if((Part_Type == parts.car) && RaceButton.getText().equals("Select")){
            DataServiceController.User.change_current_car(Cars_List.get(Index_Pos));
            Current_Car.setText("Current Car: " + DataServiceController.User.getCurrentCar().getCarname());
            RaceButton.setText("Race");
        }
        else if ((Part_Type == parts.car) && RaceButton.getText().equals("Race")){
            SceneSwitcher.switchToRace((Stage)((Node)event.getSource()).getScene().getWindow());
        }
        else{
            try{       switch(Part_Type){
                case parts.engine: {
                    DataServiceController.User.getCurrentCar().change_part((Engine) temp_part);
                    break;
                }
                case parts.suspension: {
                    DataServiceController.User.getCurrentCar().change_part((Suspension) temp_part);
                    break;
                }
                case parts.brakes: {
                    DataServiceController.User.getCurrentCar().change_part((brakes) temp_part);
                    break;
                }
                case parts.tyres: {
                    DataServiceController.User.getCurrentCar().change_part((Tyres) temp_part);
                    break;
                }
                case parts.fuel_tanks: {
                    DataServiceController.User.getCurrentCar().change_part((Fuel_tanks) temp_part);
                }

            }
             Switch_item(temp_part);
                Switch_buttons(temp_part);
            }

            catch(Exception e){Flavour_txt.setText("null pointer caught, please select a car first");}

            }


    }
private void Switch_item(Car_parts part){
    stats.getItems().clear();
    stats.getItems().addAll(part.get_stat_string());
    Flavour_txt.setText(part.Get_Flavour_Text());
    Image thing = new Image(getClass().getResourceAsStream(part.Get_image()));
    Reference_Image.setImage(thing);
}
private void Switch_item(Car car){
    stats.getItems().clear();
    stats.getItems().addAll(car.get_stat_string());
    Flavour_txt.setText(car.getFlavour_text());
    Image thing = new Image(getClass().getResourceAsStream(car.getImage_path()));
    Reference_Image.setImage(thing);
    }
private void Switch_buttons(Car car){
    MONEYYYYYY.setText("Money: " +DataServiceController.User.getMoney()+"");

    if (car.isit_Bought()){BuySell.setText("Sell");
            RaceButton.setDisable(false);
            try{if(DataServiceController.User.getCurrentCar() == car) {
                RaceButton.setText("Race");}
            else {RaceButton.setText("Select");}}
            catch(Exception e){
            RaceButton.setText("Select");}}
        else {BuySell.setText("Buy");
            BuySell.setDisable(false);
            RaceButton.setText("Buy First");
        RaceButton.setDisable(true);}

}
private void Switch_buttons(Car_parts part){
        MONEYYYYYY.setText("Money: " +DataServiceController.User.getMoney()+"");
    if (part.Is_Bought()){
        BuySell.setText("Sell");
        if ((part.Get_Linked_car().equals(DataServiceController.User.getCurrentCar())&&! DataServiceController.User.getCurrentCar().equals(DataServiceController.Stock_Car)) ) {
            RaceButton.setText("Equipped");
            RaceButton.setDisable(true);
            

        }
        else{
            RaceButton.setText("Equip");
            RaceButton.setDisable(false);
            BuySell.setDisable(false);
            Switch_item(part);
    }
    }
    else {BuySell.setText("Buy");
        RaceButton.setDisable(true);
    RaceButton.setText("Buy First");
    BuySell.setDisable(false);}

}
private void Preloader(Car_parts part){
        //all this does is stop the bug of the buttons not loading when first opening a list by making it always go to the first one
    temp_part = part;
    Switch_item(part);
    Switch_buttons(part);
}
private void Car_Preloader(List<Car> list){

        BuySell.setDisable(false);
        RaceButton.setDisable(true);
    Switch_item(list.getFirst());
    Switch_buttons(list.getFirst());
}

}


