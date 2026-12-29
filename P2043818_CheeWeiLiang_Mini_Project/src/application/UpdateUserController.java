package application;

import java.net.URL;
import java.sql.Connection;
import java.util.ResourceBundle;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class UpdateUserController implements Initializable {

    @FXML
    private Button btnBack;

    @FXML
    private Button btnUpdate;

    @FXML
    private Text labelUsernameType;

    @FXML
    private Text labelUsernameType1;
    
    @FXML
    private Slider sliderSignupAge;
    
    @FXML
    private Text labelAge;
    
    @FXML
    private TextField txtResidentialArea;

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
	Connection registeredEvent_conn = null;
	DBConnectionRegisteredEvent dbconnectionRegisteredEvent = new DBConnectionRegisteredEvent();
	
	
	int age;

	
    @Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		conn = DBConnection.connectdb();
		connevent = DBConnectionEvent.connectdb();
		registeredEvent_conn = DBConnectionRegisteredEvent.connectdb();

		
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
    	Stage DashboardStage = new Stage();
		DashboardView2 DashboardWindow2 = new DashboardView2();
		DashboardWindow2.start(DashboardStage);
		
    	Stage window = (Stage) btnBack.getScene().getWindow();
		window.close();
    }

    @FXML
    void onUpdateClicked(ActionEvent event) {
    	String username = txtUsername.getText();
		String password = txtPassword.getText();
		String email = txtEmail.getText();
		String residentialArea = txtResidentialArea.getText();
		String statusmsg = "";

		if (username.isBlank() || password.isBlank() || email.isBlank() || residentialArea.isBlank()) {
			labelerror.setText("Fill in all the details!");
		} else {
			if (dbconnection.UpdateUserQuery(username, password, email,residentialArea,age,user.getId(),user.getUsername(),conn)) {
				dbconnectionRegisteredEvent.UpdateUserinfoQuery(user.getId(),username,email, registeredEvent_conn );
				statusmsg = "Account: "+username+" successfully updated!";
				
				Stage DashboardStage = new Stage();
				DashboardView2 DashboardWindow = new DashboardView2();
				DashboardWindow.start(DashboardStage);
				
				Stage Window = (Stage) btnUpdate.getScene().getWindow();
				Window.close();
				promptBox(statusmsg,"by Chee Wei Liang(P2043818)","Success");
			} else {
				statusmsg = "Error: Account: "+username+" failed to update!";
				promptBox(statusmsg,"by Chee Wei Liang(P2043818)","Failed");
			}
		}
    }
    
    void setUserInfo(User loginInfo) {
		this.user=loginInfo;
		labelUsernameType.setText(loginInfo.getUsername()+" ("+loginInfo.getType()+")" );
		txtUsername.setText(loginInfo.getUsername());
		txtPassword.setText(loginInfo.getPassword());
		txtEmail.setText(loginInfo.getEmail());
		txtResidentialArea.setText(loginInfo.getResidentialarea());
		labelAge.setText(Integer.toString(loginInfo.getAge()));
		sliderSignupAge.setValue(loginInfo.getAge());
	}
    
    public static void promptBox(String msg, String title, String header) {
		Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle(title);
		alert.setHeaderText(header);
		alert.setContentText(msg);
		alert.showAndWait();
	}

}
