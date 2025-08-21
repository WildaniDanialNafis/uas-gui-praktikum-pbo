package wildanidanialnafis.uaspbo.controller;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import javafx.stage.Stage;
import javafx.util.Duration;
import wildanidanialnafis.uaspbo.UasPraktikumPboApplication;
import wildanidanialnafis.uaspbo.dao.QuestionDAO;
import wildanidanialnafis.uaspbo.dao.UserExamDAO;
import wildanidanialnafis.uaspbo.model.Exam;
import wildanidanialnafis.uaspbo.model.Question;
import wildanidanialnafis.uaspbo.model.UserExam;
import wildanidanialnafis.uaspbo.session.ExamSession;
import wildanidanialnafis.uaspbo.session.UserExamSession;
import wildanidanialnafis.uaspbo.session.UserSession;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ResourceBundle;

public class QuestionsController implements Initializable {

    private Stage primaryStage;

    // Method to initialize the primaryStage
    public void initPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    @FXML
    private AnchorPane rootContainer, questionsContainer, timerContainer;

    @FXML
    private Label usernameLabel, questionCountLabel;

    @FXML
    private ToggleButton navButton, questButton1, questButton2, questButton3;

    @FXML
    private Button prevButton, nextButton, submitExamButton;

    @FXML
    private ScrollPane mainPane, navPane;

    @FXML
    private GridPane navigation;

    @FXML
    private VBox vBoxNavigation;

    private ObservableList<Integer> selectedAnswer;

    private ToggleGroup radioAnswerGroup, navigationGroup;

    private ObservableList<Node> choiceNodes, navigationNodes;

    private int prevIndex = 0, currentIndex = 0;

    private ToggleButton selectedNumber;

    @FXML
    private VBox vBoxContainer;

    private Toggle initToggle;

    private double scoreIncrement;

    private Long numberOfQuestion;

    private GridPane navigation2;

    private int numberCorrectAnswer;


    private ObservableList<Question> listQuestion;

    private UserSession userSession;

    private Timeline timeline;

    @FXML
    private Label timerLabel;

    private Exam exam;

    private int seconds; // Initial time in seconds

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        hideNavigation();
        submitExamButton.setVisible(false);

        userSession = UserSession.getInstance();

        usernameLabel.setText(userSession.getUser().getUsername());

        selectedAnswer = FXCollections.observableArrayList();

        ExamSession examSession = ExamSession.getInstance();
        exam = examSession.getExam();

        getAllQuestion(exam.getExamId());

        questionCountLabel.setText("Soal : 1/" + listQuestion.size());

        // Set the countdown time in minutes
        int countdownMinutes = 1;
        seconds = countdownMinutes * 5;

        // Set up the timeline and label

        timeline = new Timeline(
                new KeyFrame(Duration.seconds(1), event -> {
                    seconds--;
                    String formattedTime = formatTime(seconds);
                    timerLabel.setText("Time: " + formattedTime);

                    if (seconds <= 0) {
                        // Do something when the countdown reaches zero
                        System.out.println("Done");

                        timeline.stop();
                        // Stop the timeline if needed
                        handleCountdownFinish();
                    }
                })
        );

        // Set the timeline to repeat until seconds become zero
        timeline.setCycleCount(Timeline.INDEFINITE);

        // Set the action to be performed when the countdown finishes

        // Start the timeline
        timeline.play();

        scoreIncrement = (double) 100 / listQuestion.size();
        System.out.println(scoreIncrement);

        navButton.setOnAction(actionEvent -> {
            if (navButton.isSelected()) {
                showNavigation();
            } else {
                hideNavigation();
            }
        });

        navPane.setMaxWidth(260);
        vBoxNavigation.setMaxWidth(240);

        navigation2 = new GridPane();
        navigation2.setAlignment(Pos.TOP_CENTER);
        navigation2.setMinWidth(210);
        navigation2.setMaxWidth(210);
        navigation2.setMinHeight(500);
        navigation2.setStyle("-fx-background-color: #3A2147;");
        navigation2.setVgap(20);
        navigation2.setHgap(20);
        VBox.setMargin(navigation2, new Insets(10, 0, 10, 0));

