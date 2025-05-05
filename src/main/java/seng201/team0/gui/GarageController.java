package seng201.team0.gui;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.stage.Stage;
import javafx.beans.value.ChangeListener;

import javafx.beans.value.ObservableValue;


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
    private ListView<String> upgrades_Picker;


    // for all of the various part options
    private String[] parts_picker_list = {"Cars", "Engines", "Suspension", "Fuel Tanks", "Tyres", "Brakes"};
private 

    public class Person {
        String name;
        int age;

        Person(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public String getName() {
            return name;
        }
    }

    Person person1 = new Person("John Smith", 22);
    Person person2 = new Person("John Doe", 22);
    Person person3 = new Person("Jane Smith", 22);
    Person person4 = new Person("Jane SmDoeith", 22);

    List<Person> people  = List.of(person1, person2, person3, person4);

    List<String> names = people.stream().map(Person::getName).collect(Collectors.toList());







    @Override
public void initialize(URL url, ResourceBundle resourceBundle) {
    Parts_Picker.getItems().addAll(parts_picker_list);
    upgrades_Picker.getItems().addAll(Cars_List);
        Parts_Picker.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<String>() {


            // this is all for changing the second list view thing, i know it looks like yandere sim levels of if else statements but it works
            @Override
            public void changed(ObservableValue<? extends String> arg0, String arg1, String arg2) {
                if(Objects.equals(Parts_Picker.getSelectionModel().getSelectedItem(), "Cars")){
                upgrades_Picker.getItems().clear();
                upgrades_Picker.getItems().addAll(Cars_List);}
                else if (Objects.equals(Parts_Picker.getSelectionModel().getSelectedItem(), "Engines")){
                    upgrades_Picker.getItems().clear();
                    upgrades_Picker.getItems().addAll(Engine_List);}
                else if (Objects.equals(Parts_Picker.getSelectionModel().getSelectedItem(), "Suspension")){
                    upgrades_Picker.getItems().clear();
                    upgrades_Picker.getItems().addAll(Suspension_List);
                }
                else if (Objects.equals(Parts_Picker.getSelectionModel().getSelectedItem(), "Fuel Tanks")){
                    upgrades_Picker.getItems().clear();
                    upgrades_Picker.getItems().addAll(Fuel_tanks_list);
                }
                else if (Objects.equals(Parts_Picker.getSelectionModel().getSelectedItem(), "Tyres")){
                    upgrades_Picker.getItems().clear();
                    upgrades_Picker.getItems().addAll(Tyres_list);
                }
                else if (Objects.equals(Parts_Picker.getSelectionModel().getSelectedItem(), "Brakes")){
                    upgrades_Picker.getItems().clear();
                    upgrades_Picker.getItems().addAll(Brakes_list);
                }
                }
            });


        }

}
