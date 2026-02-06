package ui;

import infastructure.DbConfig;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.Movies;
import repository.MyMoviesRepository;
import service.MovieService;

import java.util.List;

public class MainController {

    //Alle tabeller og kolonner
    @FXML
    private TableView<Movies> onMoviesView;
    @FXML
    private TableColumn<Movies, Number> goId;
    @FXML
    private TableColumn<Movies, String> goTitle;
    @FXML
    private TableColumn<Movies, Double> goScore;
    @FXML
    private TableColumn<Movies, String> goRelease_date;

    // Textfields og knapper
    @FXML
    private TextField searchField;
    @FXML
    private Label statusLabel;


    private final ObservableList<Movies> items = FXCollections.observableArrayList();
    private MovieService service;
    private int currentUserId = -1;

    @FXML
    public void initialize() {
        DbConfig db = new DbConfig();
        MyMoviesRepository repo = new MyMoviesRepository(db);
        service = new MovieService(repo);

        goId.setCellValueFactory(cell -> new javafx.beans.property.SimpleIntegerProperty(cell.getValue().getId()));
        goTitle.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getName()));
        goScore.setCellValueFactory(cell -> new javafx.beans.property.SimpleDoubleProperty(cell.getValue().getScore()).asObject());
        goRelease_date.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getRelease_date()));

        items.setAll(service.findAll());
        onMoviesView.setItems(items);
    }

    @FXML
    private void onRefresh() {
        try {
        items.setAll(service.findAll());
        onMoviesView.setItems(items);
    } catch (Exception e) {
            System.out.println("Kritisk fejl, kontakt en administator");
        }
    }

    @FXML
    public void onSearch() {
        String email = searchField.getText();
        currentUserId = service.findUserIdByEmail(email);
        if (currentUserId <= 0) {
            showError("Brugeren er ikke fundet for: " + email);
            return;
        }
        String searchText = searchField.getText();
        List<Movies> results = service.searchByEmail(searchText);
        onMoviesView.getItems().setAll(results);
        showInfo("Viser favoritter for: " + email);
    }

    @FXML
    public void addFavourite() {
        if (currentUserId <= 0) {
            showError("Brugeren er ikke fundet for: " + searchField.getText());
            return;
        }
        Movies selectedMovie = onMoviesView.getSelectionModel().getSelectedItem();
        if (selectedMovie == null) {
            showError("Du skal vælge en film først");
            return;
        }
        try {
            service.addFavourites(currentUserId, selectedMovie);
        } catch (Exception e) {
            showError("Kritisk fejl, kontakt administrator");
        }
    }

    @FXML
    public void removeFavourite() {
        if (currentUserId <= 0) {
            showError("Brugeren er ikke fundet for: " + searchField.getText());
            return;
        }
        Movies selectedMovie = onMoviesView.getSelectionModel().getSelectedItem();
        if (selectedMovie == null) {
            showError("Du skal vælge en film at fjerne");
            return;
        }
        try {
            boolean removed = service.removeFavourites(currentUserId, selectedMovie);

            if (removed) {
                onMoviesView.getItems().setAll(service.searchByEmail(searchField.getText()));
            } else {
                showError("Filmen kunne ikke fjernes fra favoritter");
            }
        } catch (Exception e) {
            showError("Kritisk fejl, kontakt administrator");
        }
    }

    public void showError(String message) {
        statusLabel.setText(message);
    }

    public void showInfo(String message) {
        statusLabel.setText(message);
    }
}

