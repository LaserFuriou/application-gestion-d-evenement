package fr.uga.iut2.genevent.vue;

import fr.uga.iut2.genevent.controleur.Controleur;

import fr.uga.iut2.genevent.modele.finance.Finance;
import fr.uga.iut2.genevent.modele.vehicule.TypeVehicule;
import fr.uga.iut2.genevent.modele.exceptions.MembreExistantException;
import fr.uga.iut2.genevent.modele.membres.Membre;
import fr.uga.iut2.genevent.modele.finance.Depense;
import fr.uga.iut2.genevent.modele.finance.MouvementFinance;
import fr.uga.iut2.genevent.modele.finance.Revenue;
import fr.uga.iut2.genevent.modele.vehicule.Vehicule;
import javafx.beans.binding.Bindings;
import javafx.beans.property.SimpleFloatProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import java.io.IOException;
import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Optional;
import java.util.*;
import java.util.concurrent.CountDownLatch;
import fr.uga.iut2.genevent.modele.GenEvent;
import fr.uga.iut2.genevent.modele.Evenement;
import fr.uga.iut2.genevent.modele.membres.Membre;
import fr.uga.iut2.genevent.modele.stock.Stock;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import fr.uga.iut2.genevent.modele.Evenement;
import javafx.event.ActionEvent;
import fr.uga.iut2.genevent.modele.finance.CategorieFinance;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.VPos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.text.Font;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import javafx.util.converter.FloatStringConverter;
import org.apache.commons.validator.routines.EmailValidator;
import fr.uga.iut2.genevent.modele.stock.Item;
import javafx.scene.control.*;



import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.TextStyle;
import java.util.Locale;

/**
 * La classe JavaFXGUI est responsable des interactions avec
 * l'utilisa·teur/trice en mode graphique.
 * <p>
 * Attention, pour pouvoir faire le lien avec le
 * {@link fr.uga.iut2.genevent.controleur.Controleur}, JavaFXGUI n'est pas une
 * sous-classe de {@link javafx.application.Application} !
 * <p>
 * Le démarrage de l'application diffère des exemples classiques trouvés dans
 * la documentation de JavaFX : l'interface est démarrée à l'initiative du
 * {@link fr.uga.iut2.genevent.controleur.Controleur} via l'appel de la méthode
 * {@link #demarrerInteraction()}.
 */
public class JavaFXGUI extends IHM {

    private final Controleur controleur;
    private final CountDownLatch eolBarrier;  // /!\ ne pas supprimer /!\ : suivi de la durée de vie de l'interface
    private final ObservableList<Evenement> evenements = FXCollections.observableArrayList();


    // éléments vue nouvel·le utilisa·teur/trice
    @FXML private TextField newUserForenameTextField;
    @FXML private TextField newUserSurnameTextField;
    @FXML private TextField newUserLoginTextField;
    @FXML private TextField newUserMotDePasseTextField;
    @FXML private ChoiceBox<CategorieFinance> categorieChoiceBox;
    @FXML private ChoiceBox<Evenement> evenementChoiceBox;
    @FXML private TextField montantField;
    @FXML private Button newUserOkButton;
    @FXML private Button newUserCancelButton;
    @FXML private Button btnCreerEvenement;
    @FXML private Button creditButton;
    @FXML private Button depenseButton;
    @FXML private Button submitButton;
    @FXML private Button visualiserButton;
    @FXML private Label erreurMontantLabel;
    @FXML private Button btnContinuer;
    @FXML private PasswordField mdpField;

    @FXML private TextField indiceField;
    @FXML private TextField nomAssociationField;
    @FXML private TextField siretField;
    @FXML private TextField loginField;
    @FXML private TextField nomGerantField;
    @FXML private TextField prenomGerantField;
    @FXML private PasswordField motDePasseField;
    @FXML private PasswordField confirmeMotDePasseField;

    private Stage primaryStage;
    private PieChart.Data depenseData = new PieChart.Data("Dépense", 0);
    private PieChart.Data revenueData = new PieChart.Data("Revenue", 0);
    private boolean pieChartInitialized = false;
    private boolean estPageEvent = false;

    @FXML private TableView<MouvementFinance> historiqueTableView;
    @FXML private TableColumn<MouvementFinance, LocalDate> dateColumn;
    @FXML private TableColumn<MouvementFinance, CategorieFinance> categorieColumn;
    @FXML private TableColumn<MouvementFinance, Float> montantColumn;
    @FXML private TableColumn<MouvementFinance, Void> actionColumn;

    @FXML private Label erreurCategorieLabel;

    @FXML private Button refreshbtn;

    @FXML private CategoryAxis creditsXAxis;
    @FXML private NumberAxis creditsYAxis;
    @FXML private BarChart<String, Number> creditsBarChart;

    @FXML private CategoryAxis depensesXAxis;
    @FXML private NumberAxis  depensesYAxis;
    @FXML private BarChart<String, Number> depensesBarChart;


    @FXML private PieChart repartitionPieChart;
    @FXML private Label repartitionLabel;

    @FXML private VBox memberListVBox;
    @FXML private VBox stockListVBox;
    @FXML private VBox vehiculeListVBox;

    @FXML private ListView<String> listeEvenementsPlanning;
    @FXML private GridPane gridCalendrier;
    @FXML private Label labelMoisAnnee;
    @FXML private Button btnMoisPrecedent;
    @FXML private Button btnMoisSuivant;

    private YearMonth currentYearMonth;
    @FXML private TextField eventNameField;
    @FXML private DatePicker eventDatePicker;
    @FXML private Label jLabel;
    @FXML private ListView<Evenement> eventListView;
    private final List<Membre> membres = new ArrayList<>();

    @FXML private TextField eventTypeField;
    @FXML private DatePicker eventEndDatePicker;
    @FXML private MenuButton eventAdminPicker;
    @FXML private Button saveEventButton;

    private final List<Evenement> listeEvenements = new ArrayList<>();

    private Membre admin;

    //-----stock-----
    private Item selectedItem;
    @FXML private Button modifierButton;


    public JavaFXGUI(Controleur controleur) {
        this.controleur = controleur;
        this.eolBarrier = new CountDownLatch(1);  // /!\ ne pas supprimer /!\
    }

    /**
     * Point d'entrée principal pour le code de l'interface JavaFX.
     *
     * @param primaryStage stage principale de l'interface JavaFX, sur laquelle
     *     définir des scenes.
     *
     * @throws IOException si le chargement de la vue FXML échoue.
     *
     * @see javafx.application.Application#start(Stage)
     */
    private void start(Stage primaryStage) throws IOException {
        if (!controleur.getGenevent().aUnUtilisateur()){
        this.primaryStage = primaryStage; // Stocker la référence

        FXMLLoader mainViewLoader = new FXMLLoader(getClass().getResource("new-association-view.fxml"));
        mainViewLoader.setController(this);

        Scene mainScene = new Scene(mainViewLoader.load());

        primaryStage.setTitle("Créer son association");
        primaryStage.setScene(mainScene);
        primaryStage.show();
        } else {
            this.primaryStage = primaryStage; // Stocker la référence

            FXMLLoader mainViewLoader = new FXMLLoader(getClass().getResource("login-view.fxml"));
            mainViewLoader.setController(this);
            Scene mainScene = new Scene(mainViewLoader.load());

            primaryStage.setTitle("S'identifier");
            primaryStage.setScene(mainScene);
            primaryStage.show();
        }
        primaryStage.getIcons().add(
                new javafx.scene.image.Image(getClass().getResourceAsStream("/images/logo.png"))
        );
    }

//-----  Éléments du dialogue  -------------------------------------------------

    private void exitAction() {
        // fermeture de l'interface JavaFX : on notifie sa fin de vie
        this.eolBarrier.countDown();
    }

    //---------------------------------------FONCTIONS A OCTAVE-------------------------------------------------------------



