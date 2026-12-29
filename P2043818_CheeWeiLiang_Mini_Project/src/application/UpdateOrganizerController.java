package application;

import java.net.URL;
import java.sql.Connection;
import java.util.ResourceBundle;

import javafx.beans.value.ChangeListener;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class UpdateOrganizerController implements Initializable {

    @FXML
    private Button btnBack;

    @FXML
    private Button btnUpdate;

    @FXML
    private Text labelUsernameType;

    @FXML
    private Text labelUsernameType1;

    @FXML
    private TextField txtEmail;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private TextField txtUsername;
    
    @FXML
    private Text labelerror;
    
    LoginInfo user = null;

    Connection conn = null;
	DBConnection dbconnection = new DBConnection();
	
	Connection connevent = null;
	DBConnectionEvent dbconnectionevent = new DBConnectionEvent();
	


	
	

    @Override
	public void initialize(URL arg0, ResourceBundle arg1) {

		conn = DBConnection.connectdb();
		connevent = DBConnectionEvent.connectdb();

	}
    
    @FXML
    void onBackClicked(ActionEvent event) {
    	Stage DashboardStage = new Stage();
		DashboardView2 DashboardWindow = new DashboardView2();
		DashboardWindow.start(DashboardStage);
		
    	Stage window = (Stage) btnBack.getScene().getWindow();
		window.close();
    }

    @FXML
    void onUpdateClicked(ActionEvent event) {
    	String username = txtUsername.getText();
		String password = txtPassword.getText();
		String email = txtEmail.getText();
		
		String statusmsg = "";

		if (username.isBlank() || password.isBlank() || email.isBlank()) {
			labelerror.setText("Fill in all the details!");
		} else {
			if (dbconnection.UpdateOrganizerQuery(username, password, email,user.getId(),user.getUsername(),conn)) {
				dbconnectionevent.UpdateOrganizernameQuery(user.getId(),username,connevent);
				statusmsg = "Account: "+username+" successfully updated!";
				
				Stage DashboardStage = new Stage();
				DashboardView2 DashboardWindow = new DashboardView2();
				DashboardWindow.start(DashboardStage);
				Stage window = (Stage)btnUpdate.getScene().getWindow();
				window.close();
				promptBox(statusmsg,"Account update","Success");
			} else {
				statusmsg = "Error: Account: "+username+" failed to update!";
				promptBox(statusmsg,"Account update","Failed");
			}
			
		}
    }
    
    void setUserInfo(LoginInfo user) {
		this.user=user;
		labelUsernameType.setText(user.getUsername()+" ("+user.getType()+")" );
		txtUsername.setText(user.getUsername());
		txtPassword.setText(user.getPassword());
		txtEmail.setText(user.getEmail());
	}
    
    public static void promptBox(String msg, String title, String header) {
		Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle(title);
		alert.setHeaderText(header);
		alert.setContentText(msg);
		alert.showAndWait();
	}

}
