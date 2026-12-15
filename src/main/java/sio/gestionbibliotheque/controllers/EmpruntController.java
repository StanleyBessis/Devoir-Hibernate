package sio.gestionbibliotheque.controllers;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.springframework.stereotype.Component;
import sio.gestionbibliotheque.entities.Emprunt;
import sio.gestionbibliotheque.entities.Livre;
import sio.gestionbibliotheque.services.DetailEmpruntService;
import sio.gestionbibliotheque.services.EmpruntService;
import sio.gestionbibliotheque.services.EtudiantService;
import sio.gestionbibliotheque.services.LivreService;

import java.net.URL;
import java.util.ResourceBundle;

@Component
public class EmpruntController implements Initializable
{
    private EtudiantService etudiantService;
    private LivreService livreService;
    private EmpruntService empruntService;
    private DetailEmpruntService detailEmpruntService;

    private Alert alert;

    @javafx.fxml.FXML
    private Label lblMessage;
    @javafx.fxml.FXML
    private TableView tvEmprunts;
    @javafx.fxml.FXML
    private ComboBox cboEtudiants;
    @javafx.fxml.FXML
    private TableView<Livre> tvLivres;
    @javafx.fxml.FXML
    private TableColumn tcTitre;
    @javafx.fxml.FXML
    private TableColumn tcNomEtudiant;
    @javafx.fxml.FXML
    private TableColumn tcNumeroEmprunt;
    @javafx.fxml.FXML
    private TableColumn tcDateEmprunt;
    @javafx.fxml.FXML
    private TableColumn tcTitreLivre;

    public EmpruntController(EtudiantService etudiantService, LivreService livreService, EmpruntService empruntService, DetailEmpruntService detailEmpruntService)
    {
        this.etudiantService = etudiantService;
        this.livreService = livreService;
        this.empruntService = empruntService;
        this.detailEmpruntService = detailEmpruntService;

    }

    @javafx.fxml.FXML
    public void emprunterLivre(ActionEvent actionEvent)
    {
         String etudiant = cboEtudiants.getSelectionModel().getSelectedItem().toString();

        if(etudiant == null)
        {
            alert.setContentText("Sélectionn&é un étudiant");
            alert.showAndWait();
        }
        else if(tvLivres.getSelectionModel().getSelectedItems().isEmpty())
        {
            alert.setContentText("Sélectionn& un livre");
            alert.showAndWait();
        }
        else
        {
            Emprunt emprunt = empruntService.insererEmprunt(etudiant);
            for(Livre livre : tvLivres.getSelectionModel().getSelectedItems())
            {
                detailEmpruntService.insererDetailEmprunt(emprunt.getId(), livre.getId());
            }

            tvLivres.setItems(FXCollections.observableList(livreService.getAllLivresDisponibles()));
            tvEmprunts.setItems(FXCollections.observableList(detailEmpruntService.getAllEmprunts()));
            cboEtudiants.getSelectionModel().clearSelection();
        }
    }

    @Override
    public void initialize(URL location, ResourceBundle resources)
    {


        alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Choix non valide");
        alert.setHeaderText(null);

        tcNumeroEmprunt.setCellValueFactory(new PropertyValueFactory<>("idEmprunt"));
        tcDateEmprunt.setCellValueFactory(new PropertyValueFactory<>("dateEmprunt"));
        tcNomEtudiant.setCellValueFactory(new PropertyValueFactory<>("nomEtudiant"));
        tcTitreLivre.setCellValueFactory(new PropertyValueFactory<>("nomLivre"));
        tcTitre.setCellValueFactory(new PropertyValueFactory<>("titre"));

        tvLivres.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);

        cboEtudiants.setItems(FXCollections.observableList(etudiantService.getAllNomsEtudiants()));
        tvLivres.setItems(FXCollections.observableList(livreService.getAllLivresDisponibles()));
        tvEmprunts.setItems(FXCollections.observableList(detailEmpruntService.getAllEmprunts()));
    }
}
