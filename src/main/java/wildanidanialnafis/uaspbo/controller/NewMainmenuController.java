package wildanidanialnafis.uaspbo.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import wildanidanialnafis.uaspbo.UasPraktikumPboApplication;
import wildanidanialnafis.uaspbo.dao.AdminDAO;
import wildanidanialnafis.uaspbo.dao.UserDAO;
import wildanidanialnafis.uaspbo.model.Admin;
import wildanidanialnafis.uaspbo.model.User;
import wildanidanialnafis.uaspbo.security.BCrypt;
import wildanidanialnafis.uaspbo.session.AdminSession;
import wildanidanialnafis.uaspbo.session.UserSession;

import java.io.IOException;
import java.net.URL;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.ResourceBundle;
import java.util.Set;

public class NewMainmenuController implements Initializable {

    @FXML
    public VBox sidebar;
    private Stage primaryStage;

    @FXML
    private ListView menuLinks;


    public void initPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    @FXML
    private ImageView homeView, examView, analyzeView, historyView, searchView;

    @Override
    public void initialize(URL location, ResourceBundle resources) {


        menuLinks.setFocusModel(menuLinks.getFocusModel());
    }

    @FXML
    void handleHomeEntered(MouseEvent event) {
        Image newImage = new Image(String.valueOf(UasPraktikumPboApplication.class.getResource("white-home.png")));
        homeView.setImage(newImage);
    }

    @FXML
    void handleHomeExited(MouseEvent event) {
        Image newImage = new Image(String.valueOf(UasPraktikumPboApplication.class.getResource("home.png")));
        homeView.setImage(newImage);
    }

    public void handleExamEntered(MouseEvent mouseEvent) {
        Image newImage = new Image(String.valueOf(UasPraktikumPboApplication.class.getResource("white-category.png")));
        examView.setImage(newImage);
    }

    public void handleExamExited(MouseEvent mouseEvent) {
        Image newImage = new Image(String.valueOf(UasPraktikumPboApplication.class.getResource("category.png")));
        examView.setImage(newImage);
    }

    public void handleAnalyzeEntered(MouseEvent mouseEvent) {
        Image newImage = new Image(String.valueOf(UasPraktikumPboApplication.class.getResource("white-chart.png")));
        analyzeView.setImage(newImage);
    }

    public void handleAnalyzeExited(MouseEvent mouseEvent) {
        Image newImage = new Image(String.valueOf(UasPraktikumPboApplication.class.getResource("chart.png")));
        analyzeView.setImage(newImage);
    }

    public void handleHistoryEntered(MouseEvent mouseEvent) {
        Image newImage = new Image(String.valueOf(UasPraktikumPboApplication.class.getResource("white-history.png")));
        historyView.setImage(newImage);
    }

    public void handleHistoryExited(MouseEvent mouseEvent) {
        Image newImage = new Image(String.valueOf(UasPraktikumPboApplication.class.getResource("history.png")));
        historyView.setImage(newImage);
    }

    public void handleSearchEntered(MouseEvent mouseEvent) {
        Image newImage = new Image(String.valueOf(UasPraktikumPboApplication.class.getResource("white-search.png")));
        searchView.setImage(newImage);
    }

    public void handleSearchExited(MouseEvent mouseEvent) {
        Image newImage = new Image(String.valueOf(UasPraktikumPboApplication.class.getResource("search.png")));
        searchView.setImage(newImage);
    }


}
