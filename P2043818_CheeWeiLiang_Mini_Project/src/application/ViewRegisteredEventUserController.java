package application;

import java.net.URL;
import java.sql.Connection;
import java.sql.Date;
import java.util.ResourceBundle;

import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class ViewRegisteredEventUserController implements Initializable {
	ObservableList<Event> EventList = null;
	ObservableList<EventRegistered> EventRegisteredList = null;
	ObservableList<Event> EventRegisteredList2 = null;

	@FXML
	private Button btnBack;

	@FXML
	private Button btnUnregister;



	@FXML
	private TableColumn<Event, Date> colDate;

	@FXML
	private TableColumn<Event, Integer> colId;

	@FXML
	private TableColumn<Event, String> colName;

	@FXML
	private TableColumn<Event, Float> colPrice;

	@FXML
	private TableColumn<Event, Integer> colSlot;

	@FXML
	private TableColumn<Event, Integer> colSlottaken;

	@FXML
	private TableColumn<Event, String> colTimeEnd;

	@FXML
	private TableColumn<Event, String> colTimeStart;

	@FXML
	private TableColumn<Event, String> colType;

	@FXML
	private TableColumn<Event, String> colVenue;
	

	@FXML
	private TableColumn<Event, String> colOrganizer;

	@FXML
	private Text labelUsernameType;


	@FXML
	private TableView<Event> tableViewEvent;

	@FXML
	private TextField txtKeyword;

	static User userInfo;

	static Event eventInfo;

	Connection registeredEvent_conn = null;
	Connection conn = null;


	static DBConnectionEvent dbconnectionEvent = new DBConnectionEvent();
	static DBConnectionRegisteredEvent dbconnectionRegisteredEvent = new DBConnectionRegisteredEvent();

	@FXML
	void onBackClicked(ActionEvent event) {
		Stage EventStage = new Stage();
		ViewEventUserView viewEventWindow = new ViewEventUserView();
		viewEventWindow.start(EventStage);
		
		Stage window = (Stage) btnBack.getScene().getWindow();
		window.close();
	}
	
    @FXML
    void ontableViewEventclicked(MouseEvent event) {
    	if(tableViewEvent.getSelectionModel().getSelectedIndex() == -1)  btnUnregister.setDisable(true);
    	else btnUnregister.setDisable(false);
    	
    }

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		tableViewEvent.getItems().clear();
		conn = DBConnectionEvent.connectdb();
		registeredEvent_conn = DBConnectionRegisteredEvent.connectdb();

		int userid = ((User) DashboardController.getUserInfo()).getId();

		EventRegisteredList = dbconnectionRegisteredEvent.GetAllRegisteredEvent(userid, registeredEvent_conn);


		if (!(EventRegisteredList.isEmpty())) {
			EventRegisteredList2 = dbconnectionEvent.GetDetailsRegisteredEvent(EventRegisteredList, conn);

			colId.setCellValueFactory(new PropertyValueFactory<>("id"));
			colName.setCellValueFactory(new PropertyValueFactory<>("name"));
			colType.setCellValueFactory(new PropertyValueFactory<>("type"));
			colVenue.setCellValueFactory(new PropertyValueFactory<>("venue"));
			colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
			colTimeStart.setCellValueFactory(new PropertyValueFactory<>("timestart"));
			colTimeEnd.setCellValueFactory(new PropertyValueFactory<>("timeend"));
			colPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
			colSlot.setCellValueFactory(new PropertyValueFactory<>("slot"));
			colSlottaken.setCellValueFactory(new PropertyValueFactory<>("slottaken"));
			colOrganizer.setCellValueFactory(new PropertyValueFactory<>("organizer"));
			tableViewEvent.setItems(EventRegisteredList2);
		} else {
			System.out.print("null");
		}

	}

	@FXML
	void onRegisterclicked(ActionEvent event) {
		if (tableViewEvent.getSelectionModel().getSelectedIndex() != -1) {
			int selectedID = tableViewEvent.getSelectionModel().getSelectedIndex();
			String eventname = tableViewEvent.getItems().get(selectedID).getName();
			int eventid = tableViewEvent.getItems().get(selectedID).getId();
			dbconnectionRegisteredEvent.InsertRegisterEventQuery(eventid, eventname, userInfo.getId(),
					userInfo.getUsername(), userInfo.getEmail(), registeredEvent_conn);
		}
	}

	@FXML
	void onUnregisterclicked(ActionEvent event) {
		int selectedID = tableViewEvent.getSelectionModel().getSelectedIndex();

		if (tableViewEvent.getSelectionModel().getSelectedIndex() != -1) {
			String eventname = tableViewEvent.getItems().get(selectedID).getName();
			String username = userInfo.getUsername();
			dbconnectionRegisteredEvent.DeleteRegisteredEventQuery(username,eventname, registeredEvent_conn);
			tableViewEvent.getItems().remove(selectedID);
			dbconnectionEvent.DecEventQuery(eventname, conn);
			promptBox("Event - "+ eventname+" unregistered!","by Chee Wei Liang(P2043818)","Unregistered");
		}
	}

	public void setUserInfo(LoginInfo userInfo) {
		this.userInfo = (User) userInfo;
		labelUsernameType.setText(userInfo.getUsername() + " (" + userInfo.getType() + ")");

	}

	static LoginInfo getUserInfo() {
		return userInfo;

	}

	static Event getEventInfo() {
		return eventInfo;
	}
	public static void promptBox(String msg, String title, String header) {
		Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle(title);
		alert.setHeaderText(header);
		alert.setContentText(msg);
		alert.showAndWait();
	}
}
