package work.guigen.knowledge.java_demo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Add VM Options
 * -Djavafx.allowjs=true
 */
public class S04FXMLTest extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/java_demo/fxml_example.fxml"));

        Scene scene = new Scene(root, 720, 400);

        stage.setTitle("FXML Welcome");
        stage.setScene(scene);
        stage.show();
    }


}