    @FXML
    private void onSaveEvent() {
        String nom = eventNameField.getText().trim();
        String type = eventTypeField.getText().trim();
        LocalDate dateDebut = eventDatePicker.getValue();
        LocalDate dateFin = eventEndDatePicker.getValue();

        if (nom.isEmpty()) {
            showAlert("Veuillez entrer un nom pour l'événement.");
            return;
        }

        if (type.isEmpty()) {
            showAlert("Veuillez entrer un type pour l'événement.");
            return;
        }

        if (dateDebut == null) {
            showAlert("Veuillez sélectionner une date de début.");
            return;
        }

        if (dateFin == null) {
            showAlert("Veuillez sélectionner une date de fin.");
            return;
        }

        if (dateFin.isBefore(dateDebut)) {
            showAlert("La date de fin ne peut pas être antérieure à la date de début.");
            return;
        }

        boolean nomExiste = listeEvenements.stream()
                .anyMatch(e -> e.getNomEvenement().equalsIgnoreCase(nom));

        if (nomExiste) {
            showAlert("Un événement avec ce nom existe déjà.");
            return;
        }

        try {

            if (admin == null){
                admin = controleur.getGenevent().getMembres().get(0);
            }
            controleur.getGenevent().nouvelEvenement(nom,dateDebut,dateFin,admin);
            Evenement nouvelEvenement = new Evenement(controleur.getGenevent(), nom, type, dateDebut, dateFin, admin);
            controleur.getGenevent().getEvenements().put(nom, nouvelEvenement);
            evenements.add(nouvelEvenement);
            clearEventForm();
            informerUtilisateur("Événement '" + nom + "' créé avec succès!", true);
            eventListView.getSelectionModel().select(nouvelEvenement);

        } catch (Exception e) {
            showAlert("Erreur lors de la création de l'événement : " + e.getMessage());
        }
        clearEventForm();
    }

    /**
     * Fonction permettante de remettre à zéro les champs de création d'évènement
     */
    private void clearEventForm() {
        if (estPageEvent){
            eventNameField.clear();
            eventTypeField.clear();
            eventDatePicker.setValue(null);
            eventEndDatePicker.setValue(null);
        }
    }

    /**
     * Fonction permettante d'initialiser la liste d'évènement à afficher
     */
    private void initializeEventListView() {
        eventListView.setItems(evenements);

        eventListView.setCellFactory(listView -> new ListCell<Evenement>() {
            @Override
            protected void updateItem(Evenement evenement, boolean empty) {
                super.updateItem(evenement, empty);

                if (empty || evenement == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    // Affichage personnalisé de l'événement
                    VBox content = new VBox(2);
                    content.setAlignment(Pos.CENTER_LEFT);

                    Label nomLabel = new Label(evenement.getNomEvenement());
                    nomLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

                    Label dateLabel = new Label(formatDateRange(evenement));
                    dateLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #666666;");

                    Label administrateurLabel = new Label("Administrateur : " +
                            evenement.getAdministrateur().getNom() + " " +
                            evenement.getAdministrateur().getPrenom());


                    long joursRestants = ChronoUnit.DAYS.between(LocalDate.now(), evenement.getDateDebut());
                    Label joursLabel = new Label();

                    if (joursRestants > 0) {
                        joursLabel.setText("J-" + joursRestants);
                        joursLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #4a7c59; -fx-font-weight: bold;");
                    } else if (joursRestants == 0) {
                        joursLabel.setText("Aujourd'hui");
                        joursLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #ff6b35; -fx-font-weight: bold;");
                    } else {
                        long joursEcoules = Math.abs(joursRestants);
                        if (LocalDate.now().isBefore(evenement.getDateFin()) || LocalDate.now().isEqual(evenement.getDateFin())) {
                            joursLabel.setText("En cours");
                            joursLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #ff6b35; -fx-font-weight: bold;");
                        } else {
                            joursLabel.setText("Terminé");
                            joursLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #999999;");
                        }
                    }

                    content.getChildren().addAll(nomLabel, dateLabel, joursLabel, administrateurLabel);
                    setGraphic(content);
                }
            }
        });

        if (estPageEvent) {
            eventListView.getSelectionModel().selectedItemProperty().addListener(
                    (observable, oldValue, newValue) -> {
                        if (newValue != null) {
                            loadEventDetails(newValue);
                            clearEventForm();
                        }
                    }
            );
        }
    }

    // Méthode pour charger les détails d'un événement sélectionné
    private void loadEventDetails(Evenement evenement) {
        if (estPageEvent) {
            eventNameField.setText(evenement.getNomEvenement());
            eventDatePicker.setValue(evenement.getDateDebut());
            eventEndDatePicker.setValue(evenement.getDateFin());

            updateJourLabel(evenement);
        }
    }

    // Méthode pour mettre à jour le label des jours restants
    private void updateJourLabel(Evenement evenement) {
        long joursRestants = ChronoUnit.DAYS.between(LocalDate.now(), evenement.getDateDebut());

        if (joursRestants > 0) {
            jLabel.setText("J-" + joursRestants);
            jLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #4a7c59;");
        } else if (joursRestants == 0) {
            jLabel.setText("Aujourd'hui");
            jLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #ff6b35;");
        } else {
            if (LocalDate.now().isBefore(evenement.getDateFin()) || LocalDate.now().isEqual(evenement.getDateFin())) {
                jLabel.setText("En cours");
                jLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #ff6b35;");
            } else {
                jLabel.setText("Terminé");
                jLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #999999;");
            }
        }
    }

