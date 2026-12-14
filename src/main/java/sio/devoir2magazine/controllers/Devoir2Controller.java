package sio.devoir2magazine.controllers;
import javafx.collections.FXCollections;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.springframework.stereotype.Component;
import sio.devoir2magazine.controllers.dto.ArticleDto;
import sio.devoir2magazine.controllers.dto.MagazineDto;

import java.net.URL;
import java.util.ResourceBundle;

@Component
public class Devoir2Controller implements Initializable {
    private final sio.devoir2magazine.controllers.service.MagazineService magazineService;
    private final sio.devoir2magazine.controllers.service.PigisteService pigisteService;
    private final sio.devoir2magazine.controllers.service.ArticleService articleService;
    private Alert alert;


    @FXML
    private Button btnAjouterArticle;
    @FXML
    private TableColumn tcNomSpecialite;
    @FXML
    private TextField txtMontantMagazine;
    @FXML
    private ComboBox cboChoixPigiste;
    @FXML
    private TableColumn tcNbPages;
    @FXML
    private Slider sldNbPages;
    @FXML
    private TableView tvMagazines;
    @FXML
    private TableColumn tcNumeroMagazine;
    @FXML
    private TableView tvArticles;
    @FXML
    private TextField txtMontantArticle;
    @FXML
    private TableColumn tcNomMagazine;
    @FXML
    private TableColumn tcNomPigiste;
    @FXML
    private TableColumn tcNomArticle;
    @FXML
    private TextField txtNomArticle;
    @FXML
    private TableColumn tcNumeroArticle;

    public Devoir2Controller(sio.devoir2magazine.controllers.service.MagazineService magazineService, sio.devoir2magazine.controllers.service.PigisteService pigisteService, sio.devoir2magazine.controllers.service.ArticleService articleService) {
        this.magazineService = magazineService;
        this.pigisteService = pigisteService;
        this.articleService = articleService;
    }

    @FXML
    public void tvArticlesClicked(Event event) {
        ArticleDto article = (ArticleDto) tvArticles.getSelectionModel().getSelectedItem();
        if (article != null) {
            double montant=article.getNbFeuillets()* article.getPrixFeuillet();
            txtMontantArticle.setText(String.format("%.2f", montant));

        }


        // A vous de jouer

    }

    @FXML
    public void btnAjouterArticleClicked(Event event) {
MagazineDto magazine = (MagazineDto) tvMagazines.getSelectionModel().getSelectedItem();
        if (magazine == null) {
            alert.setContentText("Veuillez sélectionner un magazine.");
            alert.showAndWait();
            
        } else if (txtNomArticle.getText().isEmpty()) {
            alert.setContentText("Veuillez entrer le nom de l'article.");
            alert.showAndWait();
        } else if (cboChoixPigiste.getSelectionModel().getSelectedItem() == null) {
            alert.setContentText("Veuillez sélectionner un pigiste.");
            alert.showAndWait();
        } else {
            String nomArticle = txtNomArticle.getText();
            Integer nbFeuillets = (int) sldNbPages.getValue();
            String nomPigiste = (String) cboChoixPigiste.getSelectionModel().getSelectedItem();
            Integer idMagazine = magazine.getIdMagazine();

            // Appel du service pour ajouter l'article
            pigisteService.ajouterArticle(nomArticle, nbFeuillets, nomPigiste, idMagazine);

            // Rafraîchir la liste des articles
            tvArticles.setItems(FXCollections.observableArrayList(articleService.getArticlesByMagazine(idMagazine)));

            // Mettre à jour le montant du magazine
            Double montant = articleService.getMontantMagazine(idMagazine);
            if (montant == null) {
                txtMontantMagazine.setText("0,00");
            } else {
                txtMontantMagazine.setText(String.format("%.2f", montant));
            }

            // Réinitialiser les champs
            txtNomArticle.clear();
            sldNbPages.setValue(1);
            
        }

        // A vous de jouer
    }

    @FXML
    public void tvMagazinesClicked(Event event) {

        // A vous de jouer
        MagazineDto magazine = (MagazineDto) tvMagazines.getSelectionModel().getSelectedItem();
        if (magazine != null) {
            // 1) Les articles du magazine
            tvArticles.setItems(FXCollections.observableArrayList(articleService.getArticlesByMagazine(magazine.getIdMagazine())));

            // 2) Les pigistes qui ont la spécialité du magazine
            cboChoixPigiste.setItems(FXCollections.observableArrayList(pigisteService.toutlesPigistes(magazine.getNomSpecialite())));
            cboChoixPigiste.getSelectionModel().selectFirst();

            // 3) Le montant du magazine
            Double montant = articleService.getMontantMagazine(magazine.getIdMagazine());
            if (montant == null) {
                txtMontantMagazine.setText("0,00");
            } else {
                txtMontantMagazine.setText(String.format("%.2f", montant));
            }
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText("");

        // Le TableView des magazines
        tcNumeroMagazine.setCellValueFactory( new PropertyValueFactory<>("idMagazine"));
        tcNomMagazine.setCellValueFactory( new PropertyValueFactory<>("nomMagazine"));
        tcNomSpecialite.setCellValueFactory( new PropertyValueFactory<>("nomSpecialite"));

        // Le TableView des articles
        tcNumeroArticle.setCellValueFactory( new PropertyValueFactory<>("idArticle"));
        tcNomArticle.setCellValueFactory( new PropertyValueFactory<>("titreArticle"));
        tcNbPages.setCellValueFactory( new PropertyValueFactory<>("nbFeuillets"));
        tcNomPigiste.setCellValueFactory( new PropertyValueFactory<>("nomPigiste"));

        // A vous de jouer
        tvMagazines.setItems(FXCollections.observableArrayList(magazineService.getAllMagazines()));


    }
}