        for (int i = 0; i < listQuestion.size(); i++) {
            for (int j = 0; j < 3; j++) {
                ToggleButton button = new ToggleButton();
                button.setMinWidth(50);
                button.setMinHeight(50);

                // Check if the index is within the size of the list
                int index = i * 3 + j;
                if (index < listQuestion.size()) {
                    // Set the text or content of the button based on your Question object
                    Question question = listQuestion.get(index);
                    button.setText(String.valueOf((i * 3 + j + 1))); // Replace with the appropriate method to get text from your Question object

                    // Add the button to the GridPane with specific row and column index
                    navigation2.add(button, j, i);
                } else {
                    // If the index is out of bounds, you can choose to handle it or break the loop
                    break;
                }
            }
        }


        vBoxNavigation.getChildren().add(navigation2);

        setGroupNavigation();
        setQuestion(0);
        setChoice(0);

        for (int i = 0; i < listQuestion.size(); i++) {
            selectedAnswer.add(-1);
        }

        prevButton.setOnAction(event -> {
            prevQuestion();
            updateSubmitButtonVisibility();
        });

        nextButton.setOnAction(event -> {
            nextQuestion();
            updateSubmitButtonVisibility();
        });


        submitExamButton.setOnAction(event -> {
            handleCountdownFinish();
        });

