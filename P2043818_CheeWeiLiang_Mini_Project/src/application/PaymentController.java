package application;

import java.net.URL;
import java.sql.Connection;
import java.text.DecimalFormat;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class PaymentController implements Initializable {
	private ObservableList<String> membershiplist = FXCollections.observableArrayList("None", "Student Card",
			"Passion Card", "Safra Card");

	@FXML
	private Button btnBack;

	@FXML
	private Button btnPay;

	@FXML
	private ComboBox<?> comboCardType;

	@FXML
	private TextArea labelSummary;

	@FXML
	private Text labelType;

	@FXML
	private Text labelType1;

	@FXML
	private Text labelType11;

	@FXML
	private Text labelUsernameType;

	@FXML
	private Text labelUsernameType1;

	@FXML
	private TextField txtCVV;

	@FXML
	private Text labelError;

	@FXML
	private TextField txtCardID;

	static User userInfo;
	static Event eventInfo;
	static PaymentDiscount pay;
	DecimalFormat decformat = new DecimalFormat("0.00");
	Connection conn = null;
	Connection registeredEvent_conn = null;
	static String summary;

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
	void onPayclicked(ActionEvent event) {
		String cardid = txtCardID.getText();
		String cvv = txtCVV.getText();
		if (cardid.isBlank() && !cvv.isBlank()) {
			labelError.setText("Fill in Card ID!");
		} else if (!cardid.isBlank() && cvv.isBlank()) {
			labelError.setText("Fill in Card CVV!");
		} else if (cardid.isBlank() && cvv.isBlank()) {
			labelError.setText("Fill in Card ID & CVV!");
		} else {
			if(dbconnectionRegisteredEvent.InsertRegisterEventQuery(eventInfo.getId(), eventInfo.getName(),
					userInfo.getId(), userInfo.getUsername(), userInfo.getEmail(), registeredEvent_conn)) {
				dbconnectionEvent.IncEventQuery(eventInfo.getId(), conn);
				
				promptBox("Event - "+ eventInfo.getName()+" registered successful, an summary PDF will be downloaded and an email will be sent to you","by Chee Wei Liang(P2043818)","Registered");
				Stage EventStage = new Stage();
				ViewEventUserView viewEventWindow = new ViewEventUserView();
				viewEventWindow.start(EventStage);

				EmailCreation email= new EmailCreation();
				SummaryController processSummaryMail = new SummaryController(email);
				processSummaryMail.e.execute(eventInfo, userInfo,summary);
				
				PDFCreation pdf= new PDFCreation();
				SummaryController processSummaryPDF = new SummaryController(pdf);
				processSummaryPDF.e.execute(eventInfo, userInfo,summary);
				Stage window = (Stage) btnPay.getScene().getWindow();
				window.close();
				
				
			}else 
				promptBox("Event - "+ eventInfo.getName()+" registered failed","by Chee Wei Liang(P2043818)","Failed");
		}

	}

	public void setUserInfo(LoginInfo userInfo) {
		PaymentController.userInfo = (User) userInfo;
		labelUsernameType.setText(userInfo.getUsername() + " (" + userInfo.getType() + ")");
	}

	public void setEventInfo(Event eventInfo) {
		PaymentController.eventInfo = eventInfo;

		 summary = "Payment Summary\r\n" + "------------------------------------------\r\n" + "Event name: "
				+ eventInfo.getName() + "\r\n" + "Date: " + eventInfo.getDate() + "\r\n" + "Time: "
				+ eventInfo.getTimestart() + " to " + eventInfo.getTimeend() + "\r\n" + "Venue: " + eventInfo.getVenue()
				+ "\r\n"

				+ "------------------------------------------\r\n" + "Ticket Price: $"
				+ decformat.format(eventInfo.getPrice()) + "\r\n" + "Discount: -$0.00 (0%)\r\n" + "Total: $"
				+ decformat.format(eventInfo.getPrice());
		labelSummary.setText(summary);

	}

	@FXML
	void onCardTypeClick(ActionEvent event) {
		refreshSummary((String) comboCardType.getValue());

	}

	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		conn = DBConnectionEvent.connectdb();
		registeredEvent_conn = DBConnectionRegisteredEvent.connectdb();
		comboCardType.setItems((ObservableList) membershiplist);
		comboCardType.getSelectionModel().select(0);
	}

	public void refreshSummary(String cardtype) {
		pay = new PaymentDiscount();
		String orginalprice = decformat.format(eventInfo.getPrice());
		String discountpercentage = decformat.format(pay.Payable(cardtype).discountpercent());
		String discountprice = decformat.format(pay.Payable(cardtype).discountprice(eventInfo.getPrice()));
		String finalprice = decformat.format(pay.Payable(cardtype).pay(eventInfo.getPrice()));
		 summary = "Payment Summary\r\n" + "------------------------------------------\r\n" + "Event name: "
				+ eventInfo.getName() + "\r\n" + "Date: " + eventInfo.getDate() + "\r\n" + "Time: "
				+ eventInfo.getTimestart() + " to " + eventInfo.getTimeend() + "\r\n" + "Venue: " + eventInfo.getVenue()
				+ "\r\n"

				+ "------------------------------------------\r\n" + "Ticket Price: $" + orginalprice + "\r\n"
				+ "Discount: -$" + discountprice + " (" + discountpercentage + "%)\r\n" + "Total: $" + finalprice;
		labelSummary.setText(summary);

	}
	
	public static void promptBox(String msg, String title, String header) {
		Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle(title);
		alert.setHeaderText(header);
		alert.setContentText(msg);
		alert.showAndWait();
	}

}
