package wildanidanialnafis.uaspbo.controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.RadioButton;
import javafx.scene.layout.VBox;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import wildanidanialnafis.uaspbo.model.Question;
import wildanidanialnafis.uaspbo.session.QuestionSession;

import java.net.URL;
import java.util.ResourceBundle;

public class ShowQuestionInAdminController implements Initializable {

    @FXML
    private VBox vBoxContainer;

    private Question question;

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        QuestionSession questionSession = QuestionSession.getInstance();
        question = questionSession.getQuestion();

        vBoxContainer.setSpacing(10);

        setQuestion();
        setChoice();
    }

    public void setQuestion() {
        WebView questionWebView = new WebView();
        WebEngine webEngine = new WebEngine();
        webEngine = questionWebView.getEngine();
        webEngine.loadContent(question.getQuestion());
        vBoxContainer.getChildren().add(questionWebView);
    }

    public void setChoice() {
        for (int i = 0; i < question.getChoiceAnswer().size(); i++) {
            RadioButton choiceRadio = new RadioButton();
            WebView choiceWebView = new WebView();
            WebEngine webEngine = choiceWebView.getEngine();
            webEngine.loadContent(question.getChoiceAnswer().get(i));
            choiceRadio.setGraphic(choiceWebView);
            vBoxContainer.getChildren().add(choiceRadio);
        }
    }
}
