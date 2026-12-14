package agh.po.symulatorgui;

import agh.po.symulator.Samochod;
import agh.po.symulator.Silnik;
import agh.po.symulator.SkrzyniaBiegow;
import agh.po.symulator.Sprzeglo;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

import static java.lang.Integer.parseInt;

public class SamochodController {
    private Samochod samochod;

    @FXML public void initialize(){
        samochody.add(new Samochod("Peugeot", "ERA51221", 2500,
                new Silnik("mocny", 137, 5555, 6500),
                new SkrzyniaBiegow("mocna", 10, 1000, 6, new Sprzeglo("swietne", 120, 120))));

        samochody.add(new Samochod("Audi", "WRA51514", 3000,
                new Silnik("slaby", 137, 2500, 7500),
                new SkrzyniaBiegow("slaba", 10, 1000, 4, new Sprzeglo("niesamowite", 120, 120))));

        carComboBox.setItems(samochody);
        carComboBox.getSelectionModel().selectFirst();
        samochod = carComboBox.getSelectionModel().getSelectedItem();

        carComboBox.setOnAction(event -> {
            samochod = carComboBox.getSelectionModel().getSelectedItem();
            refresh();
        });
        refresh();
    }


    @FXML
    private TextField modelTextField;
    @FXML
    private TextField registrationTextField;
    @FXML
    private TextField carWeightTextField;
    @FXML
    private TextField speedTextField;
    @FXML
    private Button startButton;
    @FXML
    private Button stopButton;
    @FXML
    private Button extraButton;
    @FXML
    private TextField gearboxNameTextField;
    @FXML
    private TextField gearboxPriceTextField;
    @FXML
    private TextField gearboxWeightTextField;
    @FXML
    private TextField gearTextField;
    @FXML
    private Button increaseGearButton;
    @FXML
    private Button decreaseGearButton;
    @FXML
    private TextField engineNameTextField;
    @FXML
    private TextField enginePriceTextField;
    @FXML
    private TextField engineWeightTextField;
    @FXML
    private TextField rpmTextField;
    @FXML
    private Button addGasButton;
    @FXML
    private Button reduceGasButton;
    @FXML
    private TextField clutchNameTextField;
    @FXML
    private TextField clutchPriceTextField;
    @FXML
    private TextField clutchWeightTextField;
    @FXML
    private TextField clutchStateTextField;
    @FXML
    private Button pressClutchButton;
    @FXML
    private Button releaseClutchButton;
    @FXML
    private ComboBox<Samochod> carComboBox;
    @FXML
    private Button addNewButton;
    @FXML
    private Button deleteButton;
    @FXML
    private Pane mapPane;
    @FXML
    private VBox carBox;
    @FXML
    private ImageView carImageView;

    @FXML
    private void onStartButton() {
        samochod.wlacz();
        refresh();
    }

    @FXML
    private void onStopButton() {
        samochod.wylacz();
        refresh();
    }

    @FXML
    private void onIncreaseGearButton() {
        try {
            samochod.getSkrzynia().zwiekszBieg();
            refresh();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    @FXML
    private void onDeacreaseGearButton() {
        try {
            samochod.getSkrzynia().zmniejszBieg();
            refresh();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
    }

    @FXML
    private void onAddGasButton() {
        samochod.getSilnik().zwiekszObroty();
        refresh();
    }

    @FXML
    private void onReduceGasButton() {
        samochod.getSilnik().zmniejszObroty();
        refresh();
    }

    @FXML
    private void onPressClutchButton() {
        samochod.getSkrzynia().getSprzeglo().wcisnij();
        refresh();
    }

    @FXML
    private void onReleaseClutchButton() {
        samochod.getSkrzynia().getSprzeglo().zwolnij();
        refresh();
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }


    private ObservableList<Samochod> samochody =
            FXCollections.observableArrayList();

    private void refresh() {
        modelTextField.setText(samochod.getModel());
        registrationTextField.setText(samochod.getNr_rej());
        carWeightTextField.setText(String.valueOf(samochod.getWaga()));
        speedTextField.setText(String.valueOf(samochod.getPredkosc()));

        gearboxNameTextField.setText(samochod.getSkrzynia().getNazwa());
        gearboxPriceTextField.setText(String.valueOf(samochod.getSkrzynia().getCena()));
        gearboxWeightTextField.setText(String.valueOf(samochod.getSkrzynia().getWaga()));
        gearTextField.setText(String.valueOf(samochod.getSkrzynia().getAktualnyBieg()));

        engineNameTextField.setText(samochod.getSilnik().getNazwa());
        enginePriceTextField.setText(String.valueOf(samochod.getSilnik().getCena()));
        engineWeightTextField.setText(String.valueOf(samochod.getSilnik().getWaga()));
        rpmTextField.setText(String.valueOf(samochod.getSilnik().getObroty()));

        clutchNameTextField.setText(samochod.getSkrzynia().getSprzeglo().getNazwa());
        clutchPriceTextField.setText(String.valueOf(samochod.getSkrzynia().getSprzeglo().getCena()));
        clutchWeightTextField.setText(String.valueOf(samochod.getSkrzynia().getSprzeglo().getWaga()));
        clutchStateTextField.setText(String.valueOf(samochod.getSkrzynia().getSprzeglo().getStanSprzegla()));

        carImageView.setTranslateX(samochod.getPozycja().getX());
        carImageView.setTranslateY(samochod.getPozycja().getY());
    }
}