    // Méthode utilitaire pour formater la plage de dates
    private String formatDateRange(Evenement evenement) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return evenement.getDateDebut().format(formatter) + " - " + evenement.getDateFin().format(formatter);
    }

    private void remplirMenuMembres() {
        //eventAdminPicker.getItems().clear();

        for (Membre membre : controleur.getGenevent().getMembres()) {
            MenuItem item = new MenuItem(membre.getNom() + " " + membre.getPrenom());

            item.setOnAction(e -> {
                //eventAdminPicker.setText("Admin : " + membre.getPrenom() + " " + membre.getNom());
                admin = membre;
            });

            //eventAdminPicker.getItems().add(item);
        }
    }

    @FXML
    private void onAjouterMember(ActionEvent event) {
        TextInputDialog nomDialog = new TextInputDialog();
        nomDialog.setTitle("Ajouter un membre");
        nomDialog.setHeaderText("Informations du membre");
        nomDialog.setContentText("Entrez le nom:");
        Optional<String> nomResult = nomDialog.showAndWait();

        if (!nomResult.isPresent() || nomResult.get().trim().isEmpty()) {
            return;
        }

        TextInputDialog prenomDialog = new TextInputDialog();
        prenomDialog.setTitle("Ajouter un membre");
        prenomDialog.setHeaderText("Informations du membre");
        prenomDialog.setContentText("Entrez le prénom:");
        Optional<String> prenomResult = prenomDialog.showAndWait();

        if (!prenomResult.isPresent() || prenomResult.get().trim().isEmpty()) {
            return;
        }

        TextInputDialog emailDialog = new TextInputDialog();
        emailDialog.setTitle("Ajouter un membre");
        emailDialog.setHeaderText("Informations du membre");
        emailDialog.setContentText("Entrez l'email:");
        Optional<String> emailResult = emailDialog.showAndWait();

        if (!emailResult.isPresent() || emailResult.get().trim().isEmpty()) {
            return; // Annulation ou email vide
        }

        EmailValidator validator = EmailValidator.getInstance(false, false);
        if (!validator.isValid(emailResult.get().trim().toLowerCase())) {
            showAlert("Veuillez entrer une adresse email valide.");
            return;
        }

        TextInputDialog telephoneDialog = new TextInputDialog();
        telephoneDialog.setTitle("Ajouter un membre");
        telephoneDialog.setHeaderText("Informations du membre");
        telephoneDialog.setContentText("Entrez le téléphone (optionnel):");
        Optional<String> telephoneResult = telephoneDialog.showAndWait();

        String nom = nomResult.get().trim();
        String prenom = prenomResult.get().trim();
        String email = emailResult.get().trim().toLowerCase();
        String telephone = telephoneResult.orElse("").trim();

        Membre nouveauMembre = new Membre(nom, prenom, email, telephone);

        membres.add(nouveauMembre);
        try {
            controleur.getGenevent().ajouterMembre(nouveauMembre);
        } catch (Exception e) {
            showAlert("Erreur, le membre existe déjà");
        }


        HBox row = createMemberRow(nouveauMembre);
        memberListVBox.getChildren().add(row);

        informerUtilisateur("Membre " + prenom + " " + nom + " ajouté avec succès!", true);
        remplirMenuMembres();
    }


    private HBox createMemberRow(Membre membre) {
        HBox row = new HBox();
        row.setSpacing(10);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setUserData(membre);

        Button removeButton = new Button("–");
        removeButton.setStyle(
                "-fx-background-color: transparent; " +
                        "-fx-text-fill: red; " +
                        "-fx-font-weight: bold; " +
                        "-fx-font-size: 14px;"
        );
        removeButton.setOnAction(e -> {
            membres.remove(membre);
            memberListVBox.getChildren().remove(row);
            informerUtilisateur("Membre supprimé", true);
        });

        Label nameLabel = new Label(membre.getPrenom() + " " + membre.getNom());
        nameLabel.setStyle("-fx-font-weight: bold;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label emailLabel = new Label(membre.getEmail());
        emailLabel.setStyle("-fx-text-fill: #666666;");

        row.getChildren().addAll(removeButton, nameLabel, spacer, emailLabel);

        row.setOnMouseClicked(e -> {
            if (e.getClickCount() == 2) { // Double-clic
                showMemberDetails(membre);
            }
        });

        return row;
    }

    private void initializeMembreList() {
        memberListVBox.getChildren().clear();

        List<Membre> membresExistants = controleur.getGenevent().getMembres();

        for (Membre membre : membresExistants) {
            HBox row = createMemberRow(membre);
            memberListVBox.getChildren().add(row);
        }
    }

    private void showMemberDetails(Membre membre) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Détails du membre");
        alert.setHeaderText(membre.getPrenom() + " " + membre.getNom());
        alert.setContentText(
                "Email: " + membre.getEmail() + "\n" +
                        "Téléphone: " + (membre.getTelephone().isEmpty() ? "Non renseigné" : membre.getTelephone())
        );
        alert.showAndWait();
    }

    public List<Membre> getMembres() {
        return new ArrayList<>(membres);
    }

    @FXML
    private void onAjouterStock(ActionEvent event) {
        TextInputDialog nameDialog = new TextInputDialog();

        nameDialog.setTitle("Ajouter un élément dans l'inventaire");
        nameDialog.setHeaderText(null);
        nameDialog.setContentText("Entrez le nom de l'élément :");
        Optional<String> nameResult = nameDialog.showAndWait();

        nameResult.ifPresent(name -> {
            TextInputDialog qtyDialog = new TextInputDialog("1");
            qtyDialog.setTitle("Quantité");
            qtyDialog.setHeaderText(null);
            qtyDialog.setContentText("Entrez la quantité :");
            Optional<String> qtyResult = qtyDialog.showAndWait();

            int qty;
            try {
                qty = Integer.parseInt(qtyResult.orElse("1"));
            } catch (NumberFormatException ex) {
                qty = 1;
            }
            addStockRow(name, qty, true);
            Item newItem = new Item(name,qty);
            this.controleur.getGenevent().getStock().addItem(newItem);
        });
    }

    @FXML
    private void onModifierStock(ActionEvent event) {
        if (selectedItem == null) {
            showAlert("Veuillez d'abord sélectionner un élément.");
            return;
        }
        TextInputDialog dialog = new TextInputDialog(
                String.valueOf(selectedItem.getQuantite())
        );
        dialog.setTitle("Modifier quantité");
        dialog.setHeaderText("Élément : " + selectedItem.getNom());
        dialog.setContentText("Nouvelle quantité :");

        Optional<String> result = dialog.showAndWait();
        result.ifPresent(input -> {
            try {
                int newQty = Integer.parseInt(input);
                selectedItem.setQuantite(newQty);
                stockListVBox.getChildren().stream()
                        .filter(node -> node instanceof HBox)
                        .map(node -> (HBox) node)
                        .forEach(row -> {
                            if (row.getUserData() == selectedItem) {
                                // Le label de quantité est le dernier enfant
                                int lastIndex = row.getChildren().size() - 1;
                                ((Label) row.getChildren().get(lastIndex)).setText(String.valueOf(newQty));
                            }
                        });
            } catch (NumberFormatException ex) {
                showAlert("Veuillez entrer un nombre valide.");
            }
        });
    }

    /**
     * Crée et ajoute une ligne de stock à la vue et met à jour le modèle.
     */
    private void addStockRow(String name, int qty, boolean aAjouter) {
        Item item = new Item(name, qty);
        HBox row = new HBox();
        row.setSpacing(9.5);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setUserData(item);

        Button removeButton = new Button("–");
        removeButton.setStyle(
                "-fx-background-color: transparent; " +
                        "-fx-text-fill: red; " +
                        "-fx-font-weight: bold; " +
                        "-fx-font-size: 14px;"
        );
        removeButton.setOnAction(e -> {
                    stockListVBox.getChildren().remove(row);
                    controleur.getGenevent().getStock().retirerItem(item.getNom());
                });

        Label nameLabel = new Label(name);
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        Label qtyLabel = new Label(String.valueOf(qty));
        qtyLabel.setStyle("-fx-font-weight: bold;");

        row.getChildren().addAll(removeButton, nameLabel, spacer, qtyLabel);
        row.setOnMouseClicked((MouseEvent e) -> {
            stockListVBox.getChildren().forEach(n -> n.setStyle(""));
            row.setStyle("-fx-background-color: #d3d3d3;");
            selectedItem = (Item) row.getUserData();
        });

        stockListVBox.getChildren().add(row);
    }

    /**
     * Rafraîchit toutes les lignes de stock en fonction du modèle.
     */
    private void refreshStockRows() {
        stockListVBox.getChildren().clear();
        for (Item item : this.controleur.getGenevent().getStock().getItems()) {
            addStockRow(item.getNom(), item.getQuantite(), false);
        }
        modifierButton.setDisable(true);
    }

    private void retirerItem(){

    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Attention");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
//----------------------------------------------------------------------------------------------------------------------

    // menu principal  -----

    @FXML
    private void newUserMenuItemAction() {
        this.controleur.saisirUtilisateur();
    }

    @FXML
    private void exitMenuItemAction() {
        Platform.exit();
        this.exitAction();
    }

    // vue nouvel·le utilisa·teur/trice  -----

    @FXML
    private void createNewUserAction() throws IOException {
        InfosUtilisateur data = new InfosUtilisateur(
                this.nomGerantField.getText().strip(),
                this.prenomGerantField.getText().strip(),
                this.loginField.getText().strip(),
                this.motDePasseField.getText().strip(),
                this.indiceField.getText().strip()
        );
        this.controleur.creerUtilisateur(data);

        navigateToPage("main-page-view.fxml", "Page d'acueil");
    }

    /**
     * Gère la fermeture de fenêtre
     */
    private void handleWindowClose() {

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Quitter");
        alert.setHeaderText("Voulez-vous vraiment quitter ?");
        alert.setContentText("Confirmez votre choix.");

        ButtonType oui = new ButtonType("Oui");
        ButtonType non = new ButtonType("Non", ButtonBar.ButtonData.CANCEL_CLOSE);

        alert.getButtonTypes().setAll(oui, non);

        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == oui) {
            Platform.exit();
            this.exitAction();
        }
    }

    @FXML
    private void cancelNewUserAction() {
        this.newUserCancelButton.getScene().getWindow().hide();
    }

    @FXML
    private void validateTextFields() {
        boolean isValid = true;

        isValid &= validateNonEmptyTextField(this.nomAssociationField);
        isValid &= validateNonEmptyTextField(this.siretField);
        isValid &= validateNonEmptyTextField(this.nomGerantField);
        isValid &= validateNonEmptyTextField(this.prenomGerantField);
        isValid &= validateNonEmptyTextField(this.loginField);
        isValid &= validateMotDePasseTextField(this.motDePasseField);
        isValid &= validateMotDePasseTextField(this.confirmeMotDePasseField);
        isValid &= motDePasseField.getText().equals(confirmeMotDePasseField.getText());

        this.submitButton.setDisable(!isValid);
    }

    private void setCategorieChoiceBox(){
        for (CategorieFinance categorie : CategorieFinance.values()) {
            this.categorieChoiceBox.getItems().add(categorie);
        }
        this.categorieChoiceBox.getSelectionModel().select(0);
    }

    /**
     * fonction permettant d'afficher dans l'ihm les différents revenue et dépense.
     */
    private void setFinanceList(){
        ObservableList<MouvementFinance> mouvements = FXCollections.observableArrayList();
        mouvements.addAll(controleur.getGenevent().getFinances().getDepenses());
        mouvements.addAll(controleur.getGenevent().getFinances().getRevenues());

        historiqueTableView.setItems(mouvements);

        dateColumn.setCellValueFactory(cellData ->
                new SimpleObjectProperty<>(cellData.getValue().getDate())
        );
        categorieColumn.setCellValueFactory(cellData ->
                new SimpleObjectProperty<>(cellData.getValue().getCategorie())
        );
        montantColumn.setCellValueFactory(cellData ->
                new SimpleFloatProperty(cellData.getValue().getMontant()).asObject()
        );

        historiqueTableView.setRowFactory(tv -> new TableRow<MouvementFinance>() {
            @Override
            protected void updateItem(MouvementFinance item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setStyle("");
                } else if (item instanceof Depense) {
                    setStyle("-fx-background-color: #ffcccc;");
                } else if (item instanceof Revenue) {
                    setStyle("-fx-background-color: #ccffcc;");
                } else {
                    setStyle("");
                }
            }
        });
        setPieChart();
        actionColumn.setText("Supprimer");
        actionColumn.setCellFactory(col -> DeleteCell());    }

    /**
     * Ajoute un bouton de permettant de supprimer la ligne correspondante, tout en actualisant
     * la liste affichée et le pieChart
     */
    private TableCell<MouvementFinance, Void> DeleteCell() {
        return new TableCell<>() {
            private Button supprimerLigneButton = new Button("-");
            {
                supprimerLigneButton.setStyle("-fx-text-fill: red; -fx-background-color: transparent;");
                supprimerLigneButton.setOnAction(event -> {
                    MouvementFinance item = getTableView().getItems().get(getIndex());

                    if (item instanceof Depense)
                        controleur.getGenevent().getFinances().getDepenses().remove(item);
                    else
                        controleur.getGenevent().getFinances().getRevenues().remove(item);

                    setFinanceList();
                    setPieChart();
                });
            }
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : supprimerLigneButton);
            }
        };
    }

    @FXML
    private void popUpModifier() {
        historiqueTableView.setEditable(true);

        montantColumn.setCellFactory(col -> new TextFieldTableCell<>(new FloatStringConverter()));

        montantColumn.setOnEditCommit(event -> {
            MouvementFinance mouv = event.getRowValue();
            mouv.setMontant(event.getNewValue());
        });

        int selectedIndex = historiqueTableView.getSelectionModel().getSelectedIndex();
        if (selectedIndex >= 0) {
            historiqueTableView.edit(selectedIndex, montantColumn);
        }
    }

    /**
     * Cette fonction permet de rafraichir le graphe "camembert"
     */
    @FXML
    private void refresh() {
        setPieChart();
    }

    /**
     * Cette fonction permet d'initialiser le graphe en barre des Revenues.
     */
    private void setCreditsBarChart() {
        Map<String, Float> totalParCategorie = new LinkedHashMap<>();
        float totalGlobal = 0f;

        for (Revenue revenue : controleur.getGenevent().getFinances().getRevenues()) {
            String nomCategorie = revenue.getCategorie().toString();
            float montant = revenue.getMontant();
            float ancienMontant = totalParCategorie.getOrDefault(nomCategorie, 0f);
            totalParCategorie.put(nomCategorie, ancienMontant + montant);
            totalGlobal += montant;
        }

        if (totalGlobal == 0f) {
            creditsBarChart.getData().clear();
            return;
        }

        XYChart.Series<String, Number> serieCredits = new XYChart.Series<>();
        serieCredits.setName("Répartition des crédits");

        for (Map.Entry<String, Float> entry : totalParCategorie.entrySet()) {
            float pourcentage = (entry.getValue() / totalGlobal) * 100f;
            int pourcentageArrondi = Math.round(pourcentage);
            serieCredits.getData().add(new XYChart.Data(entry.getKey(), pourcentageArrondi));
        }

        creditsBarChart.getData().clear();
        creditsBarChart.getData().addAll(serieCredits);
        Platform.runLater(() -> {
            ObservableList<String> categories = FXCollections.observableArrayList();
            categories.addAll(totalParCategorie.keySet());
            creditsXAxis.setCategories(categories);

            creditsXAxis.setAutoRanging(false);
            creditsXAxis.setTickLabelRotation(45);
            creditsXAxis.setTickLabelsVisible(true);
            creditsXAxis.setTickMarkVisible(true);
            creditsXAxis.setGapStartAndEnd(true);

            creditsXAxis.setTickLabelFont(Font.font(10));

            creditsBarChart.requestLayout();
        });
    }

    /**
     * Cette fonction permet d'initialiser le graphe en barre des dépenses.
     */
    private void setDepenseBarChart() {
        Map<String, Float> totalParCategorie = new LinkedHashMap<>();
        float totalGlobal = 0f;

        for (Depense depense : controleur.getGenevent().getFinances().getDepenses()) {
            String nomCategorie = depense.getCategorie().toString();
            float montant = depense.getMontant();
            float ancienMontant = totalParCategorie.getOrDefault(nomCategorie, 0f);
            totalParCategorie.put(nomCategorie, ancienMontant + montant);
            totalGlobal += montant;
        }

        if (totalGlobal == 0f) {
            depensesBarChart.getData().clear();
            return;
        }

        XYChart.Series<String, Number> serieDepense = new XYChart.Series<>();
        serieDepense.setName("Répartition des dépense");

        for (Map.Entry<String, Float> entry : totalParCategorie.entrySet()) {
            float pourcentage = (entry.getValue() / totalGlobal) * 100f;
            int pourcentageArrondi = Math.round(pourcentage);
            serieDepense.getData().add(new XYChart.Data(entry.getKey(), pourcentageArrondi));
        }

        depensesBarChart.getData().clear();
        depensesBarChart.getData().addAll(serieDepense);
        Platform.runLater(() -> {
            ObservableList<String> categories = FXCollections.observableArrayList();
            categories.addAll(totalParCategorie.keySet());
            depensesXAxis.setCategories(categories);

            depensesXAxis.setAutoRanging(false);
            depensesXAxis.setTickLabelRotation(45);
            depensesXAxis.setTickLabelsVisible(true);
            depensesXAxis.setTickMarkVisible(true);
            depensesXAxis.setGapStartAndEnd(true);

            depensesXAxis.setTickLabelFont(Font.font(10));

            depensesXAxis.requestLayout();
        });
    }

    /**
     * Cette fonction permet d'initialiser le graphe "Camembert" de la page budget
     */
    @FXML
    private void setPieChart() {
        if (!pieChartInitialized) {
            repartitionPieChart.setData(FXCollections.observableArrayList(depenseData, revenueData));
            repartitionPieChart.setLabelsVisible(false);
            repartitionPieChart.setTitle("Répartition Revenus / Dépenses");
            pieChartInitialized = true;
        }
        float totalDepense = 0f;
        float totalRevenue = 0f;

        for (Revenue revenue : controleur.getGenevent().getFinances().getRevenues()) {
            totalRevenue += revenue.getMontant();
        }
        for (Depense depense : controleur.getGenevent().getFinances().getDepenses()) {
            totalDepense += depense.getMontant();
        }

        depenseData.setPieValue(totalDepense);
        revenueData.setPieValue(totalRevenue);
        repartitionPieChart.setLabelsVisible(false);
        repartitionPieChart.setTitle("Répartition Revenus / Dépenses");

        float total = totalRevenue + totalDepense;
        if (total > 0f) {
            String labelText = String.format(
                    "Dépenses : %.1f%% \n Revenus : %.1f%%",
                    (totalDepense / total) * 100,
                    (totalRevenue / total) * 100
            );
            repartitionLabel.setText(labelText);
        }
    }

    private static void markTextFieldErrorStatus(TextField textField, boolean isValid) {
        if (isValid) {
            textField.setStyle(null);
        } else {
            textField.setStyle("-fx-control-inner-background: f8d7da");
        }
    }

    private static boolean validateNonEmptyTextField(TextField textField) {
        boolean isValid = textField.getText().strip().length() > 0;
        markTextFieldErrorStatus(textField, isValid);
        return isValid;
    }

    private static boolean validateEmailTextField(TextField textField) {
        EmailValidator validator = EmailValidator.getInstance(false, false);
        boolean isValid = validator.isValid(textField.getText().strip().toLowerCase());
        markTextFieldErrorStatus(textField, isValid);
        return isValid;
    }

