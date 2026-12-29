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
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class ViewEventController implements Initializable {
	ObservableList<Event> EventList = null;

	@FXML
	private Button btnBack;

	@FXML
	private Button btnCreate;

	@FXML
	private Button btnDelete;

	@FXML
	private Button btnUpdate;
	
	@FXML
    private Button btnViewAttendee;

	@FXML
	private TableColumn<Event, Integer> colAgeMin;

	@FXML
	private TableColumn<Event, Integer> colAgeMax;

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
	private Text labelUsernameType;

	@FXML
	private Text labelUsernameType1;

	@FXML
	private TableView<Event> tableViewEvent;

	@FXML
	private TextField txtKeyword;

	static LoginInfo userInfo;
	
	static Event eventInfo;

	Connection conn = null;
	static DBConnectionEvent dbconnectionEvent = new DBConnectionEvent();

	@FXML
	void onBackClicked(ActionEvent event) {
		Stage DashboardStage = new Stage();
		DashboardView2 DashboardWindow = new DashboardView2();
		DashboardWindow.start(DashboardStage);
		
		Stage window = (Stage) btnBack.getScene().getWindow();
		window.close();
	}

	@FXML
	void onCreateclicked(ActionEvent event) {
		CreateEventView createEventWindow = new CreateEventView();
		Stage CreateEventStage = new Stage();
		createEventWindow.start(CreateEventStage);

		Stage window = (Stage) btnCreate.getScene().getWindow();
		window.close();
	}

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		tableViewEvent.getItems().clear();

		conn = DBConnectionEvent.connectdb();
		String username = DashboardController.getUserInfo().getUsername();
		EventList = dbconnectionEvent.GetAllEventBasedOrganizer(username, conn);
		
		colId.setCellValueFactory(new PropertyValueFactory<>("id"));
		colName.setCellValueFactory(new PropertyValueFactory<>("name"));
		colType.setCellValueFactory(new PropertyValueFactory<>("type"));
		colVenue.setCellValueFactory(new PropertyValueFactory<>("venue"));
		colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
		colTimeStart.setCellValueFactory(new PropertyValueFactory<>("timestart"));
		colTimeEnd.setCellValueFactory(new PropertyValueFactory<>("timeend"));
		colPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
		colAgeMin.setCellValueFactory(new PropertyValueFactory<>("agemin"));
		colAgeMax.setCellValueFactory(new PropertyValueFactory<>("agemax"));
		colSlot.setCellValueFactory(new PropertyValueFactory<>("slot"));
		colSlottaken.setCellValueFactory(new PropertyValueFactory<>("slottaken"));

		tableViewEvent.setItems(EventList);
	}

	@FXML
	void onDeleteclicked(ActionEvent event) {
		if (tableViewEvent.getSelectionModel().getSelectedIndex() != -1) {
			int selectedID = tableViewEvent.getSelectionModel().getSelectedIndex();
			String eventname = tableViewEvent.getItems().get(selectedID).getName();
			int eventid = tableViewEvent.getItems().get(selectedID).getId();
			dbconnectionEvent.DeleteEventQuery(eventid, eventname, conn);
			tableViewEvent.getItems().remove(selectedID);
		}
	}

	@FXML
	void onUpdateclicked(ActionEvent event) {
		if (tableViewEvent.getSelectionModel().getSelectedIndex() != -1) {
			int selectedID = tableViewEvent.getSelectionModel().getSelectedIndex();
			String name = tableViewEvent.getItems().get(selectedID).getName();
			int id = tableViewEvent.getItems().get(selectedID).getId();
			//eventInfo = new Event(eventid,eventname);
			String type = tableViewEvent.getItems().get(selectedID).getType();
			String venue = tableViewEvent.getItems().get(selectedID).getVenue();
			Date date =tableViewEvent.getItems().get(selectedID).getDate();
			String timestart = tableViewEvent.getItems().get(selectedID).getTimestart();
			String timeend =tableViewEvent.getItems().get(selectedID).getTimeend();
			float price = tableViewEvent.getItems().get(selectedID).getPrice();
			int agemin =tableViewEvent.getItems().get(selectedID).getAgemin();
			int agemax =tableViewEvent.getItems().get(selectedID).getAgemax();
			int slot =tableViewEvent.getItems().get(selectedID).getSlot();
			String organizer = tableViewEvent.getItems().get(selectedID).getOrganizer();
			int slottaken = tableViewEvent.getItems().get(selectedID).getSlottaken();

			eventInfo = new Event(id,name,type,venue,date,timestart,timeend,price,agemin,agemax,slot,organizer,slottaken);

			
			UpdateEventView updateEventWindow = new UpdateEventView();
			Stage UpdateEventStage = new Stage();
			updateEventWindow.start(UpdateEventStage);
			
			Stage window = (Stage) btnUpdate.getScene().getWindow();
			window.close();
		}

	}
	
	@FXML
    void ontableViewEventclicked(MouseEvent event) {
    	if(tableViewEvent.getSelectionModel().getSelectedIndex() == -1)  {
    		btnViewAttendee.setDisable(true);
    		btnUpdate.setDisable(true);
    		btnDelete.setDisable(true);

    	}
    	else {
    		btnViewAttendee.setDisable(false);
    		btnUpdate.setDisable(false);
    		btnDelete.setDisable(false);
    	}
    	
    }
	
	@FXML
    void onViewAttendee(ActionEvent event) {
		if (tableViewEvent.getSelectionModel().getSelectedIndex() != -1) {
			int selectedID = tableViewEvent.getSelectionModel().getSelectedIndex();
			String name = tableViewEvent.getItems().get(selectedID).getName();
			int id = tableViewEvent.getItems().get(selectedID).getId();
	
			eventInfo = new Event(id,name);

			ViewRegisteredAttendeeView Window = new ViewRegisteredAttendeeView();
			Stage Stage = new Stage();
			Window.start(Stage);
			
			Stage window = (Stage) btnViewAttendee.getScene().getWindow();
			window.close();
		}
    }

	public void setUserInfo(LoginInfo userInfo) {
		this.userInfo = userInfo;
		labelUsernameType.setText(userInfo.getUsername() + " (" + userInfo.getType() + ")");

	}

	static LoginInfo getUserInfo() {
		return userInfo;

	}
	
	static Event getEventInfo() {
		return eventInfo;

	}

}
