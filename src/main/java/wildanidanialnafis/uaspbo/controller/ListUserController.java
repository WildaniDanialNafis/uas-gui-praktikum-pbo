package wildanidanialnafis.uaspbo.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;
import org.springframework.stereotype.Controller;
import wildanidanialnafis.uaspbo.dao.UserDAO;
import wildanidanialnafis.uaspbo.model.User;

import java.net.URL;
import java.util.ResourceBundle;

public class ListUserController implements Initializable {

    @FXML
    private TableView<User> siswaTable;

    @FXML
    private TableColumn<User, String> usernameColumn, fullnameColumn, emailColumn;

    private Stage primaryStage;

    private ObservableList<User> listUser;

    private MainMenuAdminController mainMenuAdminController;

    private MainMenuUserController mainMenuUserController;

    public void setParentController(MainMenuUserController parentController) {
        this.mainMenuUserController = parentController;
    }

    public void setParentController(MainMenuAdminController parentController) {
        this.mainMenuAdminController = parentController;
    }

    // Method to initialize the primaryStage
    public void initPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {


        UserDAO userDAO = new UserDAO();
        listUser = userDAO.getAllUser();

        usernameColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getUsername()));
        fullnameColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getFullname()));
        emailColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getEmail()));

        siswaTable.setItems(listUser);

    }
}
