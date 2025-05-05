package seng201.team0.gui;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.beans.value.ChangeListener;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;

import javafx.beans.value.ObservableValue;
import seng201.team0.models.*;


import java.net.URL;
import java.util.List;
import java.util.Objects;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

public class GarageController implements Initializable {

    @FXML
    private Label Current_Car;

    @FXML
    private Label MONEYYYYYY;

    @FXML
    private ListView<String> Parts_Picker;

    @FXML
    private ListView<String> Typre_Picker;


    // for all of the various part options
    private String[] parts_picker_list = {"Cars", "Engines", "Suspension", "Fuel Tanks", "Tyres", "Brakes"};
private List<Car> Cars_List = List.of(DataServiceController.Quatro, DataServiceController.Mirage, DataServiceController.Porche, DataServiceController.Supra, DataServiceController.Legacy);
private List<Suspension> Suspension_List = List.of(DataServiceController.rally_sus, DataServiceController.sus_street, DataServiceController.track_sus);
private List<Fuel_tanks> Fuel_tanks_list = List.of(DataServiceController.tank, DataServiceController.big_tank, DataServiceController.massive_tank);
private List<Engine> Engine_List = List.of(DataServiceController.V6, DataServiceController.V8, DataServiceController.V10, DataServiceController.Two_Rotor, DataServiceController.Three_Rotor, DataServiceController.Four_Rotor, DataServiceController.Hybrid, DataServiceController.EE_Hybrid, DataServiceController.Max_Hybrid);
private List<brakes> Brakes_list = List.of(DataServiceController.drum_brakes, DataServiceController.disc_brakes, DataServiceController.elec_brakes);
private List<Tyres> Tyres_list = List.of(DataServiceController.gen_tyres, DataServiceController.off_tyres, DataServiceController.gen_tyres, DataServiceController.gen_tyres);
 private List<String> Picker_List;


    @Override
public void initialize(URL url, ResourceBundle resourceBundle) {
    Parts_Picker.getItems().addAll(parts_picker_list);
    Typre_Picker.getItems().addAll(Cars_List.stream().map(Car::getCarname).toList());
        Parts_Picker.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<String>() {


            // this is all for changing the second list view thing, i know it looks like yandere sim levels of if else statements but it works
            @Override
            public void changed(ObservableValue<? extends String> arg0, String arg1, String arg2) {
                if(Objects.equals(Parts_Picker.getSelectionModel().getSelectedItem(), "Cars")){
                    Picker_List = Cars_List.stream().map(Car::getCarname).collect(Collectors.toList());
                Typre_Picker.getItems().clear();
                Typre_Picker.getItems().addAll(Picker_List);}
                else if (Objects.equals(Parts_Picker.getSelectionModel().getSelectedItem(), "Engines")){
                    Picker_List = Engine_List.stream().map(Engine::Get_Name).collect(Collectors.toList());
                    Typre_Picker.getItems().clear();
                    Typre_Picker.getItems().addAll(Picker_List);}
                else if (Objects.equals(Parts_Picker.getSelectionModel().getSelectedItem(), "Suspension")){
                    Typre_Picker.getItems().clear();
                    Typre_Picker.getItems().addAll(Picker_List);
                }
                else if (Objects.equals(Parts_Picker.getSelectionModel().getSelectedItem(), "Fuel Tanks")){
                    Picker_List = Fuel_tanks_list.stream().map(Fuel_tanks::Get_Name).collect(Collectors.toList());

                    Typre_Picker.getItems().clear();
                    Typre_Picker.getItems().addAll(Picker_List);
                }
                else if (Objects.equals(Parts_Picker.getSelectionModel().getSelectedItem(), "Tyres")){
                    Picker_List = Tyres_list.stream().map(Tyres::Get_Name).collect(Collectors.toList());

                    Typre_Picker.getItems().clear();
                    Typre_Picker.getItems().addAll(Picker_List);
                }
                else if (Objects.equals(Parts_Picker.getSelectionModel().getSelectedItem(), "Brakes")){
                    Picker_List = Brakes_list.stream().map(brakes::Get_Name).collect(Collectors.toList());
                    Typre_Picker.getItems().clear();
                    Typre_Picker.getItems().addAll(Picker_List);
                }
                }
            });


        }
    @FXML
    void BuySell(ActionEvent event) {

    }

    @FXML
    void EquipRace(ActionEvent event) {

    }

}
