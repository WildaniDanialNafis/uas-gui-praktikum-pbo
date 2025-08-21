package wildanidanialnafis.uaspbo.scenebuilder;


import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import wildanidanialnafis.uaspbo.UasPraktikumPboApplication;
import wildanidanialnafis.uaspbo.controller.*;

import java.io.IOException;

public class StartScene {

    public StartScene(Stage primaryStage) throws IOException {
        FXMLLoader loader = new FXMLLoader(UasPraktikumPboApplication.class.getResource("login-and-register-view.fxml"));
        Parent root = loader.load();

        LoginAndRegisterController controller = loader.getController();

        controller.initPrimaryStage(primaryStage);

        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
