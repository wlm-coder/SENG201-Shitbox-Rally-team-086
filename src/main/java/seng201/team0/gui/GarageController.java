package seng201.team0.gui;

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
import seng201.team0.gui.DataServiceController;
import seng201.team0.models.*;


import java.net.URL;
import java.sql.Ref;
import java.util.List;
import java.util.Objects;
import java.util.ResourceBundle;
import java.util.stream.Collectors;



public class GarageController implements Initializable {
    enum parts {car, engine, suspension, fuel_tanks, tyres, brakes};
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
    private Label Stats;

    @FXML
    private Label Flavour_txt;

    private String imagePathString;


    // for all of the various part options
    private String[] parts_picker_list = {"Cars", "Engines", "Suspension", "Fuel Tanks", "Tyres", "Brakes"};
public List<Car> Cars_List = List.of(DataServiceController.Quatro, DataServiceController.Mirage, DataServiceController.Porche, DataServiceController.Supra, DataServiceController.Legacy);
public List<Suspension> Suspension_List = List.of(DataServiceController.rally_sus, DataServiceController.sus_street, DataServiceController.track_sus);
public List<Fuel_tanks> Fuel_tanks_list = List.of(DataServiceController.tank, DataServiceController.big_tank, DataServiceController.massive_tank);
public List<Engine> Engine_List = List.of(DataServiceController.V6, DataServiceController.V8, DataServiceController.V10, DataServiceController.Two_Rotor, DataServiceController.Three_Rotor, DataServiceController.Four_Rotor, DataServiceController.Hybrid, DataServiceController.EE_Hybrid, DataServiceController.Max_Hybrid);
public List<brakes> Brakes_list = List.of(DataServiceController.drum_brakes, DataServiceController.disc_brakes, DataServiceController.elec_brakes);
public List<Tyres> Tyres_list = List.of(DataServiceController.gen_tyres, DataServiceController.off_tyres, DataServiceController.on_tyres);
 private List<String> Picker_List;
 private parts Part_Type;
   private GarageServices garageServices = new GarageServices();
private int Index_Pos;



    @Override
public void initialize(URL url, ResourceBundle resourceBundle) {
        MONEYYYYYY.setText(DataServiceController.User.getMoney()+"");
        imagePathString = DataServiceController.Mirage.getImage_path();
        Reference_Image = new ImageView();
        Reference_Image.setImage(new Image(imagePathString));
//        Reference_Image.setImage(new Image("/Materials//Mirage_image.png") );
//        Reference_Image.setImage(new Image(DataServiceController.Mirage.getImage_path()) );
        //Reference_Image.isManaged();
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
                        Switch_item(Engine_List.get(Index_Pos));
                        Switch_buttons(Engine_List.get(Index_Pos));
                break;}
                    case parts.suspension:{
                        Switch_item(Suspension_List.get(Index_Pos));
                        Switch_buttons(Suspension_List.get(Index_Pos));
                    break;}
                    case parts.fuel_tanks:{
                        Switch_item(Fuel_tanks_list.get(Index_Pos));
                        Switch_buttons(Fuel_tanks_list.get(Index_Pos));
                    break;}
                    case parts.tyres:{
                       Switch_item(Tyres_list.get(Index_Pos));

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
        switch (Part_Type) {case parts.car:{garageServices.Money_updater(Cars_List.get(Index_Pos));
        Switch_buttons(Cars_List.get(Index_Pos));}
            case parts.brakes:{garageServices.Money_updater(Brakes_list.get(Index_Pos));
                Switch_buttons(Brakes_list.get(Index_Pos));}
            case parts.engine:{garageServices.Money_updater(Engine_List.get(Index_Pos));
            Switch_buttons(Engine_List.get(Index_Pos));}
            case parts.tyres:{garageServices.Money_updater(Tyres_list.get(Index_Pos));
            Switch_buttons(Tyres_list.get(Index_Pos));}
            case parts.suspension:{garageServices.Money_updater(Suspension_List.get(Index_Pos));
            Switch_buttons(Suspension_List.get(Index_Pos));}
            case parts.fuel_tanks:{garageServices.Money_updater(Fuel_tanks_list.get(Index_Pos));
            Switch_buttons(Fuel_tanks_list.get(Index_Pos));}
        }


    }
    @FXML
    void EquipRace(ActionEvent event) {

    }
private void Switch_item(Car_parts part){
    Stats.setText(part.Get_Name());
    Flavour_txt.setText(part.Get_Flavour_Text());
    Image thing = new Image(getClass().getResourceAsStream(part.Get_image()));
    Reference_Image.setImage(thing);
}
private void Switch_item(Car car){
    Stats.setText(car.getCarname());
    Flavour_txt.setText(car.getFlavour_text());
    System.out.println(Reference_Image.getImage());
//    Reference_Image.setImage();
    imagePathString = car.getImage_path();
    try {
        System.out.println(car.getImage_path());
        Image img =new Image(imagePathString);
        Reference_Image.setImage(img);
        System.out.println(Reference_Image.getImage().getUrl());
    }
    catch (IllegalArgumentException e) {
        System.out.println("error");
    }
    }
private void Switch_buttons(Car car){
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
        MONEYYYYYY.setText(DataServiceController.User.getMoney()+"");
    if (part.Is_Bought()){BuySell.setText("Sell");
    RaceButton.setText("Equip");
        RaceButton.setDisable(false);
        BuySell.setDisable(true);
    }
    else {BuySell.setText("Buy");
        RaceButton.setDisable(true);
    RaceButton.setText("Buy First");
    BuySell.setDisable(false);}

}
private void Preloader(Car_parts part){
        //all this does is stop the bug of the buttons not loading when first opening a list by making it always go to the first one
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


