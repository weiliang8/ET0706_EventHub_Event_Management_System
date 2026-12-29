package application;

import java.net.URL;
import java.sql.Connection;
import java.sql.Date;
import java.util.ResourceBundle;

import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class ViewEventUserController implements Initializable {
	ObservableList<Event> EventList = null;

	

	@FXML
	private Button btnBack;

	@FXML
	private Button btnRegister;

	@FXML
	private Button btnUnregister;

	@FXML
	private Button btnUpdate;
	
	@FXML
	private Button btnViewregistered;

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
	private TableColumn<Event, Date> colDate1;

	@FXML
	private TableColumn<Event, Integer> colId1;

	@FXML
	private TableColumn<Event, String> colName1;

	@FXML
	private TableColumn<Event, Float> colPrice1;

	@FXML
	private TableColumn<Event, Integer> colSlot1;

	@FXML
	private TableColumn<Event, Integer> colSlottaken1;

	@FXML
	private TableColumn<Event, String> colTimeEnd1;

	@FXML
	private TableColumn<Event, String> colTimeStart1;

	@FXML
	private TableColumn<Event, String> colType1;

	@FXML
	private TableColumn<Event, String> colVenue1;

	@FXML
	private TableColumn<Event, String> colOrganizer;

	@FXML
	private TableColumn<Event, String> colOrganizer1;


	@FXML
	private Text labelUsernameType;

	@FXML
	private Text labelUsernameType1;

	@FXML
	private TableView<Event> tableViewEvent;

	@FXML
	private TableView<Event> tableViewEvent1;
	
	@FXML
	private TextField txtKeyword;
	
	@FXML
	private AnchorPane anchorpane;

	static User userInfo;

	static Event eventInfo;

	Connection conn = null;
	Connection registeredEvent_conn = null;

	static DBConnectionEvent dbconnectionEvent = new DBConnectionEvent();
	static DBConnectionRegisteredEvent dbconnectionRegisteredEvent = new DBConnectionRegisteredEvent();

	@FXML
	void onBackClicked(ActionEvent event) {
		Stage DashboardStage = new Stage();
		DashboardView2 DashboardWindow = new DashboardView2();
		DashboardWindow.start(DashboardStage);
		
		Stage window = (Stage) btnBack.getScene().getWindow();
		window.close();
	}
	
	
	
	@FXML
	void onViewregisterclicked(ActionEvent event) {
		ViewRegisteredEventUserView viewEventWindow = new ViewRegisteredEventUserView();
		Stage ViewEventStage = new Stage();
		viewEventWindow.start(ViewEventStage);
		
		Stage window = (Stage) btnViewregistered.getScene().getWindow();
		window.close();
	}


	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		tableViewEvent.getItems().clear();
		//ObservableList<Event> EventListFiltered = null;


		conn = DBConnectionEvent.connectdb();
		registeredEvent_conn = DBConnectionRegisteredEvent.connectdb();
		String username = ((User) DashboardController.getUserInfo()).getUsername();
		int userage = ((User) DashboardController.getUserInfo()).getAge();
		int userid = ((User) DashboardController.getUserInfo()).getId();
		EventList = dbconnectionEvent.GetAllEventBasedUserAge(userid,username,userage, conn);
		
		//EventList = dbconnectionRegisteredEvent.GetAllEvent(userid, username, EventList, registeredEvent_conn);

		//EventRegisteredList = dbconnectionRegisteredEvent.GetAllRegisteredEvent(userid, registeredEvent_conn);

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
		tableViewEvent.setItems(EventList);
	}
	
	@FXML
    void ontableViewEventclicked(MouseEvent event) {
    	if(tableViewEvent.getSelectionModel().getSelectedIndex() == -1)  btnRegister.setDisable(true);
    	else btnRegister.setDisable(false);
    	
    }

	@FXML
	void onRegisterclicked(ActionEvent event) {
		if (tableViewEvent.getSelectionModel().getSelectedIndex() != -1) {
			int selectedID = tableViewEvent.getSelectionModel().getSelectedIndex();
			String eventname = tableViewEvent.getItems().get(selectedID).getName();
			int eventid = tableViewEvent.getItems().get(selectedID).getId();
			Date eventdate = tableViewEvent.getItems().get(selectedID).getDate();
			String eventstart = tableViewEvent.getItems().get(selectedID).getTimestart();
			String eventend = tableViewEvent.getItems().get(selectedID).getTimeend();
			float eventprice = tableViewEvent.getItems().get(selectedID).getPrice();
			String eventvenue = tableViewEvent.getItems().get(selectedID).getVenue();

			

			eventInfo = new Event(eventid,eventname,eventvenue,eventdate,eventstart,eventend,eventprice);
			System.out.print(eventInfo.getName());
			PaymentView paymentview = new PaymentView();
			Stage ViewEventStage = new Stage();
			paymentview.start(ViewEventStage);
			
			Stage window = (Stage) btnRegister.getScene().getWindow();
			window.close();
			
//			dbconnectionRegisteredEvent.InsertRegisterEventQuery(eventid, eventname, userInfo.getId(),
//					userInfo.getUsername(), userInfo.getEmail(), registeredEvent_conn);
//			dbconnectionEvent.IncEventQuery(eventid, conn);
//			tableViewEvent.getItems().remove(selectedID);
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

}
