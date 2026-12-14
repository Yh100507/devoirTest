package sio.devoir2magazine.controllers;
import javafx.collections.FXCollections;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.springframework.stereotype.Component;
import sio.devoir2magazine.controllers.dto.ArticleDTO;
import sio.devoir2magazine.controllers.dto.MagazineDTO;
import sio.devoir2magazine.controllers.service.ArticleService;
import sio.devoir2magazine.controllers.service.magazineService;
import sio.devoir2magazine.controllers.service.pigisteService;

import java.net.URL;
import java.util.ResourceBundle;

@Component
public class Devoir2Controller implements Initializable {
    private final magazineService magazineService;
    private final ArticleService articleService;
    private final pigisteService pigisteService;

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

    public Devoir2Controller(magazineService magazineService, ArticleService articleService, pigisteService pigisteService) {
        this.magazineService = magazineService;
        this.articleService = articleService;
        this.pigisteService = pigisteService;
    }

    @FXML
    public void tvArticlesClicked(Event event) {


            ArticleDTO article = (ArticleDTO) tvArticles.getSelectionModel().getSelectedItem();
            if (article != null) {
                double montant = article.getNbFeuillets() * article.getPrixFeuillet();
                txtMontantArticle.setText(String.format("%.2f", montant));
            }
        }


    // A vous de jouer



    @FXML
    public void btnAjouterArticleClicked(Event event) {

        // A vous de jouer
        MagazineDTO magazine = (MagazineDTO) tvMagazines.getSelectionModel().getSelectedItem();
        if (magazine == null) {
            alert.setContentText("un magazine doit etre selectioner");
            alert.showAndWait();
        } else if (txtNomArticle.getText().isEmpty()) {
            alert.setContentText("Veuillez saisir le titre de l'article");
            alert.showAndWait();
        } else if (cboChoixPigiste.getSelectionModel().getSelectedItem() == null) {
            alert.setContentText("Veuillez choisir un pigiste");
            alert.showAndWait();

        } else {
            String nomArticle = txtNomArticle.getText();
            Integer nbFeuillets = (int) sldNbPages.getValue();
            String nomPigiste = (String) cboChoixPigiste.getSelectionModel().getSelectedItem();
            pigisteService.ajouterArticle(nomArticle, nbFeuillets, nomPigiste, magazine.getIdMagazine());
            tvArticles.setItems(FXCollections.observableArrayList(articleService.toutlesArticles(magazine.getIdMagazine())));
txtNomArticle.clear();
            sldNbPages.setValue(1);
            cboChoixPigiste.getSelectionModel().clearSelection();
            Double montant = articleService.getMontantMagazine(magazine.getIdMagazine());
            if (montant == null) {
                txtMontantMagazine.setText("0.0");
            } else {
                txtMontantMagazine.setText(String.format("%.2f", montant));
            }

        }
    }
    @FXML
    public void tvMagazinesClicked(Event event) {

        // A vous de jouer
        MagazineDTO magazine = (MagazineDTO) tvMagazines.getSelectionModel().getSelectedItem();
        if (magazine != null) {
            tvArticles.setItems(FXCollections.observableArrayList(articleService.toutlesArticles(magazine.getIdMagazine())));
            cboChoixPigiste.setItems(FXCollections.observableArrayList(pigisteService.getPigistesByMagazineId(magazine.getIdMagazine())));
cboChoixPigiste.getSelectionModel().selectFirst();
            Double montant = articleService.getMontantMagazine(magazine.getIdMagazine());
            if (montant == null) {
                txtMontantMagazine.setText("0.0");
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
        tvMagazines.setItems(FXCollections.observableArrayList(magazineService.toutlesMagazines()));

    }
}