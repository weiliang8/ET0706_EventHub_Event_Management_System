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
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class SigninController implements Initializable {

	@FXML
	private Button btnSignin;

	@FXML
	private Button btnSignup;

	@FXML
	private PasswordField txtLoginPassword;

	@FXML
	private TextField txtLoginUsername;

	@FXML
	private Text labelLoginError;

	Connection conn = null;
	static DBConnection dbconnection = new DBConnection();

	static String name = "";
	static String type = "";

	static LoginInfo user = null;

	@FXML
	void onSigninClicked(ActionEvent event) {
		String username = txtLoginUsername.getText();
		String password = txtLoginPassword.getText();
		try {
		if (username.isBlank() && !password.isBlank()) {
			labelLoginError.setText("Fill in Username!");
		} else if (!username.isBlank() && password.isBlank()) {
			labelLoginError.setText("Fill in Password!");
		} else if (username.isBlank() && password.isBlank()) {
			labelLoginError.setText("Fill in Username & Password!");
		} else {
			user = dbconnection.LoginQuery(username, password, conn);
			if (user != null) {
				System.out.println("Logging success");
				labelLoginError.setText("");
				name = user.getUsername();
				startDashboardWindow(user.getType());
			} else {
				System.out.println("Username/Password invaild");
				labelLoginError.setText("Username/Password invaild");
			}
		}
		}catch(Exception e) {
			System.out.println("Error");
			labelLoginError.setText("Error!");
		}
	}

	@FXML
	void onSignupClicked(ActionEvent event) {
		Parent root = null;
		try {
			root = FXMLLoader.load(getClass().getResource("SignupType.fxml"));
		} catch (IOException e) {
			e.printStackTrace();
		}
		  Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
		  Scene scene = new Scene(root);
		  stage.setScene(scene);
		  stage.show();
	}

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		conn = DBConnection.connectdb();
		
		txtLoginUsername.textProperty().addListener(new ChangeListener(txtLoginUsername, 20));
		txtLoginPassword.textProperty().addListener(new ChangeListener(txtLoginPassword, 20));

	}

	
	public void startDashboardWindow(String type) {
		Stage DashboardStage = new Stage();
		DashboardView DashboardWindow = new DashboardView();
		DashboardWindow.start(DashboardStage);

	};

	public static String getInfo() {
		return name;
	}

	public static LoginInfo getUserInfo() {
		return user;
	}
}
