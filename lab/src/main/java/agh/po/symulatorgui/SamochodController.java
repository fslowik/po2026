package agh.po.symulatorgui;

import agh.po.symulator.Samochod;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;

public class SamochodController {
    public Button zwiekszBiegButton;
    public Button zmniejszBiegButton;
    public TextField silnikNazwaTextField;
    public TextField silnikCenaTextField;
    public TextField silnikWagaTextField;
    public Button wlaczButton;
    public Button wylaczButton;
    public TextField skrzyniaNazwaTextField;
    public TextField skrzyniaCenaTextField;
    public TextField skrzyniaWagaTextField;
    public TextField biegTextField;
    public TextField obrotyTextField;
    public Button dodajGazuButton;
    public Button ujmijGazuButton;
    public TextField sprzegloNazwaTextField;
    public TextField sprzegloCenaTextField;
    public TextField sprzegloWagaTextField;
    public TextField sprzegloStanTextField;
    public Button wcisnijSprzegloButton;
    public Button zwolnijSprzegloButton;
    public ComboBox samochodComboBox;
    public Button dodajNowyButton;
    public Button usunButton;
    public Pane mapaPane;
    private Samochod samochod = new Samochod("ferrari", "KTA12345", 300);

    public void onWlaczButton() {
        samochod.wlacz();
    }

    public void onWylaczButton(ActionEvent actionEvent) {
    }

    public void onZwiekszBiegButton(ActionEvent actionEvent) {
    }

    public void onZmniejszBiegButton(ActionEvent actionEvent) {
    }

    public void onDodajGazuButton(ActionEvent actionEvent) {
    }

    public void onUjmijGazuButton(ActionEvent actionEvent) {
    }

    public void onWcisnijSprzegloButton(ActionEvent actionEvent) {

    }

    public void onZwolnijSprzegloButton(ActionEvent actionEvent) {
    }
}

