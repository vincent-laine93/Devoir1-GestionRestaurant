package sio.devoir1;

import javafx.collections.FXCollections;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import sio.devoir1.models.Plat;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.ResourceBundle;

public class DevoirController implements Initializable {

    private HashMap<String, ArrayList<Plat>> lesPlats;
    private HashMap<String,HashMap<String, ArrayList<Plat>>> lesCartes;
    Alert alert;
    @FXML
    private ListView<String> lvCategories;
    @FXML
    private ListView<String> lvMenus;
    @FXML
    private ListView<String> lvCartes;
    @FXML
    private TableColumn tcNomPlat;
    @FXML
    private TableView<Plat> tvPlats;
    @FXML
    private TableColumn tcPrixPlat;
    @FXML
    private Button btnAjouter;
    @FXML
    private TreeView<Plat> tvCartes;
    @FXML
    private ImageView img1;
    @FXML
    private ImageView img3;
    @FXML
    private ImageView img2;
    @FXML
    private Pane pane1;
    @FXML
    private Pane pane2;
    @FXML
    private Pane pane3;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // A ne pas effacer
        lesPlats = new HashMap<>();
        lesCartes = new HashMap<>();
        alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Choix incorrect");
        alert.setHeaderText("");
        // On charge les données
        downloadDatas();

        // Pour que les images prennent toute la largeur et hauteur de chaque Pane
        img1.fitWidthProperty().bind(pane1.widthProperty());
        img1.fitHeightProperty().bind(pane1.heightProperty());
        img1.setPreserveRatio(false);

        img2.fitWidthProperty().bind(pane2.widthProperty());
        img2.fitHeightProperty().bind(pane2.heightProperty());
        img2.setPreserveRatio(false);

        img3.fitWidthProperty().bind(pane3.widthProperty());
        img3.fitHeightProperty().bind(pane3.heightProperty());
        img3.setPreserveRatio(false);

        tcNomPlat.setCellValueFactory(new PropertyValueFactory<>("nom"));
        tcPrixPlat.setCellValueFactory(new PropertyValueFactory<>("prix"));

        lvCartes.getItems().addAll("Carte d'hiver","Carte de printemps","Carte de noël");
        lvMenus.getItems().addAll("Menu BIO","Menu VIP","Menu enfant","Menu végétarien");

