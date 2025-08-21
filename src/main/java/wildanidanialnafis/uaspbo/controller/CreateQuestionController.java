package wildanidanialnafis.uaspbo.controller;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.web.HTMLEditor;
import javafx.stage.Stage;
import org.springframework.stereotype.Controller;
import wildanidanialnafis.uaspbo.dao.QuestionDAO;
import wildanidanialnafis.uaspbo.model.Exam;
import wildanidanialnafis.uaspbo.model.Question;
import wildanidanialnafis.uaspbo.session.ExamSession;
import wildanidanialnafis.uaspbo.session.UserSession;

import java.net.URL;
import java.util.ResourceBundle;

public class CreateQuestionController implements Initializable {

    @FXML
    private HTMLEditor questionHtmlEditor;

    @FXML
    private GridPane createChoiceContainer;

    @FXML
    private Spinner<Integer> setChoiceNumberSpinner;

    @FXML
    private Button submitButton;

    private ObservableList<String> listChoiceAnswer;

    private ObservableList<CheckBox> listCheckBox;

    private ToggleGroup choiceBoxGroup;

    private Stage primaryStage;

    private Long examId;

    private MainMenuAdminController mainMenuAdminController;

    public void setParentController(MainMenuAdminController parentController) {
        this.mainMenuAdminController = parentController;
    }

    // Method to initialize the primaryStage
    public void initPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        ExamSession examSession = ExamSession.getInstance();
        examId = examSession.getExam().getExamId();

        listChoiceAnswer = FXCollections.observableArrayList();
        listCheckBox = FXCollections.observableArrayList();

        SpinnerValueFactory<Integer> valueFactory = new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 5, 1);
        setChoiceNumberSpinner.setValueFactory(valueFactory);

        createVBox(setChoiceNumberSpinner.getValue()-1);

        setChoiceNumberSpinner.valueProperty().addListener(new ChangeListener<Integer>() {
            @Override
            public void changed(ObservableValue<? extends Integer> observable, Integer oldValue, Integer newValue) {
                if (newValue > oldValue) {
                    createVBox(newValue-1);
                }
                else {
                    deleteVBox(createChoiceContainer, oldValue-1);
                }
            }
        });

        submitButton.setOnAction(event -> {
            getCreateQuestion();
            goToQuestionTablePage();
        });

    }

    public void getCreateQuestion() {
        QuestionDAO questionDAO = new QuestionDAO();
        Question question = new Question();
        question.setQuestion(questionHtmlEditor.getHtmlText());
        for (Node node : createChoiceContainer.getChildren()) {
            VBox vBox = (VBox) node;
            HTMLEditor htmlEditor = (HTMLEditor) vBox.getChildren().get(0);
            listChoiceAnswer.add(htmlEditor.getHtmlText());
            System.out.println(htmlEditor.getHtmlText());
        }
        question.setChoiceAnswer(listChoiceAnswer);
        question.setCorrectAnswerIndex(getIndexOfSelectedCheckBox(listCheckBox));
        question.setCorrectAnswer(getStringOfCorrectAnswer(createChoiceContainer));
        question.setExamId(examId);
        questionDAO.createQuestion(question);
    }

    public void createVBox(int number) {
        HTMLEditor htmlEditor = new HTMLEditor();
        htmlEditor.setMinHeight(100);
        CheckBox checkBox = new CheckBox("Set as correct answer");

        VBox vBox = new VBox(5);
        vBox.getChildren().addAll(htmlEditor, checkBox);

        addToggleGroupBehavior(checkBox, listCheckBox);
        listCheckBox.add(checkBox);
        createChoiceContainer.add(vBox, number%2, (int)number/2);
    }

    public void deleteVBox(GridPane gridPane, int indexNumber) {
        int columnIndex = indexNumber%2;
        int rowIndex = (int)(indexNumber/2);
        VBox vBox = getComponent(gridPane, columnIndex, rowIndex);
        gridPane.getChildren().remove(vBox);
    }

    private VBox getComponent(GridPane gridPane, int columnIndex, int rowIndex) {
        // Loop through the children of the GridPane
        for (javafx.scene.Node node : gridPane.getChildren()) {
            // Check if the current child is a Button and has the specified column and row indices
            if (GridPane.getColumnIndex(node) == columnIndex && GridPane.getRowIndex(node) == rowIndex && node instanceof VBox) {
                return (VBox) node; // Cast to Button and return
            }
        }
        return null; // Return null if the component is not found
    }

    private void addToggleGroupBehavior(CheckBox checkBox, ObservableList<CheckBox> others) {
        checkBox.selectedProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue) {
                // If this checkbox is selected, unselect others
                for (CheckBox other : others) {
                    if (other != checkBox) {
                        other.setSelected(false);
                    }
                }
            }
        });
    }

    private int getIndexOfSelectedCheckBox(ObservableList<CheckBox> checkBoxList) {
        for (int i = 0; i < checkBoxList.size(); i++) {
            CheckBox checkBox = checkBoxList.get(i);
            if (checkBox.isSelected()) {
                return i; // Return the index if a selected CheckBox is found
            }
        }
        return -1; // Return -1 if no selected CheckBox is found
    }

    private String getStringOfCorrectAnswer(GridPane gridPane) {
        for (Node node : gridPane.getChildren()) {
            if (node instanceof VBox) {
                VBox vBox = (VBox) node;

                // Assuming the first child is the HTMLEditor and the second child is the CheckBox
                Node firstChild = vBox.getChildren().get(0);
                Node secondChild = vBox.getChildren().get(1);

                if (secondChild instanceof CheckBox) {
                    CheckBox checkBox = (CheckBox) secondChild;

                    // Assuming the HTMLEditor is the first child of the VBox
                    if (checkBox.isSelected()) {

                        String htmlText = ((HTMLEditor) firstChild).getHtmlText();
                        String plainText = htmlText.replaceAll("\\<.*?\\>", "");
                        return plainText;
                    }
                }
            }
        }
        return null; // Return null if no selected CheckBox is found
    }

    public void goToQuestionTablePage() {
        if (mainMenuAdminController != null) {
            mainMenuAdminController.removeCreateQuestion();
            mainMenuAdminController.removeListQuestion();
        }
    }
}