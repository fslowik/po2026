package agh.po.symulatorgui;
import agh.po.symulator.Pozycja;
import agh.po.symulator.Samochod;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import java.net.URL;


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
    public ComboBox<Samochod> samochodComboBox;
    public Button dodajNowyButton;
    public Button usunButton;
    public Pane mapaPane;

    public TextField modelTextField;
    public TextField nrRejestracyjnyTextField;
    public TextField wagaSamochoduTextField;
    public TextField predkoscTextField;
    public VBox carContainer;
    public ImageView carImageView;
    public Label carNameLabel;
    private ObservableList<Samochod> samochody = FXCollections.observableArrayList();

    private Samochod samochod = new Samochod("ferrari", "KTA12345", 300);

    public void onWlaczButton() {
        samochod.wlacz();
        refresh();
    }

    public void onWylaczButton(ActionEvent actionEvent) {
        samochod.wylacz();
        refresh();
    }

    public void onZwiekszBiegButton(ActionEvent actionEvent) {
        try {
            samochod.getSkrzynia().zwiekszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    public void onZmniejszBiegButton(ActionEvent actionEvent) {
        try {
            samochod.getSkrzynia().zmniejszBieg();
        } catch (Exception e) {
            pokazBlad(e.getMessage());
        }
        refresh();
    }

    public void onDodajGazuButton(ActionEvent actionEvent) {
        samochod.getSilnik().zwiekszObroty(500);
        refresh();
    }

    public void onUjmijGazuButton(ActionEvent actionEvent) {
        samochod.getSilnik().zmniejszObroty(500);
        refresh();
    }

    public void onWcisnijSprzegloButton(ActionEvent actionEvent) {
        samochod.getSprzeglo().wcisnij();
        refresh();
    }

    public void onZwolnijSprzegloButton(ActionEvent actionEvent) {
        samochod.getSprzeglo().zwolnij();
        refresh();
    }
    private void refresh(){
        modelTextField.setText(samochod.getModel());
        predkoscTextField.setText(String.valueOf(samochod.getPredkosc()));
        silnikNazwaTextField.setText(samochod.getSilnik().getNazwa());
        silnikCenaTextField.setText(String.valueOf(samochod.getSilnik().getCena()));
        silnikWagaTextField.setText(String.valueOf((samochod.getSilnik().getWaga())));
        skrzyniaNazwaTextField.setText(samochod.getSkrzynia().getNazwa());
        skrzyniaCenaTextField.setText(String.valueOf(samochod.getSkrzynia().getCena()));
        sprzegloNazwaTextField.setText(samochod.getSprzeglo().getNazwa());
        sprzegloCenaTextField.setText(String.valueOf(samochod.getSprzeglo().getCena()));
        sprzegloWagaTextField.setText(String.valueOf(samochod.getSprzeglo().getWaga()));
        sprzegloStanTextField.setText(String.valueOf((samochod.getSprzeglo().getStanSprzegla())));
        skrzyniaWagaTextField.setText(String.valueOf(samochod.getSkrzynia().getWaga()));

        nrRejestracyjnyTextField.setText(samochod.getNrRejest());
        wagaSamochoduTextField.setText(String.valueOf(samochod.getWaga()));
        biegTextField.setText(String.valueOf(samochod.getSkrzynia().getAktualnyBieg()));
        obrotyTextField.setText(String.valueOf(samochod.getSilnik().getObroty()));

        carNameLabel.setText(samochod.getModel());
        carContainer.setTranslateX(samochod.getPozycja().getX());
        carContainer.setTranslateY(samochod.getPozycja().getY());

    }
    @FXML
    public void initialize() {
        URL imgUrl = getClass().getResource("/images/car.png");
        if (imgUrl != null) {
            carImageView.setImage(new Image(imgUrl.toExternalForm()));
        }
        carContainer.setTranslateX(0);
        carContainer.setTranslateY(0);
        samochody.add(new Samochod("ferrari", "KTA12345", 300));
        samochody.add(new Samochod("fiat", "KR12345", 160));
        samochody.add(new Samochod("audi", "KR67890", 250));

        samochodComboBox.setItems(samochody);
        samochodComboBox.getSelectionModel().selectFirst();
        samochod = samochodComboBox.getSelectionModel().getSelectedItem();

        samochodComboBox.setOnAction(event -> {
            samochod = samochodComboBox.getSelectionModel().getSelectedItem();
            refresh();
        });

        refresh();


    }
    private void pokazBlad(String blad) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(blad);
        alert.showAndWait();
    }


}

