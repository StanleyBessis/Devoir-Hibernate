package sio.gestionbibliotheque.controllers;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.springframework.stereotype.Component;
import sio.gestionbibliotheque.dto.LivreAuteurCategorie;
import sio.gestionbibliotheque.services.AuteurService;
import sio.gestionbibliotheque.services.CategorieService;
import sio.gestionbibliotheque.services.LivreService;

import java.net.URL;
import java.util.ResourceBundle;

@Component
public class LivreController implements Initializable {

    private LivreService livreService;
    private AuteurService auteurService;
    private CategorieService categorieService;

    private Alert alert;

    @javafx.fxml.FXML
    private TextField txtTitre;
    @javafx.fxml.FXML
    private TextField txtAnnee;
    @javafx.fxml.FXML
    private TableColumn tcTitre;
    @javafx.fxml.FXML
    private Label lblMessage;
    @javafx.fxml.FXML
    private TableColumn tcAuteur;
    @javafx.fxml.FXML
    private ComboBox cboCategories;
    @javafx.fxml.FXML
    private TableColumn tcCategorie;
    @javafx.fxml.FXML
    private TableColumn tcAnnee;
    @javafx.fxml.FXML
    private ComboBox cboAuteurs;
    @javafx.fxml.FXML
    private TableColumn tcId;
    @javafx.fxml.FXML
    private TableView<LivreAuteurCategorie> tvLivres;

    public LivreController(LivreService livreService, AuteurService auteurService, CategorieService categorieService)
    {
        this.livreService = livreService;
        this.auteurService = auteurService;
        this.categorieService = categorieService;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Choix non valide");
        alert.setHeaderText(null);

        tcId.setCellValueFactory(new PropertyValueFactory<>("idLivre"));
        tcTitre.setCellValueFactory(new PropertyValueFactory<>("titre"));
        tcAnnee.setCellValueFactory(new PropertyValueFactory<>("annee"));
        tcAuteur.setCellValueFactory(new PropertyValueFactory<>("nomAuteur"));
        tcCategorie.setCellValueFactory(new PropertyValueFactory<>("nomCategorie"));
        tvLivres.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        tvLivres.setItems(FXCollections.observableList(livreService.getAllLivres()));
        cboAuteurs.setItems(FXCollections.observableList(auteurService.getAllNomsAteurs()));
        cboCategories.setItems(FXCollections.observableList(categorieService.getAllLibellesCategories()));
    }

    @javafx.fxml.FXML
    public void ajouterLivre(ActionEvent actionEvent)
    {
        String auteur = cboAuteurs.getSelectionModel().getSelectedItem().toString();
        String categories = cboCategories.getSelectionModel().getSelectedItem().toString();
        if(txtTitre.getText().isEmpty())
        {
            alert.setContentText("Saisir le titre du livre");
            alert.showAndWait();
        }
        else if(txtAnnee.getText().isEmpty())
        {
            alert.setContentText("Saisir l'année du livre");
            alert.showAndWait();
        }
        else if(auteur == null)
        {
            alert.setContentText("Sélectionner un auteur");
            alert.showAndWait();
        }
        else if( categories == null)
        {
            alert.setContentText("Sélectionner une catégorie");
            alert.showAndWait();
        }
        else
        {
            try
            {
                livreService.insererLivre
                (
                        txtTitre.getText(),
                        Integer.parseInt(txtAnnee.getText()),
                        cboAuteurs.getSelectionModel().getSelectedItem().toString(),
                        cboCategories.getSelectionModel().getSelectedItem().toString()
                );
                tvLivres.setItems(FXCollections.observableList(livreService.getAllLivres()));
                txtTitre.setText("");
                txtAnnee.setText("");
                cboAuteurs.getSelectionModel().clearSelection();
                cboCategories.getSelectionModel().clearSelection();
            }
            catch (NumberFormatException e)
            {
                alert.setContentText("L'année doit être un nombre");
                alert.showAndWait();
            }
        }
    }
}
