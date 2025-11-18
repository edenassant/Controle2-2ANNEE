package sio.devoir2magazine.controllers;
import javafx.collections.FXCollections;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.springframework.stereotype.Component;
import java.net.URL;
import java.util.ResourceBundle;


import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import sio.devoir2magazine.entities.Magazine;
import sio.devoir2magazine.entities.Article;
import sio.devoir2magazine.entities.Pigiste;
import sio.devoir2magazine.repositories.ArticleRepository;
import sio.devoir2magazine.repositories.MagazineRepository;
import sio.devoir2magazine.repositories.PigisteRepository;
import sio.devoir2magazine.repositories.PossederRepository;
import sio.devoir2magazine.repositories.SpecialiteRepository;
import sio.devoir2magazine.services.ArticleService;
import sio.devoir2magazine.services.MagazineService;
import sio.devoir2magazine.dto.PigisteArticle;
import sio.devoir2magazine.services.PigisteService;
import sio.devoir2magazine.services.PossederService;



@Component
public class Devoir2Controller implements Initializable {

    private final ArticleRepository articleRepository;
    private final MagazineRepository magazineRepository;
    private final PossederRepository possederRepository;
    private final SpecialiteRepository specialiteRepository;
    private final PigisteRepository pigisteRepository;
    private final ArticleService articleService;
    private final MagazineService magazineService;
    private final PigisteService pigisteService;



    private Alert alert;

    @FXML
    private Button btnAjouterArticle;
    @FXML
    private TableColumn<Magazine,String> tcNomSpecialite;
    @FXML
    private TextField txtMontantMagazine;
    @FXML
    private ComboBox cboChoixPigiste;
    @FXML
    private TableColumn<Article,Integer> tcNbPages;
    @FXML
    private Slider sldNbPages;
    @FXML
    private TableView<Magazine> tvMagazines;
    @FXML
    private TableColumn<Magazine,Integer> tcNumeroMagazine;
    @FXML
    private TableView<Article> tvArticles;
    @FXML
    private TextField txtMontantArticle;
    @FXML
    private TableColumn<Magazine,String> tcNomMagazine;
    @FXML
    private TableColumn<Article,String> tcNomPigiste;
    @FXML
    private TableColumn<Article,String> tcNomArticle;
    @FXML
    private TextField txtNomArticle;
    @FXML
    private TableColumn<Article,Integer> tcNumeroArticle;

    public Devoir2Controller(ArticleRepository articleRepository, MagazineRepository magazineRepository, PossederRepository possederRepository, SpecialiteRepository specialiteRepository, PigisteRepository pigisteRepository, ArticleService articleService, MagazineService magazineService, PigisteService pigisteService) {
        this.articleRepository = articleRepository;
        this.magazineRepository = magazineRepository;
        this.possederRepository = possederRepository;
        this.specialiteRepository = specialiteRepository;
        this.pigisteRepository = pigisteRepository;
        this.articleService = articleService;
        this.magazineService = magazineService;
        this.pigisteService = pigisteService;
    }

    @FXML
    public void tvArticlesClicked(Event event) {
        Article selected = tvArticles.getSelectionModel().getSelectedItem();
        if (selected != null) {

            Magazine magazine = magazineService.findById(selected.getNumMag());
            if (magazine != null) {
                tvMagazines.getSelectionModel().select(magazine);
            }
        }

    }

    @FXML
    public void btnAjouterArticleClicked(Event event) {
        if (txtNomArticle.getText().isEmpty()) {
            alert.setContentText("Veuillez saisir un article.");
            alert.show();
        }


        if (cboChoixPigiste.getSelectionModel().getSelectedItem() == null) {
            alert.setContentText("Veuillez sélectionner un pigiste.");
            alert.show();

        }

        if (tvMagazines.getSelectionModel().getSelectedItem() == null) {
            alert.setContentText("Veuillez sélectionner un magazine.");
            alert.show();

        }

        Magazine magazine = tvMagazines.getSelectionModel().getSelectedItem();
        String titre = txtNomArticle.getText();
        int nbPages = (int) sldNbPages.getValue();
        Pigiste pigiste = (Pigiste) cboChoixPigiste.getValue();


        articleService.ajouterArticle(magazine, titre, nbPages, pigiste);

        tvArticles.setItems(FXCollections.observableArrayList(
                articleService.getArticlesByMagazine(magazine.getId())
        ));
    }

    @FXML
    public void tvMagazinesClicked(Event event) {
        Magazine selectedMagazine = tvMagazines.getSelectionModel().getSelectedItem();
        if (selectedMagazine != null) {

            txtMontantMagazine.setText(String.valueOf(selectedMagazine.getId()));


            tvArticles.setItems(FXCollections.observableArrayList(
                    articleService.getArticlesByMagazine(selectedMagazine.getId())
            ));
        }

    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText("");

        // Le TableView des magazines
        tcNumeroMagazine.setCellValueFactory( new PropertyValueFactory<>("id"));
        tcNomMagazine.setCellValueFactory( new PropertyValueFactory<>("nomMag"));
        tcNomSpecialite.setCellValueFactory( new PropertyValueFactory<>("numSpecialite"));



        // Le TableView des articles
        tcNumeroArticle.setCellValueFactory( new PropertyValueFactory<>("id"));
        tcNomArticle.setCellValueFactory( new PropertyValueFactory<>("titreArticle"));
        tcNbPages.setCellValueFactory( new PropertyValueFactory<>("nbFeuillets"));
        tcNomPigiste.setCellValueFactory( new PropertyValueFactory<>("numPig"));

//       tvArticles.setItems(FXCollections.observableArrayList(articleService.findAll()));
       tvMagazines.setItems(FXCollections.observableArrayList(magazineService.findAll()));
        cboChoixPigiste.setItems(FXCollections.observableArrayList(pigisteService.findAll()));

    }
}