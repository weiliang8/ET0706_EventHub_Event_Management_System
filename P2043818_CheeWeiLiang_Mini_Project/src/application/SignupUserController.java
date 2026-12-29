package application;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.util.ResourceBundle;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class SignupUserController implements Initializable {

	@FXML
	private Button btnBack;

	@FXML
	private Button btnSignup;
	

	@FXML
	private Text labelAge;

	@FXML
	private Text labelerror;

	@FXML
	private Slider sliderSignupAge;

	@FXML
	private TextField txtResidentialArea;

	@FXML
	private TextField txtSignupEmail;

	@FXML
	private PasswordField txtSignupPassword;

	@FXML
	private TextField txtSignupUsername;

	Connection conn = null;
	DBConnection dbconnection = new DBConnection();
	int age;

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		
		conn = DBConnection.connectdb();
		sliderSignupAge.valueProperty().addListener(new ChangeListener<Number>() {
			@Override
			public void changed(ObservableValue<? extends Number> arg0, Number arg1, Number arg2) {
			    age = (int) sliderSignupAge.getValue();
				labelAge.setText(Integer.toString(age));
			};

		});
		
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
		String residentialArea = txtResidentialArea.getText();
		String statusmsg = "";

		if (username.isBlank() || password.isBlank() || email.isBlank() || residentialArea.isBlank()) {
			labelerror.setText("Fill in all the details!");
		} else {
			if (dbconnection.InsertUserQuery(username, password, email, residentialArea, age, conn)) {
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
