package application;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class SignupTypeController {
	
    @FXML
    private Button btnBack;

    @FXML
    private Button btnOrganizer;

    @FXML
    private Button btnUser;

    @FXML
    void onOrganizerClicked(ActionEvent event) {
		Parent root = null;
		try {
			root = FXMLLoader.load(getClass().getResource("SignupOrganizer.fxml"));
		} catch (IOException e) {
			e.printStackTrace();
		}
		  Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
		  Scene scene = new Scene(root);
		  stage.setScene(scene);
		  stage.show();
    }

    @FXML
    void onUserClicked(ActionEvent event) {
		Parent root = null;
		try {
			root = FXMLLoader.load(getClass().getResource("SignupUser.fxml"));
		} catch (IOException e) {
			e.printStackTrace();
		}
		  Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
		  Scene scene = new Scene(root);
		  stage.setScene(scene);
		  stage.show();
    }
    
    @FXML
    void onBackClicked(ActionEvent event) {
		Parent root = null;
		try {
			root = FXMLLoader.load(getClass().getResource("Signin.fxml"));
		} catch (IOException e) {
			e.printStackTrace();
		}
		  Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
		  Scene scene = new Scene(root);
		  stage.setScene(scene);
		  stage.show();
    }
    

}
