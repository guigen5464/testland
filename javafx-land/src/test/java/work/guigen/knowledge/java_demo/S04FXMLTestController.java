package work.guigen.knowledge.java_demo;
 
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.text.Text;
 
public class S04FXMLTestController {
    @FXML public Text actiontarget;
    
    @FXML public void handleSubmitButtonAction(ActionEvent event) {
        actiontarget.setText("Sign in button pressed");
    }

}