package application;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class SignupOrganizerController implements Initializable{

    @FXML
    private Button btnBack;

    @FXML
    private Button btnSignup;

    @FXML
    private TextField txtSignupEmail;

    @FXML
    private PasswordField txtSignupPassword;

    @FXML
    private TextField txtSignupUsername;
    
	@FXML
	private Text labelerror;
    
    Connection conn = null;
	DBConnection dbconnection = new DBConnection();

    @Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		conn = DBConnection.connectdb();
		txtSignupUsername.textProperty().addListener(new ChangeListener(txtSignupUsername, 20));
		txtSignupPassword.textProperty().addListener(new ChangeListener(txtSignupPassword, 20));
		txtSignupEmail.textProperty().addListener(new ChangeListener(txtSignupEmail, 40));
	}
    
    @FXML
    void onBackClicked(ActionEvent event) {
		switchscene("SignupType", event);
    }

    @FXML
    void onSignupClicked(ActionEvent event) {
    	String username = txtSignupUsername.getText();
		String password = txtSignupPassword.getText();
		String email = txtSignupEmail.getText();
		
		String statusmsg = "";

		if (username.isBlank() || password.isBlank() || email.isBlank()) {
			labelerror.setText("Fill in all the details!");
		} else {
			if (dbconnection.InsertOrganizerQuery(username, password, email,conn)) {
				statusmsg = "Account: "+username+" successfully created!";
				switchscene("Signin", event);
				promptBox(statusmsg,"by Chee Wei Liang(P2043818)","Success");
			} else {
				statusmsg = "Error: Account: "+username+" failed to create!";
				promptBox(statusmsg,"by Chee Wei Liang(P2043818)","Failed");
			}
			
		}

    }
    
    public static void promptBox(String msg, String title, String header) {
		Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle(title);
		alert.setHeaderText(header);
		alert.setContentText(msg);
		alert.showAndWait();
	}
    
	public void switchscene(String type,ActionEvent event) {
		Parent root = null;
		try {
			if(type.equals("SignupType"))root = FXMLLoader.load(getClass().getResource("SignupType.fxml"));
			else if(type.equals("Signin"))root = FXMLLoader.load(getClass().getResource("Signin.fxml"));
		} catch (IOException e) {
			e.printStackTrace();
		}
		  Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
		  Scene scene = new Scene(root);
		  stage.setScene(scene);
		  stage.show();
	}

	

}
