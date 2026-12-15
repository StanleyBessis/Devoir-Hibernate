package sio.gestionbibliotheque.controllers;

import javafx.collections.FXCollections;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import org.springframework.stereotype.Component;
import sio.gestionbibliotheque.services.EmpruntService;
import sio.gestionbibliotheque.services.LivreService;

import java.net.URL;
import java.util.ResourceBundle;

@Component
public class StatistiquesController implements Initializable
{
    private LivreService livreService;
    private EmpruntService empruntService;

    @javafx.fxml.FXML
    private Label lblNbLivres;
    @javafx.fxml.FXML
    private TableColumn tcNomEtudiant;
    @javafx.fxml.FXML
    private TableColumn tcNbEmprunts;
    @javafx.fxml.FXML
    private TableView tvNbEmpruntsParEtudiant;

    public StatistiquesController(LivreService livreService, EmpruntService empruntService)
    {
        this.livreService = livreService;
        this.empruntService = empruntService;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        tcNomEtudiant.setCellValueFactory(new PropertyValueFactory<>("nomEtudiant"));
        tcNbEmprunts.setCellValueFactory(new PropertyValueFactory<>("nbEmprunts"));

        

        lblNbLivres.setText(String.valueOf(livreService.getNombreLivres()));
        tvNbEmpruntsParEtudiant.setItems(FXCollections.observableList(empruntService.getNbEmpruntsParEtudiant()));
    }
}
