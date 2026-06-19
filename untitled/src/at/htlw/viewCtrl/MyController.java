package at.htlw.viewCtrl;

import at.htlw.model.MyModel;
import javafx.fxml.Initializable;

import java.net.URL;
import java.util.ResourceBundle;

public class MyController implements Initializable {
    MyModel model;


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        model = new MyModel();




    }
}