        lvCategories.setItems(FXCollections.observableArrayList(lesPlats.keySet()));
    }

    // Permet de charger les données dans la HashMap "lesPlats"
    public void downloadDatas()
    {
        // A ne pas effacer
        // Entrées
        ArrayList<Plat> entrees = new ArrayList<>();
        entrees.add(new Plat("Salade César", 5.50,"/Images/Image1.jpg"));
        entrees.add(new Plat("Soupe à l’oignon", 4.00,"/Images/Image2.jpg"));
        entrees.add(new Plat("Bruschetta", 3.80,"/Images/Image3.jpg"));
        entrees.add(new Plat("Carpaccio de bœuf", 6.50,"/Images/Image4.jpg"));
        entrees.add(new Plat("Assiette de charcuterie", 7.00,"/Images/Image5.jpg"));
        entrees.add(new Plat("Œufs mimosa", 4.20,"/Images/Image6.jpg"));
        entrees.add(new Plat("Salade de chèvre chaud", 5.90,"/Images/Image7.jpg"));
        entrees.add(new Plat("Tapenade avec toasts", 3.50,"/Images/Image8.jpg"));

        // Plats principaux
        ArrayList<Plat> plats = new ArrayList<>();
        plats.add(new Plat("Steak frites", 12.50,"/Images/Image9.jpg"));
        plats.add(new Plat("Poulet rôti", 11.00,"/Images/Image10.jpg"));
        plats.add(new Plat("Lasagnes", 10.50,"/Images/Image11.jpg"));
        plats.add(new Plat("Pizza Margherita", 9.90,"/Images/Image12.jpg"));
        plats.add(new Plat("Bœuf bourguignon", 13.50,"/Images/Image13.jpg"));
        plats.add(new Plat("Couscous royal", 14.00,"/Images/Image14.jpg"));
        plats.add(new Plat("Risotto aux champignons", 11.50,"/Images/Image15.jpg"));
        plats.add(new Plat("Poisson grillé", 12.80,"/Images/Image16.jpg"));

        // Desserts
        ArrayList<Plat> desserts = new ArrayList<>();
        desserts.add(new Plat("Tiramisu", 4.50,"/Images/Image17.jpg"));
        desserts.add(new Plat("Crème brûlée", 4.20,"/Images/Image18.jpg"));
        desserts.add(new Plat("Mousse au chocolat", 3.90,"/Images/Image19.jpg"));
        desserts.add(new Plat("Profiteroles", 5.20,"/Images/Image20.jpg"));
        desserts.add(new Plat("Île flottante", 4.00,"/Images/Image21.jpg"));
        desserts.add(new Plat("Tarte aux pommes", 4.80,"/Images/Image22.jpg"));
        desserts.add(new Plat("Fondant au chocolat", 5.50,"/Images/Image23.jpg"));
        desserts.add(new Plat("Panna cotta aux fruits rouges", 4.70,"/Images/Image24.jpg"));

        // Remplissage de la HashMap
        lesPlats.put("Entrées", entrees);
        lesPlats.put("Plats", plats);
        lesPlats.put("Desserts", desserts);
    }

    @FXML
    public void lvCategoriesClicked(Event event) {
        String categorieSelected = lvCategories.getSelectionModel().getSelectedItem();
        tvPlats.setItems(FXCollections.observableArrayList(lesPlats.get(categorieSelected)));
    }

    @FXML
    public void btnAjouterClicked(Event event) {
        //recuperation des donnee
        Plat platSelected = tvPlats.getSelectionModel().getSelectedItem();
        String cartesSelected = lvCartes.getSelectionModel().getSelectedItem();
        String menuSelected = lvMenus.getSelectionModel().getSelectedItem();

        //Alerte
        if (platSelected == null) {
            alert.setContentText("Veuillez sélectionner un plat !");
            alert.showAndWait();
        } else if (cartesSelected == null) {
            alert.setContentText("Veuillez sélectionner une carte !");
            alert.showAndWait();
        }
        else if (menuSelected == null) {
            alert.setContentText("Veuillez sélectionner un menu !");
            alert.showAndWait();
        }
        else {
            // Initialisation de la HashMap et de l'Array si elle n'existe pas
            if (!lesCartes.containsKey(cartesSelected)) {
                lesCartes.put(cartesSelected, new HashMap<>());
            }
            if (!lesCartes.get(cartesSelected).containsKey(menuSelected)) {
                lesCartes.get(cartesSelected).put(menuSelected, new ArrayList<>());
            }

            // Récupération de la liste de plats pour ce menu
            ArrayList<Plat> platsDuMenu = lesCartes.get(cartesSelected).get(menuSelected);

            // Vérification de la limite de 3 plats
            if (platsDuMenu.size() == 3) {
                alert.setContentText("Il existe déjà 3 plats pour ce menu !");
                alert.showAndWait();
            } else {
                platsDuMenu.add(platSelected);
                afficherLesCartes();
            }
        }

    }

    public void afficherLesCartes()
    {
        TreeItem racine = new TreeItem<>("Les Cartes");
        racine.setExpanded(true);

        for (String carte : lesCartes.keySet()) {
            TreeItem<String> carteItem = new TreeItem<>(carte);
            carteItem.setExpanded(true);
            racine.getChildren().add(carteItem);

            for (String menu : lesCartes.get(carte).keySet()) {
                double prixTotal = 0;
                TreeItem<String> menuItem = new TreeItem<>(menu);
                menuItem.setExpanded(true);
                carteItem.getChildren().add(menuItem);

                for (Plat plat : lesCartes.get(carte).get(menu)) {
                    TreeItem<String> platItem = new TreeItem<>(plat.getNom() + " - " + plat.getPrix());
                    menuItem.getChildren().add(platItem);
                    prixTotal += plat.getPrix();
                }
                menuItem.setValue(menu + " - " + prixTotal);
            }
        }

        tvCartes.setRoot(racine);

    }

    @FXML
    public void tvCartesClicked(Event event) {

        // A ne pas effacer
        img1.setImage(null);
        img2.setImage(null);
        img3.setImage(null);

        TreeItem noeudSelected = tvCartes.getSelectionModel().getSelectedItem();


//        img1.setImage(uneImage);


        if (noeudSelected != null) {
            if (noeudSelected.getChildren().size() == 3) {
                String menue = noeudSelected.getValue().toString().split("-")[0].trim();
                String carte = noeudSelected.getParent().getValue().toString();

                Image imageN1 = new Image(getClass().getResourceAsStream(lesCartes.get(carte).get(menue).get(0).getPhoto()));
                img1.setImage(imageN1);
                Image imageN2 = new Image(getClass().getResourceAsStream(lesCartes.get(carte).get(menue).get(1).getPhoto()));
                img2.setImage(imageN2);
                Image imageN3 = new Image(getClass().getResourceAsStream(lesCartes.get(carte).get(menue).get(2).getPhoto()));
                img3.setImage(imageN3);
            }
        }
    }
}