package wildanidanialnafis.uaspbo;

import javafx.application.Application;
import javafx.stage.Stage;
import wildanidanialnafis.uaspbo.scenebuilder.StartScene;

import java.io.IOException;

public class UasPraktikumPboApplication extends Application {

	@Override
	public void start(Stage primaryStage) throws IOException {
		StartScene startScene = new StartScene(primaryStage);
	}

	public static void main(String[] args) {
		launch(args);
	}
}
