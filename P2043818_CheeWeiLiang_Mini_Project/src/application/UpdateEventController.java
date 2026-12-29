package application;

import java.net.URL;
import java.sql.Connection;
import java.time.LocalDate;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class UpdateEventController implements Initializable {
	private ObservableList<String> eventTypeList = FXCollections.observableArrayList("Conference", "Workshop",
			"Trade show", "Event Expo", "Other");
	

	@FXML
	private Button btnBack;

	@FXML
	private Button btnCreate;

	@FXML
	private ComboBox<?> combobxType;

	@FXML
	private DatePicker datepicker;

	@FXML
	private Text labelAge;

	@FXML
	private Text labelAge2;

	@FXML
	private Text labelDate;

	@FXML
	private Text labelName;

	@FXML
	private Text labelPrice;

	@FXML
	private Text labelPrice2;

	@FXML
	private Text labelTime;

	@FXML
	private Text labelTime2;

	@FXML
	private Text labelTime3;

	@FXML
	private Text labelType;

	@FXML
	private Text labelUsernameType;

	@FXML
	private Text labelUsernameType1;

	@FXML
	private Text labelVenue;

	@FXML
	private TextField txtAgeMax;

	@FXML
	private TextField txtAgeMin;

	@FXML
	private TextField txtName;

	@FXML
	private TextField txtPrice;

	@FXML
	private TextField txtTimeEnd1;

	@FXML
	private TextField txtTimeEnd2;

	@FXML
	private TextField txtTimeStart1;

	@FXML
	private TextField txtTimeStart2;

	@FXML
	private TextField txtVenue;

	@FXML
	private Text lblError;

	@FXML
	private TextField txtSlot;



	@FXML
	private Text labelSlot;

	Connection conn = null;

	LoginInfo user = null;

	String txtcopy = null;

	Event orginalevent = null;
	Event updateevent = null;

	static DBConnectionEvent dbconnectionEvent = new DBConnectionEvent();
	Connection registeredEvent_conn = null;
	DBConnectionRegisteredEvent dbconnectionRegisteredEvent = new DBConnectionRegisteredEvent();

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		conn = DBConnectionEvent.connectdb();
		registeredEvent_conn = DBConnectionRegisteredEvent.connectdb();

		combobxType.setItems((ObservableList) eventTypeList);
		combobxType.getSelectionModel().select(0);

		// set max length
		int maxlength = 2;
		txtAgeMin.textProperty().addListener(new ChangeListener(txtAgeMin, maxlength));
		txtAgeMax.textProperty().addListener(new ChangeListener(txtAgeMax, maxlength));
		txtTimeStart1.textProperty().addListener(new ChangeListener(txtTimeStart1, maxlength));
		txtTimeStart2.textProperty().addListener(new ChangeListener(txtTimeStart2, maxlength));
		txtTimeStart1.textProperty().addListener(new ChangeListener(txtTimeStart1, maxlength));
		txtTimeStart2.textProperty().addListener(new ChangeListener(txtTimeStart2, maxlength));
		txtTimeEnd1.textProperty().addListener(new ChangeListener(txtTimeEnd1, maxlength));
		txtTimeEnd2.textProperty().addListener(new ChangeListener(txtTimeEnd2, maxlength));

//		event = dbconnectionEvent.GetAllEventBasedIDName(Integer. parseInt(labelstoreid.getText()), labelstorename.getText(), conn);
//		txtName.setText(event.getName());
//		txtVenue.setText(event.getVenue());
		
//		System.out.println("yo:"+labelstoreid.getText());
		
		//Date input = new Date();
		//LocalDate date = LocalDate.ofInstant(event.getDate(), ZoneId.systemDefault());
		//datepicker.setValue((event.getDate()));
//		txtTimeStart1.getText();
//		txtTimeStart2.getText();
//		txtTimeEnd1.getText();
//		txtTimeEnd2.getText();

	}

	public void initialize() {
//    	combobxType.setItems((ObservableList)eventTypeList );
//    	combobxType.getSelectionModel().select(0);
	}

	@FXML
	void onBackClicked(ActionEvent event) {
		Stage window = (Stage) btnBack.getScene().getWindow();
		window.close();

		ViewEventView viewEventWindow = new ViewEventView();
		Stage ViewEventStage = new Stage();
		viewEventWindow.start(ViewEventStage);
	}

	@FXML
	void onCreateclicked(ActionEvent event) {
		String error = "";
		String name = txtName.getText();
		String venue = txtVenue.getText();
		LocalDate date = datepicker.getValue();
		String timestart1 = txtTimeStart1.getText();
		String timestart2 = txtTimeStart2.getText();
		String timeend1 = txtTimeEnd1.getText();
		String timeend2 = txtTimeEnd2.getText();

		String Agemin = txtAgeMin.getText();
		String Agemax = txtAgeMax.getText();
		String type = "";
		String Price = txtPrice.getText();
		String Slot = txtSlot.getText();

		switch (combobxType.getSelectionModel().getSelectedIndex()) {
		case 0:
			type = eventTypeList.get(0);
			break;
		case 1:
			type = eventTypeList.get(1);
			break;
		case 2:
			type = eventTypeList.get(2);
			break;
		case 3:
			type = eventTypeList.get(3);
			break;
		case 4:
			type = eventTypeList.get(4);
			break;
		}
		if (name.isBlank() || venue.isBlank() || date == null || Price.isBlank() || Agemin.isBlank() || Agemax.isBlank()
				|| timestart1.isBlank() || timestart2.isBlank() || timeend1.isBlank() || timeend2.isBlank()
				|| Slot.isBlank()) {
			error = "Fill in all the details!";
		}
		if (!isNumeric(Price) && !(Price.isBlank()))
			error += " Price need to be numeric!";
		if ((!isNumeric(Agemin) || !isNumeric(Agemax)) && (!Agemin.isBlank() && !Agemax.isBlank()))
			error += " Age need to be numeric!";
		if ((!isNumeric(Slot) || !isNumeric(Slot)) && !Slot.isBlank())
			error += " Slots need to be numeric!";
		if ((!isNumeric(timestart1) || !isNumeric(timestart2) || !isNumeric(timeend1) || !isNumeric(timeend1))
				&& (!timestart1.isBlank() && !timestart2.isBlank() && !timeend1.isBlank() && !timeend2.isBlank()))
			error += " Time need to be numeric!";

		if (error == "") {
			float price = Float.parseFloat(Price);
			int agemin = Integer.parseInt(Agemin);
			int agemax = Integer.parseInt(Agemax);
			int slot = Integer.parseInt(Slot);
			String timestart = timestart1 + ":" + timestart2;
			String timeend = timeend1 + ":" + timeend2;
			if (dbconnectionEvent.UpdateEventQuery(name, type, venue, date, timestart, timeend, price, agemin, agemax,
					slot, user.getUsername(),orginalevent.getId(),orginalevent.getName(), conn)) {
				dbconnectionRegisteredEvent.UpdateEventinfoQuery(orginalevent.getId(),name,registeredEvent_conn );
				lblError.setText("");
				promptBox("Event updated", "by Chee Wei Liang(P2043818)", "Success");
				ViewEventView viewEventWindow = new ViewEventView();
				Stage ViewEventStage = new Stage();
				viewEventWindow.start(ViewEventStage);

				Stage window = (Stage) btnBack.getScene().getWindow();
				window.close();
			} else {
				promptBox("Event failed to update", "by Chee Wei Liang(P2043818)", "Failed");
			}
		} else {
			lblError.setText(error);
		}
	}

	public static void promptBox(String msg, String title, String header) {
		Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle(title);
		alert.setHeaderText(header);
		alert.setContentText(msg);
		alert.showAndWait();
	}

	public static boolean isNumeric(String str) {
		if (str == null) {
			return false;
		}
		try {
			double d = Double.parseDouble(str);
		} catch (NumberFormatException nfe) {
			return false;
		}
		return true;
	}

	void setUserInfo(LoginInfo user) {
		this.user = user;
		labelUsernameType.setText(user.getUsername() + " (" + user.getType() + ")");

	}

	void setEventInfo(Event event) {
		this.orginalevent = event;
		txtName.setText(event.getName());
		txtVenue.setText(event.getVenue());
		txtSlot.setText(Integer.toString(event.getSlot()));
		txtAgeMin.setText(Integer.toString(event.getAgemin()));
		txtAgeMax.setText(Integer.toString(event.getAgemax()));
		txtPrice.setText(Float.toString(event.getPrice()));
		
		System.out.println(event.getType());
		
		combobxType.setItems((ObservableList) eventTypeList);
		if(event.getType()=="Conference") { 
			combobxType.getSelectionModel().select(0);
		}else if(event.getType()=="Workshop") {
			combobxType.getSelectionModel().select(1);
		}else if(event.getType()=="Trade show") { 
			combobxType.getSelectionModel().select(2);
		}else if(event.getType().equals("Event Expo")) { 
			combobxType.getSelectionModel().select(3);
		}else 
			combobxType.getSelectionModel().select(4);
		
		txtTimeStart1.setText(event.getTimestart().substring(0, 2));
		txtTimeStart2.setText(event.getTimestart().substring(3, 5));
		txtTimeEnd1.setText(event.getTimeend().substring(0, 2));
		txtTimeEnd2.setText(event.getTimeend().substring(3, 5));
		datepicker.setValue(event.getDate().toLocalDate());

		
	



	
		
		
	}

}