        initToggle = (Toggle) navigationNodes.getFirst();
        initToggle.setSelected(true);
        switchQuestion();

    }

    private String formatTime(int seconds) {
        int hours = seconds / 3600;
        int minutes = (seconds % 3600) / 60;
        int secs = seconds % 60;

        return String.format("%02d:%02d:%02d", hours, minutes, secs);
    }

    // Action to be performed when the countdown reaches zero
    private void handleCountdownFinish() {
        // Add your code here to handle the event when the countdown finishes
        submitExam();
        UserExamDAO userExamDAO = new UserExamDAO();
        UserExam userExam = new UserExam();
        userExam.setUserId(userSession.getUser().getUserId());
        userExam.setCompleted(true);
        userExam.setCorrectAnswer(numberCorrectAnswer);
        userExam.setWrongAnswer(listQuestion.size() - numberCorrectAnswer);
        userExam.setTotalQuestion(listQuestion.size());
        userExam.setCreatedAt(LocalDateTime.now());
        userExam.setScore(calculateScore());
        userExam.setExamId(exam.getExamId());
        try {
            userExamDAO.createUserExam(userExam);
            UserExamSession userExamSession = UserExamSession.getInstance();
            userExamSession.setUserExam(userExamDAO.getUserExamByExamDetails(userSession.getUser().getUserId(), exam));
            goToResultPage();
        } catch (IOException | SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void updateSubmitButtonVisibility() {
        if (currentIndex == listQuestion.size() - 1) {
            submitExamButton.setVisible(true);
        } else {
            submitExamButton.setVisible(false);
        }
    }

    public void setQuestion(int index) {
        WebView questionWebView = new WebView();
        WebEngine webEngine = questionWebView.getEngine();
        webEngine.loadContent(listQuestion.get(index).getQuestion());
        vBoxContainer.getChildren().add(questionWebView);
    }

    public void setChoice(int index) {
        for (int i = 0; i < listQuestion.get(index).getChoiceAnswer().size(); i++) {
            RadioButton choiceRadio = new RadioButton();
            WebView choiceWebView = new WebView();
            WebEngine webEngine = choiceWebView.getEngine();
            webEngine.loadContent(listQuestion.get(index).getChoiceAnswer().get(i));
            choiceRadio.setGraphic(choiceWebView);
            vBoxContainer.getChildren().add(choiceRadio);
        }
        setGroupChoiceAnswer();
        radioAnswerGroup.selectedToggleProperty().addListener((observable, oldValue, newValue2) -> {
            if (newValue2 != null) {
                // Ensure that choiceNodes is correctly populated
                choiceNodes = vBoxContainer.getChildren().filtered(node -> node instanceof RadioButton);

                selectedAnswer.set(currentIndex, choiceNodes.indexOf(newValue2));
                System.out.println(choiceNodes.indexOf(newValue2));
                System.out.println();
            }
        });
    }

    public void showNavigation() {
        rootContainer.getChildren().add(navPane);
    }

    public void hideNavigation() {
        rootContainer.getChildren().remove(navPane);
    }

    public void setGroupNavigation() {
        navigationNodes = navigation2.getChildren().filtered(node -> node instanceof ToggleButton);
        navigationGroup = new ToggleGroup();
        for (Node node : navigationNodes) {
            ((ToggleButton) node).setToggleGroup(navigationGroup);
        }
    }

    public void setGroupChoiceAnswer() {
        choiceNodes = vBoxContainer.getChildren().filtered(node -> node instanceof RadioButton);
        radioAnswerGroup = new ToggleGroup();
        for (Node node : choiceNodes) {
            ((ToggleButton) node).setToggleGroup(radioAnswerGroup);
        }
    }

    public void nextQuestion() {
        currentIndex++;
        if (currentIndex < listQuestion.size()) {
            int indexTampil = currentIndex + 1;
            questionCountLabel.setText("Soal : " + indexTampil + "/" + listQuestion.size());
            navigationGroup.selectToggle((Toggle) navigationNodes.get(currentIndex));
            handleQuestionChange();
        } else {
            // Handle the case when there are no more questions
            currentIndex--;
        }
    }


    public void prevQuestion() {
        currentIndex--;
        if (currentIndex >= 0) {
            int indexTampil = currentIndex + 1;
            questionCountLabel.setText("Soal : " + indexTampil + "/" + listQuestion.size());
            navigationGroup.selectToggle((Toggle) navigationNodes.get(currentIndex));
            handleQuestionChange();
        } else {
            // Handle the case when there are no more previous questions
            currentIndex++;
        }
    }


    private void handleQuestionChange() {
        vBoxContainer.getChildren().clear();
        radioAnswerGroup.getToggles().clear();

        setQuestion(currentIndex);
        setChoice(currentIndex);

        choiceNodes = vBoxContainer.getChildren().filtered(node -> node instanceof RadioButton);

        if (selectedAnswer.get(currentIndex) != -1) {
            selectedNumber = (ToggleButton) choiceNodes.get(selectedAnswer.get(currentIndex));
            selectedNumber.setSelected(true);
        }
    }


    public void switchQuestion() {
        navigationGroup.selectedToggleProperty().addListener((observable, oldvalue, newValue) -> {
            if (newValue != null) {
                vBoxContainer.getChildren().clear();
                radioAnswerGroup.getToggles().clear();
                try {
                    prevIndex = navigationNodes.indexOf(oldvalue);
                    selectedNumber = (ToggleButton) choiceNodes.get(selectedAnswer.get(prevIndex));
                    selectedNumber.setSelected(false);
                } catch (Exception e) {
                    // Handle the exception, if needed
                }

                currentIndex = navigationNodes.indexOf(newValue);

                setQuestion(currentIndex);
                setChoice(currentIndex);
                int indexTampil = currentIndex + 1;
                questionCountLabel.setText("Soal : " + indexTampil + "/" + listQuestion.size());

                updateSubmitButtonVisibility();

                // Ensure that choiceNodes is correctly populated
                choiceNodes = vBoxContainer.getChildren().filtered(node -> node instanceof RadioButton);

                if (selectedAnswer.get(currentIndex) != -1) {
                    selectedNumber = (ToggleButton) choiceNodes.get(selectedAnswer.get(currentIndex));
                    selectedNumber.setSelected(true);
                }
            }
        });
    }

    private void submitExam() {
        double score = calculateScore();
    }

    private double calculateScore() {
        double correctAnswers = 0;
        for (int i = 0; i < listQuestion.size(); i++) {
            if (selectedAnswer.get(i) == listQuestion.get(i).getCorrectAnswerIndex()) {
                numberCorrectAnswer++;
                correctAnswers += scoreIncrement;
            }
        }
        return (double) correctAnswers;
    }

    private void displayResult(double score) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Exam Result");
        alert.setHeaderText(null);
        alert.setContentText("Your score: " + score + "%");

        alert.showAndWait();
    }

    public void getAllQuestion(Long examId) {
        QuestionDAO questionDAO = new QuestionDAO();
        listQuestion = questionDAO.getAllQuestionByExamId(examId);
    }

    public void goToResultPage() throws IOException {
        FXMLLoader loader = new FXMLLoader(UasPraktikumPboApplication.class.getResource("result-exam-view.fxml"));
        Parent root;
        try {
            root = loader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        ResultExamController controller = loader.getController();

        controller.initPrimaryStage(primaryStage);

        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
