package com.ayoub.demo_jdbc;

import com.ayoub.demo_jdbc.Etudiant;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.util.ResourceBundle;

public class ControllerEtudiant implements Initializable {

    @FXML private TextField tfNom, tfPrenom;
    @FXML private RadioButton rbF, rbM;
    @FXML private ComboBox<String> cbFiliere;
    @FXML private TableView<Etudiant> tableView;
    @FXML private TableColumn<Etudiant, Integer> colId;
    @FXML private TableColumn<Etudiant, String>  colNom, colPrenom, colSexe, colFiliere;
    @FXML private Label lblStatus;
    private final EtudiantM manager = new EtudiantM();
    @FXML
    private final ToggleGroup sexeGroup = new ToggleGroup();
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        rbF.setToggleGroup(sexeGroup);
        rbM.setToggleGroup(sexeGroup);
        rbM.setSelected(true);
        cbFiliere.setItems(FXCollections.observableArrayList("DSI", "RSI", "SEM", "GL", "BI"));
        cbFiliere.getSelectionModel().selectFirst();
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colPrenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));
        colSexe.setCellValueFactory(new PropertyValueFactory<>("sexe"));
        colFiliere.setCellValueFactory(new PropertyValueFactory<>("filiere"));
        tableView.getSelectionModel().selectedItemProperty().addListener((obs, old, selected) -> {
            if (selected != null) {
                tfNom.setText(selected.getNom());
                tfPrenom.setText(selected.getPrenom());
                cbFiliere.setValue(selected.getFiliere());
                if ("Femme".equals(selected.getSexe())) rbF.setSelected(true);
                else rbM.setSelected(true);
            }
        });

        chargerTableau();
    }
    @FXML
    private void handleAjouter() {
        if (!validerChamps()) return;
        Etudiant e = new Etudiant(
                tfNom.getText(), tfPrenom.getText(),
                getSexe(), cbFiliere.getValue()
        );
        if (manager.create(e)) {
            afficherStatus("Étudiant ajouté avec succès !", true);
            chargerTableau();
            viderChamps();
        } else {
            afficherStatus("Erreur lors de l'ajout.", false);
        }
    }
    @FXML
    private void handleSupprimer() {
        Etudiant selected = tableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            afficherStatus("Sélectionnez un étudiant à supprimer.", false);
            return;
        }
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Supprimer " + selected.getNom() + " " + selected.getPrenom() + " ?",
                ButtonType.YES, ButtonType.NO);
        confirm.showAndWait().ifPresent(btn -> {
            if (btn == ButtonType.YES && manager.delete(selected)) {
                afficherStatus("Étudiant supprimé.", true);
                chargerTableau();
                viderChamps();
            }
        });
    }

    @FXML
    private void handleModifier() {
        Etudiant selected = tableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            afficherStatus("Sélectionnez un étudiant à modifier.", false);
            return;
        }
        selected.setNom(tfNom.getText());
        selected.setPrenom(tfPrenom.getText());
        selected.setSexe(getSexe());
        selected.setFiliere(cbFiliere.getValue());

        if (manager.update(selected)) {
            afficherStatus("Étudiant modifié avec succès !", true);
            chargerTableau();
            viderChamps();
        } else {
            afficherStatus("Erreur lors de la modification.", false);
        }
    }


    private void chargerTableau() {
        ObservableList<Etudiant> liste =
                FXCollections.observableArrayList(manager.findAll());
        tableView.setItems(liste);
    }

    private String getSexe() {
        return rbF.isSelected() ? "Femme" : "Homme";
    }

    private boolean validerChamps() {
        if (tfNom.getText().isEmpty() || tfPrenom.getText().isEmpty()) {
            afficherStatus("Veuillez remplir tous les champs.", false);
            return false;
        }
        return true;
    }

    private void viderChamps() {
        tfNom.clear();
        tfPrenom.clear();
        rbM.setSelected(true);
        cbFiliere.getSelectionModel().selectFirst();
    }

    private void afficherStatus(String msg, boolean ok) {
        lblStatus.setText(msg);
        lblStatus.setStyle("-fx-text-fill: " + (ok ? "#27ae60" : "#e74c3c") + ";");
    }
}