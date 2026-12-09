package eus.liburutegia.controller;

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;

public class BilaketaController {
    @FXML
    private TextField txtTestua;
    @FXML
    private ComboBox<String> cmbGeneroa;
    @FXML
    private Slider sldUrtea;
    @FXML
    private Label lblUrtea;
    @FXML
    private RadioButton rbPaperean;
    @FXML
    private RadioButton rbDigitala;
    @FXML
    private CheckBox chkEskuragarri;
    @FXML
    private Label lblMezua;
    @FXML
    private void initialize() {
        cmbGeneroa.getItems().addAll("Guztiak", "Eleberria", "Poesia", "Antzerkia", "Saiakera");
        cmbGeneroa.setValue("Guztiak");

        sldUrtea.valueProperty().addListener((obs, zaharra, berria) -> {
            lblUrtea.setText("" + berria.intValue());
        });
    }

    @FXML
    private void onBilatu() {
        String testua = txtTestua.getText();
        String generoa = cmbGeneroa.getValue();
        int urtea = (int) sldUrtea.getValue();

        String formatua = "Paperean";
        if (rbDigitala.isSelected()) {
            formatua = "Digitala";
        }

        String eskuragarri = "denak";
        if (chkEskuragarri.isSelected()) {
            eskuragarri = "eskuragarri daudenak";
        }

        lblMezua.setText("Bilatzen: \"" + testua + "\" | " + generoa + " | " + urtea + "-tik | " + formatua + " | " + eskuragarri);
    }

    @FXML
    private void onGarbitu() {
        txtTestua.setText("");
        cmbGeneroa.setValue("Guztiak");
        sldUrtea.setValue(2000);
        lblUrtea.setText("2000");
        rbPaperean.setSelected(true);
        chkEskuragarri.setSelected(false);
        lblMezua.setText("");
    }
}
