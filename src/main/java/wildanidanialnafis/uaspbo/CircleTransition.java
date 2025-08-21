package wildanidanialnafis.uaspbo;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

public class CircleTransition extends Application {
    private int seconds; // Initial time in seconds

    @Override
    public void start(Stage primaryStage) {
        Label timerLabel = new Label();
        TextField minutesInput = new TextField();
        minutesInput.setPromptText("Enter minutes");

        VBox layout = new VBox(10);
        layout.getChildren().addAll(minutesInput, timerLabel);

        // Set up the timeline and label
        Timeline timeline = new Timeline(
                new KeyFrame(Duration.seconds(1), event -> {
                    seconds--;
                    String formattedTime = formatTime(seconds);
                    timerLabel.setText("Time: " + formattedTime);
                })
        );

        timeline.setOnFinished(event -> {
            System.out.println("done");
        });

        // Set the timeline to repeat until seconds become zero
        timeline.setCycleCount(Timeline.INDEFINITE);

        // Set up the start button
        minutesInput.setOnAction(event -> {
            try {
                int minutes = Integer.parseInt(minutesInput.getText());
                seconds = minutes * 5;

                // Start the timeline
                timeline.playFromStart();
            } catch (NumberFormatException e) {
                // Handle invalid input (non-numeric)
                timerLabel.setText("Invalid input");
            }
        });

        StackPane root = new StackPane();
        root.getChildren().add(layout);

        Scene scene = new Scene(root, 300, 200);

        primaryStage.setTitle("JavaFX Countdown Timer");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

    // Helper method to format seconds into HH:mm:ss
    private String formatTime(int seconds) {
        int hours = seconds / 3600;
        int minutes = (seconds % 3600) / 60;
        int secs = seconds % 60;

        return String.format("%02d:%02d:%02d", hours, minutes, secs);
    }
}
