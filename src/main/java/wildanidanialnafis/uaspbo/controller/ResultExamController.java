package wildanidanialnafis.uaspbo.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import wildanidanialnafis.uaspbo.UasPraktikumPboApplication;
import wildanidanialnafis.uaspbo.session.ExamSession;
import wildanidanialnafis.uaspbo.session.UserExamSession;
import wildanidanialnafis.uaspbo.session.UserSession;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class ResultExamController implements Initializable {

    @FXML
    private Label masterExamTitleLabel, examTitleLabel, usernameLabel, emailLabel, wrongLabel, correctLabel, totalQuestionLabel;

    @FXML
    private Button backToMainMenuButton;

    private UserSession userSession;

    private ExamSession examSession;

    private UserExamSession userExamSession;

    private Stage primaryStage;

    public void initPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        userSession = UserSession.getInstance();
        examSession = ExamSession.getInstance();
        userExamSession = UserExamSession.getInstance();

        masterExamTitleLabel.setText(examSession.getExam().getExamTitle());
        examTitleLabel.setText("Judul Ujian : " + examSession.getExam().getExamTitle());
        usernameLabel.setText("Nama Pengguna : " + userSession.getUser().getUsername());
        emailLabel.setText("Email : " + userSession.getUser().getEmail());
        wrongLabel.setText(String.valueOf(userExamSession.getUserExam().getWrongAnswer()));
        correctLabel.setText(String.valueOf(userExamSession.getUserExam().getCorrectAnswer()));
        totalQuestionLabel.setText(String.valueOf(userExamSession.getUserExam().getTotalQuestion()));

        backToMainMenuButton.setOnAction(event -> {
            try {
                backToListExam();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
    }

    public void backToListExam() throws IOException {
        FXMLLoader loader = new FXMLLoader(UasPraktikumPboApplication.class.getResource("mainmenu-user-view.fxml"));
        Parent root;
        try {
            root = loader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        MainMenuUserController controller = loader.getController();

        controller.initPrimaryStage(primaryStage);
        controller.loadExamTable();

        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