//-----  Implémentation des méthodes abstraites  -------------------------------

    @Override
    public void demarrerInteraction() {
        // démarrage de l'interface JavaFX
        Platform.startup(() -> {
            Stage primaryStage = new Stage();
            primaryStage.setOnCloseRequest((WindowEvent t) -> this.exitAction());
            try {
                this.start(primaryStage);
            }
            catch (IOException exc) {
                throw new RuntimeException(exc);
            }
        });

        try {
            this.eolBarrier.await();
        }
        catch (InterruptedException exc) {
            System.err.println("Erreur d'exécution de l'interface.");
            System.err.flush();
        }
    }

    @Override
    public void informerUtilisateur(String msg, boolean succes) {
        final Alert alert = new Alert(
                succes ? Alert.AlertType.INFORMATION : Alert.AlertType.WARNING
        );
        alert.setTitle("GenEvent");
        alert.setContentText(msg);
        alert.showAndWait();
    }

    @Override
    public void saisirUtilisateur() {
        try {
            FXMLLoader newUserViewLoader = new FXMLLoader(getClass().getResource("new-user-view.fxml"));
            newUserViewLoader.setController(this);
            Scene newUserScene = new Scene(newUserViewLoader.load());

            if (eventListView.getItems().isEmpty()){
                LocalDate aujourdhui = LocalDate.now();
                Evenement nouvelEvenement = new Evenement(controleur.getGenevent(),"Nouveau","", aujourdhui, aujourdhui);
                evenements.add(nouvelEvenement);
                initializeEventListView();

            }

            Stage newUserWindow = new Stage();
            newUserWindow.setTitle("Créer un·e utilisa·teur/trice");
            newUserWindow.initModality(Modality.APPLICATION_MODAL);
            newUserWindow.setScene(newUserScene);
            newUserWindow.showAndWait();
        } catch (IOException exc) {
            throw new RuntimeException(exc);
        }
    }

    @Override
    public void saisirNouvelEvenement(Set<String> nomsExistants) {
        throw new UnsupportedOperationException("Not supported yet.");
    }


    private static boolean validateMotDePasseTextField(TextField textField) {

        boolean isValid = textField.getLength() > 7 && !textField.getText().toLowerCase().equals(textField.getText());

        markTextFieldErrorStatus(textField, isValid);

        return isValid;
    }


    private boolean validerBonLogin(TextField textField) {

        boolean isValid = textField.getText().equals(this.controleur.getGenevent().getUtilisateurs().values().iterator().next().getLogin());

        markTextFieldErrorStatus(textField, isValid);

        return isValid;
    }

    @FXML
    private void validateTextLoginField() {
        boolean isValid = true;

        isValid &= validerBonLogin(this.loginField);

        this.btnContinuer.setDisable(!isValid);
    }
    @FXML
    private void onLoginOublieAction() {

        Dialog<String> dialog = new Dialog<>();
        dialog.setTitle("Changer de login");
        dialog.setHeaderText("Entrez votre nouveau login :");

        ButtonType confirmerButtonType = new ButtonType("Confirmer", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(confirmerButtonType, ButtonType.CANCEL);

        TextField loginField = new TextField();
        loginField.setPromptText("Nouveau login");

        VBox content = new VBox();
        content.setSpacing(10);
        content.getChildren().add(new Label("Login :"));
        content.getChildren().add(loginField);
        dialog.getDialogPane().setContent(content);

        Node confirmButton = dialog.getDialogPane().lookupButton(confirmerButtonType);
        confirmButton.setDisable(true);
        loginField.textProperty().addListener((obs, oldVal, newVal) -> {
            confirmButton.setDisable(newVal.trim().isEmpty());
        });


        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == confirmerButtonType) {
                return loginField.getText().trim();
            }
            return null;
        });

        Optional<String> result = dialog.showAndWait();
        result.ifPresent(login -> {

            controleur.getGenevent().getUtilisateurs().values().iterator().next().setLogin(login);

        });
    }

    @FXML
    private void onMotDePasseOublieAction() {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Mot de passe oublié");
        alert.setHeaderText("Indice :");
        alert.setContentText(controleur.getGenevent().getUtilisateurs().values().iterator().next().getIndice());

        ButtonType ok = new ButtonType("ok");

        Optional<ButtonType> result = alert.showAndWait();

    }

    /**
     * Enregistre les informations de l'association dans le genevent original (celui du lancement),
     * ajoute le gérant comme membre de sa propre association (pour pouvoir s'inclure dans les evenements),
     * crée l'utilisateur a partir de la fonction createNewUserAction() qui lance aussi la page principale
     *
     */
    @FXML
    private void onEnregistrerAction(ActionEvent event) {
        try {
            GenEvent association = controleur.getGenevent();
            Membre gerantMembre = new Membre(nomGerantField.getText(), prenomGerantField.getText(), "GERANT");
            association.ajouterMembre(gerantMembre);
            association.setNomAssociation(nomAssociationField.getText());
            association.setNumSiret(siretField.getText());
            createNewUserAction();
        } catch (IOException | MembreExistantException e){
            throw new RuntimeException(e);
        }
    }


    @FXML
    private void onContinuerButtonAction(ActionEvent event) {

        boolean isValid = this.controleur.getGenevent().getUtilisateurs().values().iterator().next().verifieMotDePasse(mdpField.getText());
        if (isValid){
            navigateToPage("main-page-view.fxml", "Page d'accueil");
            List<Evenement> listeEvenements = new ArrayList<>(controleur.getGenevent().getEvenements().values());
            if (!listeEvenements.isEmpty()) {
                evenements.setAll(listeEvenements);
                initializeEventListView();
            } else {
                System.out.println("Aucun événement trouvé");
            }
        } else {
            mdpField.setStyle("-fx-control-inner-background: f8d7da");
        }
    }

    @FXML
    private void onMdpPressed(){

        mdpField.setStyle("");

    }


    /**
    * Cette fonction permet la navigation entre les différentes pages de l'application
     * sans avoir besoin de recréer une nouvelle page
     */
    private void navigateToPage(String fxmlFile, String title) {
        try {
            if (fxmlFile.equals("create-event-page-view.fxml")) {
                estPageEvent = true;
            } else
                estPageEvent = false;
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            loader.setController(this);
            Scene scene = new Scene(loader.load());

            primaryStage.setTitle(title);
            primaryStage.setScene(scene);

        } catch (IOException exc) {
            exc.printStackTrace();
            throw new RuntimeException(exc);
        }
    }

    /**
     * Fonction réutilisant navigateToPage permettant d'accéder à la page Home
     */
    @FXML
    private void homePageItemAction() {
        navigateToPage("main-page-view.fxml", "Page d'accueil");
        Platform.runLater(() -> {
            List<Evenement> listeEvenements = new ArrayList<>(controleur.getGenevent().getEvenements().values());
            if (!listeEvenements.isEmpty()) {
                evenements.setAll(listeEvenements);
                initializeEventListView();
            } else {
                System.out.println("Aucun événement trouvé");
            }
        });
    }

    /**
     * Fonction réutilisant navigateToPage permettant d'accéder à la page Membre
     */
    @FXML
    private void pageMembreItemAction() {
        navigateToPage("membres.fxml", "Liste des membres");
        if (!controleur.getGenevent().getMembres().isEmpty()) {
            Platform.runLater(() -> {
                initializeMembreList();
            });
        }
    }

    /**
     * Fonction réutilisant navigateToPage permettant d'accéder à la page Planning
     */
    @FXML
    private void pagePlanningItemAction() {
        navigateToPage("planning.fxml", "Planning");

        Platform.runLater(() -> {
            initialiserPlanning();
            List<Evenement> listeEvenements = new ArrayList<>(controleur.getGenevent().getEvenements().values());
            if (!listeEvenements.isEmpty()) {
                evenements.setAll(listeEvenements);
                initializeEventListView();
            } else {
                System.out.println("Aucun événement trouvé");
            }
        });
    }

    /**
     * Fonction réutilisant navigateToPage permettant d'accéder à la page Evenement
     */
    @FXML
    private void pageEvenementItemAction() {
        navigateToPage("create-event-page-view.fxml", "Évènements");
        Platform.runLater(() -> {
            List<Evenement> listeEvenements = new ArrayList<>(controleur.getGenevent().getEvenements().values());
            if (!listeEvenements.isEmpty()) {
                evenements.setAll(listeEvenements);
                initializeEventListView();
            } else {
                System.out.println("Aucun événement trouvé");
            }
        });
    }

    /**
     * Fonction réutilisant navigateToPage permettant d'accéder à la page Budget
     */
    @FXML
    private void pageBudgetItemAction() {
        navigateToPage("budget-view.fxml", "Budget");
        Platform.runLater(() -> {
            setFinanceList();
            setPieChart();
            popUpModifier();
        });
    }

    /**
     * Fonction réutilisant navigateToPage permettant d'accéder à la page Stock
     */
    @FXML
    private void pageStockItemAction() {
        navigateToPage("stock.fxml", "Stock");
        Iterator<Item> it = controleur.getGenevent().getStock().getItems().iterator();
        while (it.hasNext()) {
            Item item = it.next();
            addStockRow(item.getNom(), item.getQuantite(), false);
        }
    }

    /**
     * Fonction réutilisant navigateToPage permettant d'accéder à la page Vehicule
     */
    @FXML
    private void pageVehiculesItemAction() {
        navigateToPage("vehicules.fxml", "Véhicules");
        if (!(controleur.getGenevent().getVehicules() == null) && !controleur.getGenevent().getVehicules().isEmpty() ) {
            Platform.runLater(() -> {
                initializeVehicule();
            });
        }
    }

    /**
     * Fonction permettante d'ajouter un crédit a l'association.
     */
    @FXML
    private void creditPopUp(){
        try {
            FXMLLoader newUserViewLoader = new FXMLLoader(getClass().getResource("pop-up-credit-view.fxml"));
            newUserViewLoader.setController(this);
            Scene newUserScene = new Scene(newUserViewLoader.load());

            Stage newUserWindow = new Stage();
            newUserWindow.setTitle("Ajouter dépense");
            newUserWindow.setScene(newUserScene);

            newUserWindow.show();
            setCategorieChoiceBox();
            //setEvenementChoiceBox();
        } catch (IOException exc) {
            throw new RuntimeException(exc);
        }
    }

    /**
     * Fonction permettante d'ajouter une Dépense a l'association.
     */
    @FXML
    private void depensePopUp(){
        try {
            FXMLLoader newUserViewLoader = new FXMLLoader(getClass().getResource("pop-up-depense-view.fxml"));
            newUserViewLoader.setController(this);
            Scene newUserScene = new Scene(newUserViewLoader.load());

            Stage newUserWindow = new Stage();
            newUserWindow.setTitle("Ajouter dépense");
            newUserWindow.setScene(newUserScene);

            newUserWindow.show();
            setCategorieChoiceBox();
            //setEvenementChoiceBox();
        } catch (IOException exc) {
            throw new RuntimeException(exc);
        }
    }

    @FXML
    private void bouttonEnregistrerPopUpCredit(){
        int montant = 0;
        String saisie = this.montantField.getText();
        try {
           montant = Integer.parseInt(saisie);
            if (montant <= 0) {
                throw new NumberFormatException();
            }
            CategorieFinance saisieCat = this.categorieChoiceBox.getValue();
            if (saisieCat == null)
                throw new NullPointerException();
            erreurMontantLabel.setText("");
            erreurMontantLabel.setStyle("");
        } catch (NumberFormatException ex) {
            erreurMontantLabel.setStyle("-fx-font-size: 12px;");
            erreurMontantLabel.setStyle("-fx-text-fill: red");
            erreurMontantLabel.setText("Erreur, veuillez entrer un montant valide");
            montantField.setText("");
        } catch (NullPointerException e){
            erreurCategorieLabel.setText("Erreur, veuillez entrez choisir une catégorie");
            erreurMontantLabel.setStyle("-fx-font-size: 12px;");
            erreurMontantLabel.setStyle("-fx-text-fill: red");
        }

        IHM.InfosCredit data = new InfosCredit(
                this.categorieChoiceBox.getValue(),
                montant,
                null
            );

        this.controleur.creerCredit(data);
        this.submitButton.getScene().getWindow().hide();
        setFinanceList();
    }

    @FXML
    private void bouttonEnregistrerPopUpDepense(){
        int montant = 0;
        String saisie = this.montantField.getText();
        try {
            montant = Integer.parseInt(saisie);
            if (montant <= 0) {
                throw new NumberFormatException();
            }
            CategorieFinance saisieCat = this.categorieChoiceBox.getValue();
            if (saisieCat == null)
                throw new NullPointerException();
            erreurMontantLabel.setText("");
            erreurMontantLabel.setStyle("");
        } catch (NumberFormatException ex) {
            erreurMontantLabel.setStyle("-fx-font-size: 12px;");
            erreurMontantLabel.setStyle("-fx-text-fill: red");
            erreurMontantLabel.setText("Erreur, veuillez entrer un montant valide");
            montantField.setText("");
        } catch (NullPointerException e){
            erreurCategorieLabel.setText("Erreur, veuillez entrez choisir une catégorie");
            erreurMontantLabel.setStyle("-fx-font-size: 12px;");
            erreurMontantLabel.setStyle("-fx-text-fill: red");
        }

        IHM.InfosDepense data = new InfosDepense(
                this.categorieChoiceBox.getValue(),
                montant,
                null
        );

        this.controleur.creerDepense(data);
        this.submitButton.getScene().getWindow().hide();
        setFinanceList();
    }

    @FXML
    private void ouvrirPoUpVisualiser(){
        try {
            FXMLLoader newUserViewLoader = new FXMLLoader(getClass().getResource("pop-up-visualiser-view.fxml"));
            newUserViewLoader.setController(this);
            Scene newUserScene = new Scene(newUserViewLoader.load());

            Stage newUserWindow = new Stage();
            newUserWindow.setTitle("Visualiser");
            newUserWindow.setScene(newUserScene);

            newUserWindow.show();
            setCreditsBarChart();
            setDepenseBarChart();
        } catch (IOException exc) {
            throw new RuntimeException(exc);
        }
    }

    private void initializeVehicule(){
        vehiculeListVBox.getChildren().clear();
        List<Vehicule> vehiculesExistants = controleur.getGenevent().getVehicules(); // ← ou Map si nécessaire
        for (Vehicule vehicule : vehiculesExistants) {
            HBox row = createVehiculeRow(vehicule);
            vehiculeListVBox.getChildren().add(row);
        }
    }

    @FXML
    private void onAjouterVehicule(ActionEvent event) {
        String libelleVehicule;
        Optional<String> libelleResult;
        String libelle;
        while (true) {
            TextInputDialog libelleDialog = new TextInputDialog();
            libelleDialog.setTitle("Ajouter un véhicule");
            libelleDialog.setHeaderText(null);
            libelleDialog.setContentText("Entrez le libellé du véhicule :");
            libelleResult = libelleDialog.showAndWait();

            if (libelleResult.isEmpty()) {
                return;
            }

            libelleVehicule = libelleResult.get().trim();

            if (libelleVehicule.isEmpty()) {
                informerUtilisateur("Le libellé ne peut pas être vide.", false);
            } else {
                break;
            }
        }
        libelle = libelleVehicule;
        TypeVehicule typeVehicule;
        Optional<TypeVehicule> typeResult;
        while (true) {
            ChoiceDialog<TypeVehicule> choiceDialog = new ChoiceDialog<>(TypeVehicule.PICKUP, TypeVehicule.PICKUP, TypeVehicule.SUV, TypeVehicule.CAMION, TypeVehicule.VAN, TypeVehicule.VOITURE);
            choiceDialog.setTitle("Type de véhicule");
            choiceDialog.setHeaderText(null);
            choiceDialog.setContentText("Choisir le type de véhicule");
            typeResult = choiceDialog.showAndWait();

            if (typeResult.isEmpty()) {
                return;
            }
            typeVehicule = typeResult.get();
            break;
        }
        controleur.getGenevent().ajouterVehicule(new Vehicule(libelleVehicule, typeVehicule));

        typeResult.ifPresent(typeStr -> {
            HBox row = new HBox();
            row.setSpacing(10);
            row.setAlignment(Pos.CENTER_LEFT);

            Button removeButton = new Button("–");
            removeButton.setStyle(
                    "-fx-background-color: transparent; " +
                            "-fx-text-fill: red; " +
                            "-fx-font-weight: bold; " +
                            "-fx-font-size: 14px;"
            );
            removeButton.setOnAction(e -> vehiculeListVBox.getChildren().remove(row));

            Label libelleLabel = new Label(libelle);
            libelleLabel.setStyle("-fx-font-weight: bold;");

            Region spacer = new Region();
            HBox.setHgrow(spacer, Priority.ALWAYS);

            Label typeLabel = new Label(typeStr.name());

            row.getChildren().addAll(removeButton, libelleLabel, spacer, typeLabel);
            vehiculeListVBox.getChildren().add(row);
        });

    }

    private HBox createVehiculeRow(Vehicule vehicule) {
        HBox row = new HBox();
        row.setSpacing(10);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setUserData(vehicule);

        Button removeButton = new Button("–");
        removeButton.setStyle(
                "-fx-background-color: transparent; " +
                        "-fx-text-fill: red; " +
                        "-fx-font-weight: bold; " +
                        "-fx-font-size: 14px;"
        );
        removeButton.setOnAction(e -> {
            vehiculeListVBox.getChildren().remove(row);
            informerUtilisateur("Véhicule supprimé", true);
        });

        Label libelleLabel = new Label(vehicule.getLibelle());
        libelleLabel.setStyle("-fx-font-weight: bold;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label typeLabel = new Label(vehicule.getType().name());

        row.getChildren().addAll(removeButton, libelleLabel, spacer, typeLabel);
        return row;
    }

    //--------------------------------------------------------Planning------------------------------------------------------------------------

    private void initialiserPlanning() {
        currentYearMonth = YearMonth.now();

        mettreAJourCalendrier();

        chargerEvenementsExistants();
    }

    @FXML
    private void moisPrecedent() {
        currentYearMonth = currentYearMonth.minusMonths(1);
        mettreAJourCalendrier();
    }

    @FXML
    private void moisSuivant() {
        currentYearMonth = currentYearMonth.plusMonths(1);
        mettreAJourCalendrier();
    }

    private void mettreAJourCalendrier() {
        if (labelMoisAnnee != null) {
            String moisAnnee = currentYearMonth.getMonth().getDisplayName(TextStyle.FULL, Locale.FRENCH) +
                    " " + currentYearMonth.getYear();
            labelMoisAnnee.setText(capitalizeFirst(moisAnnee));
        }

        if (gridCalendrier != null) {
            gridCalendrier.getChildren().clear();

            LocalDate premierJourMois = currentYearMonth.atDay(1);
            int premierJourSemaine = premierJourMois.getDayOfWeek().getValue();
            int nombreJoursMois = currentYearMonth.lengthOfMonth();

            StackPane[][] cellulesCalendrier = new StackPane[6][7];

            for (int jour = 1; jour <= nombreJoursMois; jour++) {
                LocalDate date = currentYearMonth.atDay(jour);

                int totalJours = premierJourSemaine - 1 + jour - 1;
                int colonne = totalJours % 7;
                int ligne = totalJours / 7;

                StackPane cellule = creerCelluleCalendrier(date, jour);
                cellulesCalendrier[ligne][colonne] = cellule;
                GridPane.setColumnIndex(cellule, colonne);
                GridPane.setRowIndex(cellule, ligne);

                gridCalendrier.getChildren().add(cellule);
            }

            ajouterEvenementsContinus(cellulesCalendrier);
        }
    }

    // Créer une cellule individuelle du calendrier sans les événements multi-jours
    private StackPane creerCelluleCalendrier(LocalDate date, int jour) {
        StackPane cellule = new StackPane();
        cellule.setPrefSize(100, 80); // Augmentation de la taille des cellules
        cellule.setStyle("-fx-border-color: #e0e0e0; -fx-border-width: 0.5;");

        VBox contenuCellule = new VBox();
        contenuCellule.setAlignment(Pos.TOP_LEFT);
        contenuCellule.setSpacing(3); // Augmentation de l'espacement
        contenuCellule.setStyle("-fx-padding: 3;");

        Label labelJour = new Label(String.valueOf(jour));
        labelJour.setStyle("-fx-font-weight: bold; -fx-font-size: 12px;");

        if (date.equals(LocalDate.now())) {
            labelJour.setStyle("-fx-font-weight: bold; -fx-font-size: 12px; -fx-text-fill: #4a7c59;");
            cellule.setStyle("-fx-border-color: #4a7c59; -fx-border-width: 2; -fx-background-color: #f0f8f0;");
        }

        contenuCellule.getChildren().add(labelJour);

        List<Evenement> evenementsDuJour = getEvenementsUnJourPourDate(date);

        for (Evenement evt : evenementsDuJour) {
            Label labelEvenement = new Label(evt.getNomEvenement());

            String styleEvenement = "-fx-background-color: #4a7c59; -fx-text-fill: white; " +
                    "-fx-padding: 2 4 2 4; -fx-background-radius: 4; -fx-font-size: 9px; " +
                    "-fx-max-width: 90; -fx-pref-width: 90; -fx-wrap-text: true;";

            labelEvenement.setStyle(styleEvenement);

            Tooltip tooltip = new Tooltip(
                    evt.getNomEvenement() + "\n" +
                            "Date: " + evt.getDateDebut() + "\n" +
                            (evt.getTypeEvenement() != null ? "Type: " + evt.getTypeEvenement() : "")
            );
            Tooltip.install(labelEvenement, tooltip);

            if (contenuCellule.getChildren().size() < 5) {
                contenuCellule.getChildren().add(labelEvenement);
            } else if (contenuCellule.getChildren().size() == 5) {
                Label plusEvenements = new Label("...");
                plusEvenements.setStyle("-fx-font-size: 9px; -fx-text-fill: #666;");
                contenuCellule.getChildren().add(plusEvenements);
            }
        }

        cellule.getChildren().add(contenuCellule);

        cellule.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                List<Evenement> tousEvenements = getEvenementsPourDate(date);
                afficherDetailsJour(date, tousEvenements);
            }
        });

        return cellule;
    }

    private void ajouterEvenementsContinus(StackPane[][] cellulesCalendrier) {
        List<Evenement> evenementsMultiJours = getEvenementsMultiJours();

        for (Evenement evt : evenementsMultiJours) {
            if (evt.getDateDebut() == null || evt.getDateFin() == null) continue;

            for (int ligne = 0; ligne < 6; ligne++) {
                LocalDate debutLigne = null;
                LocalDate finLigne = null;
                int colonneDebut = -1;
                int colonneFin = -1;

                for (int col = 0; col < 7; col++) {
                    if (cellulesCalendrier[ligne][col] != null) {
                        LocalDate dateCellule = getDateDeCellule(cellulesCalendrier[ligne][col]);
                        if (dateCellule != null) {
                            if (debutLigne == null) {
                                debutLigne = dateCellule;
                                colonneDebut = col;
                            }
                            finLigne = dateCellule;
                            colonneFin = col;
                        }
                    }
                }

                if (debutLigne == null || finLigne == null) continue;

                LocalDate debutEvenementLigne = evt.getDateDebut().isAfter(debutLigne) ? evt.getDateDebut() : debutLigne;
                LocalDate finEvenementLigne = evt.getDateFin().isBefore(finLigne) ? evt.getDateFin() : finLigne;

                if (!debutEvenementLigne.isAfter(finEvenementLigne)) {
                    creerBarreEvenementContinu(evt, ligne, debutLigne, finLigne, debutEvenementLigne, finEvenementLigne, cellulesCalendrier);
                }
            }
        }
    }

    private void creerBarreEvenementContinu(Evenement evt, int ligne, LocalDate debutLigne, LocalDate finLigne,
                                            LocalDate debutEvenement, LocalDate finEvenement, StackPane[][] cellulesCalendrier) {

        int colonneDebut = (int) ChronoUnit.DAYS.between(debutLigne, debutEvenement);
        int colonneFin = (int) ChronoUnit.DAYS.between(debutLigne, finEvenement);

        HBox barreEvenement = new HBox();
        barreEvenement.setAlignment(Pos.CENTER_LEFT);
        barreEvenement.setStyle("-fx-background-color: #6b9b7a; -fx-background-radius: 4; -fx-padding: 2 4 2 4;");
        barreEvenement.setPrefHeight(20);

        Label labelEvenement = new Label(evt.getNomEvenement());
        labelEvenement.setStyle("-fx-text-fill: white; -fx-font-size: 9px; -fx-font-weight: bold;");
        barreEvenement.getChildren().add(labelEvenement);

        Tooltip tooltip = new Tooltip(
                evt.getNomEvenement() + "\n" +
                        "Du: " + evt.getDateDebut() + "\n" +
                        "Au: " + evt.getDateFin() + "\n" +
                        (evt.getTypeEvenement() != null ? "Type: " + evt.getTypeEvenement() : "")
        );
        Tooltip.install(barreEvenement, tooltip);

        barreEvenement.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) { // Double-clic
                // Utiliser la méthode existante pour afficher les détails
                List<Evenement> evenementsList = Arrays.asList(evt);
                afficherDetailsJour(evt.getDateDebut(), evenementsList);
            }
        });

        int nombreColonnes = colonneFin - colonneDebut + 1;
        double largeurTotale = nombreColonnes * 100 - 10;
        barreEvenement.setPrefWidth(largeurTotale);
        barreEvenement.setMaxWidth(largeurTotale);

        GridPane.setColumnIndex(barreEvenement, colonneDebut);
        GridPane.setRowIndex(barreEvenement, ligne);
        GridPane.setColumnSpan(barreEvenement, nombreColonnes);
        GridPane.setValignment(barreEvenement, VPos.BOTTOM);
        GridPane.setMargin(barreEvenement, new Insets(0, 5, 25, 5));

        gridCalendrier.getChildren().add(barreEvenement);
    }

    private LocalDate getDateDeCellule(StackPane cellule) {
        for (Node node : cellule.getChildren()) {
            if (node instanceof VBox) {
                VBox vbox = (VBox) node;
                if (!vbox.getChildren().isEmpty() && vbox.getChildren().get(0) instanceof Label) {
                    Label labelJour = (Label) vbox.getChildren().get(0);
                    try {
                        int jour = Integer.parseInt(labelJour.getText());
                        return currentYearMonth.atDay(jour);
                    } catch (NumberFormatException e) {
                    }
                }
            }
        }
        return null;
    }


    private List<Evenement> getEvenementsUnJourPourDate(LocalDate date) {
        List<Evenement> evenementsDuJour = new ArrayList<>();

        if (controleur.getGenevent() != null && controleur.getGenevent().getEvenements() != null && !controleur.getGenevent().getEvenements().isEmpty()) {
            for (Evenement evt : controleur.getGenevent().getEvenements().values()) {
                if (evt.getDateDebut() != null && evt.getDateFin() != null) {
                    if (evt.getDateDebut().equals(evt.getDateFin()) && evt.getDateDebut().equals(date)) {
                        evenementsDuJour.add(evt);
                    }
                }
            }
        } else {
            // Si pas d'événements dans GenEvent, utiliser les événements fictifs
            List<Evenement> evenementsFictifs = creerEvenementsFictifs();
            for (Evenement evt : evenementsFictifs) {
                if (evt.getDateDebut() != null && evt.getDateFin() != null) {
                    if (evt.getDateDebut().equals(evt.getDateFin()) && evt.getDateDebut().equals(date)) {
                        evenementsDuJour.add(evt);
                    }
                }
            }
        }

        return evenementsDuJour;
    }

    private List<Evenement> getEvenementsMultiJours() {
        List<Evenement> evenementsMultiJours = new ArrayList<>();

        if (this.controleur.getGenevent().getEvenements() != null && !this.controleur.getGenevent().getEvenements().isEmpty()) {
            System.out.println("aaaa");
            for (Evenement evt : this.controleur.getGenevent().getEvenements().values()) {
                if (evt.getDateDebut() != null && evt.getDateFin() != null) {
                    // Vérifier si l'événement dure plusieurs jours ET intersecte avec le mois actuel
                    if (!evt.getDateDebut().equals(evt.getDateFin())) {
                        LocalDate debutMois = currentYearMonth.atDay(1);
                        LocalDate finMois = currentYearMonth.atEndOfMonth();

                        // L'événement intersecte le mois si sa fin >= début mois ET son début <= fin mois
                        if (!evt.getDateFin().isBefore(debutMois) && !evt.getDateDebut().isAfter(finMois)) {
                            evenementsMultiJours.add(evt);
                        }
                    }
                }
            }
        } else {
            List<Evenement> evenementsFictifs = creerEvenementsFictifs();
            for (Evenement evt : evenementsFictifs) {
                if (evt.getDateDebut() != null && evt.getDateFin() != null) {
                    if (!evt.getDateDebut().equals(evt.getDateFin())) {
                        LocalDate debutMois = currentYearMonth.atDay(1);
                        LocalDate finMois = currentYearMonth.atEndOfMonth();

                        if (!evt.getDateFin().isBefore(debutMois) && !evt.getDateDebut().isAfter(finMois)) {
                            evenementsMultiJours.add(evt);
                        }
                    }
                }
            }
        }

        return evenementsMultiJours;
    }

    private List<Evenement> getEvenementsPourDate(LocalDate date) {
        List<Evenement> evenementsDuJour = new ArrayList<>();

        if (this.controleur.getGenevent() != null && this.controleur.getGenevent().getEvenements() != null && !this.controleur.getGenevent().getEvenements().isEmpty()) {
            for (Evenement evt : this.controleur.getGenevent().getEvenements().values()) {
                if (evt.getDateDebut() != null && evt.getDateFin() != null) {
                    if (!date.isBefore(evt.getDateDebut()) && !date.isAfter(evt.getDateFin())) {
                        evenementsDuJour.add(evt);
                    }
                }
            }
        } else {
            List<Evenement> evenementsFictifs = creerEvenementsFictifs();
            for (Evenement evt : evenementsFictifs) {
                if (evt.getDateDebut() != null && evt.getDateFin() != null) {
                    if (!date.isBefore(evt.getDateDebut()) && !date.isAfter(evt.getDateFin())) {
                        evenementsDuJour.add(evt);
                    }
                }
            }
        }

        return evenementsDuJour;
    }

    private boolean estEvenementMultiJours(Evenement evt, LocalDate date) {
        return evt.getDateDebut() != null && evt.getDateFin() != null &&
                !evt.getDateDebut().equals(evt.getDateFin());
    }

    private void afficherDetailsJour(LocalDate date, List<Evenement> evenements) {
        if (evenements.isEmpty()) {
            return;
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Événements du " + date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        alert.setHeaderText("Événements prévus ce jour :");

        StringBuilder contenu = new StringBuilder();
        for (Evenement evt : evenements) {
            contenu.append("• ").append(evt.getNomEvenement());
            if (evt.getTypeEvenement() != null) {
                contenu.append(" (").append(evt.getTypeEvenement()).append(")");
            }
            contenu.append("\n  Du ").append(evt.getDateDebut())
                    .append(" au ").append(evt.getDateFin()).append("\n\n");
        }

        alert.setContentText(contenu.toString());
        alert.showAndWait();
    }

    private List<Evenement> creerEvenementsFictifs() {
        List<Evenement> evenementsFictifs = new ArrayList<>();

        LocalDate aujourdhui = LocalDate.now();

        try {
            Evenement reunion = new Evenement(controleur.getGenevent(), "Réunion équipe");
            reunion.choixDateDebut(aujourdhui.plusDays(2));
            reunion.choixDateFin(aujourdhui.plusDays(2));
            reunion.choixTypeEvenement("Réunion");
            evenementsFictifs.add(reunion);

            Evenement formation = new Evenement(controleur.getGenevent(), "Formation JavaFX");
            formation.choixDateDebut(aujourdhui.plusDays(7));
            formation.choixDateFin(aujourdhui.plusDays(9));
            formation.choixTypeEvenement("Formation");
            evenementsFictifs.add(formation);

            Evenement conference = new Evenement(controleur.getGenevent(), "Conférence Tech");
            conference.choixDateDebut(aujourdhui.plusDays(15));
            conference.choixDateFin(aujourdhui.plusDays(15));
            conference.choixTypeEvenement("Conférence");
            evenementsFictifs.add(conference);

            Evenement seminaire = new Evenement(controleur.getGenevent(), "Séminaire Gestion");
            seminaire.choixDateDebut(aujourdhui.plusDays(20));
            seminaire.choixDateFin(aujourdhui.plusDays(21));
            seminaire.choixTypeEvenement("Séminaire");
            evenementsFictifs.add(seminaire);

            Evenement workshop = new Evenement(controleur.getGenevent(), "Workshop Design");
            workshop.choixDateDebut(aujourdhui.plusMonths(1).withDayOfMonth(5));
            workshop.choixDateFin(aujourdhui.plusMonths(1).withDayOfMonth(5));
            workshop.choixTypeEvenement("Workshop");
            evenementsFictifs.add(workshop);

            Evenement evenementLong = new Evenement(controleur.getGenevent(), "Salon Professionnel");
            evenementLong.choixDateDebut(aujourdhui.plusDays(25));
            evenementLong.choixDateFin(aujourdhui.plusDays(29));
            evenementLong.choixTypeEvenement("Salon");
            evenementsFictifs.add(evenementLong);

            Evenement reunionMensuelle = new Evenement(controleur.getGenevent(), "Réunion Mensuelle");
            reunionMensuelle.choixDateDebut(aujourdhui.plusMonths(1).withDayOfMonth(15));
            reunionMensuelle.choixDateFin(aujourdhui.plusMonths(1).withDayOfMonth(15));
            reunionMensuelle.choixTypeEvenement("Réunion");
            evenementsFictifs.add(reunionMensuelle);

        } catch (Exception e) {
            System.err.println("Erreur lors de la création des événements fictifs : " + e.getMessage());
        }

        return evenementsFictifs;
    }

    private void chargerEvenementsExistants() {
        if (eventListView != null) {
            ObservableList<Evenement> evenements = FXCollections.observableArrayList();

            if (controleur.getGenevent().getEvenements() != null && !controleur.getGenevent().getEvenements().isEmpty()) {
                evenements.addAll(controleur.getGenevent().getEvenements().values());
            }
            evenements.sort((e1, e2) -> {
                if (e1.getDateDebut() == null && e2.getDateDebut() == null) return 0;
                if (e1.getDateDebut() == null) return 1;
                if (e2.getDateDebut() == null) return -1;
                return e1.getDateDebut().compareTo(e2.getDateDebut());
            });

            eventListView.setItems(evenements);
        }
    }

    public void rafraichirPlanning() {
        mettreAJourCalendrier();
        chargerEvenementsExistants();
    }

    public void actualiserPlanningApresAjoutEvenement() {
        rafraichirPlanning();
    }

    private String capitalizeFirst(String str) {
        if (str == null || str.isEmpty()) return str;
        return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
    }
}
