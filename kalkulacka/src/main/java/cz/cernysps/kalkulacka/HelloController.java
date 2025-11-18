package cz.cernysps.kalkulacka;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

import java.net.URL;
import java.util.ResourceBundle;

public class HelloController implements Initializable {
    @Override

    public void initialize(URL url, ResourceBundle resourceBundle) {
        for (int i = 1; i < 10; i++) {
            Button button = new Button();
            button.prefWidth(30);
            button.prefHeight(30);
            button.setText(String.valueOf(i));
            button.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(ActionEvent e) {
                    String str = ((Button) e.getSource()).getText();
                    onBtnTlacitko(str);
                }
            });
            gridpane.add(button, (i-1)%3, 3-((i-1)/3)); // sloupce/řádky

        }
    }

    @FXML
    private GridPane gridpane;

    @FXML
    private Label lblDisplay;

    void onBtnTlacitko(String str) {

    }

}


