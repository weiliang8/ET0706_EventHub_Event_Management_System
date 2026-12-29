package application;

import java.net.URL;
import java.sql.Connection;
import java.util.ResourceBundle;

import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class ViewRegisteredAttendeeController implements Initializable {

    @FXML
    private AnchorPane anchorpane;

    @FXML
    private Button btnBack;


    @FXML
    private Button btnRemove;

    @FXML
    private TableColumn<EventRegistered, String> colEmail;

    @FXML
    private TableColumn<EventRegistered, Integer> colId;

    @FXML
    private TableColumn<EventRegistered, String> colName;

    @FXML
    private Text labelUsernameType;

    @FXML
    private Text labelEventname;

    @FXML
    private TableView<EventRegistered> tableViewUser;
    
	Connection registeredEvent_conn = null;

	 LoginInfo userInfo;
	 Event eventInfo;
	static DBConnectionRegisteredEvent dbconnectionRegisteredEvent = new DBConnectionRegisteredEvent();
	ObservableList<EventRegistered> AttendeeList = null;
	Connection conn = null;
	static DBConnectionEvent dbconnectionEvent = new DBConnectionEvent();


    @FXML
    void onBackClicked(ActionEvent event) {
    	Stage EventStage = new Stage();
		ViewEventView viewEventWindow = new ViewEventView();
		viewEventWindow.start(EventStage);
		
		Stage window = (Stage) btnBack.getScene().getWindow();
		window.close();
    }

    @FXML
    void onRemoveClicked(ActionEvent event) {
    	if (tableViewUser.getSelectionModel().getSelectedIndex() != -1) {
			int selectedID = tableViewUser.getSelectionModel().getSelectedIndex();
			int registeredid = tableViewUser.getItems().get(selectedID).getId();
			dbconnectionRegisteredEvent.DeleteAttendeeEventQuery(registeredid, registeredEvent_conn);
			dbconnectionEvent.DecEventQuery(eventInfo.getName(), conn);
			tableViewUser.getItems().remove(selectedID);
    }
    }

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		registeredEvent_conn = dbconnectionRegisteredEvent.connectdb();
		conn = DBConnectionEvent.connectdb();

		String eventname = ViewEventController.getEventInfo().getName();
		int eventid= ViewEventController.getEventInfo().getId();
		AttendeeList=dbconnectionRegisteredEvent.GetAllAttendee(eventid,eventname,registeredEvent_conn);
		colId.setCellValueFactory(new PropertyValueFactory<>("id"));
		colName.setCellValueFactory(new PropertyValueFactory<>("username"));
		colEmail.setCellValueFactory(new PropertyValueFactory<>("useremail"));	
		tableViewUser.setItems(AttendeeList);

	}
	
	@FXML
    void ontableViewEventclicked(MouseEvent event) {
    	if(tableViewUser.getSelectionModel().getSelectedIndex() == -1)  btnRemove.setDisable(true);
    	else btnRemove.setDisable(false);
    	
    }
	
	public void setUserInfo(LoginInfo userInfo) {
		this.userInfo = userInfo;
		labelUsernameType.setText(userInfo.getUsername() + " (" + userInfo.getType() + ")");

	}
	
	public void setEventInfo(Event eventInfo) {
		this.eventInfo=eventInfo;
		labelEventname.setText("View Event Attendees ("+eventInfo.getName()+")");

	}
}
