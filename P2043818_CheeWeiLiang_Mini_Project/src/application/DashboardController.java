package application;

import java.net.URL;
import java.sql.Connection;
import java.util.ResourceBundle;
import java.util.Timer;
import java.util.TimerTask;

import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class DashboardController   implements Initializable  {


	@FXML
	private Button btnLogout;

	@FXML
	private Button btnEvent;

	@FXML
	private Text labelUsernameType;

	static LoginInfo user=null;

	@FXML
	private Button btnInfo;
	
    @FXML
    private TextArea labelUpcomingEvent;

	Connection conn = null;
	DBConnection dbconnection = new DBConnection();
	Timer timeloop = null;
	ObservableList<EventRegistered> eventregisteredlist=null;
	ObservableList<Event> eventlist=null;

	
	Connection registeredEvent_conn = null;
	 DBConnectionRegisteredEvent dbconnectionRegisteredEvent = new DBConnectionRegisteredEvent();
	 int index = 0;

	 Connection Eventconn = null;
	 DBConnectionEvent dbconnectionEvent = new DBConnectionEvent();

	@FXML
	void onInfoClicked(ActionEvent event) {
		timeloop.cancel();

		Stage UpdateInfoStage = new Stage();

		if (user.getType().equals("user")) {
			UpdateUserView UpdateUserWindow = new UpdateUserView();
			UpdateUserWindow.start(UpdateInfoStage);
		} else if (user.getType().equals("organizer")) {
			UpdateOrganizerView UpdateOrganizerView = new UpdateOrganizerView();
			UpdateOrganizerView.start(UpdateInfoStage);
		}
		Stage window = (Stage) btnInfo.getScene().getWindow();
		window.close();
	}

	@FXML
	void onLogoutClicked(ActionEvent event) {
		user=null;
		Stage window = (Stage) btnLogout.getScene().getWindow();
		timeloop.cancel();
		window.close();
	}

	@FXML
	void onEventClicked(ActionEvent event) {
		timeloop.cancel();
		Stage EventStage = new Stage();

		if (user.getType().equals("user")) {
			ViewEventUserView viewEventWindow = new ViewEventUserView();
			viewEventWindow.start(EventStage);
		} else if (user.getType().equals("organizer")) {
			ViewEventView viewEventWindow = new ViewEventView();
			viewEventWindow.start(EventStage);
		}
		
		Stage window = (Stage) btnEvent.getScene().getWindow();
		window.close();
	}

	static LoginInfo getUserInfo() {
		return user;
	}

	void setNameTypelabel(LoginInfo loginInfo) {
		if(loginInfo instanceof User)user =loginInfo;
		else if (loginInfo instanceof Organizer)user =  loginInfo;
		if (loginInfo.getType().equals("user") ) {
			btnEvent.setText("View Event");
		}if (loginInfo.getType().equals("organizer") ) {
			btnEvent.setText("Manage Event");
		}

		labelUsernameType.setText(loginInfo.getUsername() + " (" + loginInfo.getType() + ")");
	}


	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		conn = DBConnection.connectdb();
		registeredEvent_conn = DBConnectionRegisteredEvent.connectdb();
		Eventconn= DBConnectionEvent.connectdb();



		if (user != null) {
			user=dbconnection.Reloaduserobj(user.getId(), user.getType(), conn);
			setNameTypelabel(user);
			if(user.getType().equals("user"))timeloop = startTimer(0,1000);
		}
		timeloop = startTimer(0,1000);
	}

	Timer startTimer(final int value, final long time) {
		if(!(timeloop==null))return timeloop;//ensure singleton
		
		 Timer timer = null;
		   if(timeloop==null) {
			  timer = new Timer("Timer" + value);
			  timer.schedule( new TimerTask() {
		            public void run() {
		                if(!(user==null)) {
		                	if(user.getType().equals("user")) {
		                		labelUpcomingEvent.setVisible(true);
		                		eventregisteredlist = dbconnectionRegisteredEvent.GetAllRegisteredEvent(user.getId(), registeredEvent_conn);
		                		//eventlist = dbconnectionEvent.GetDetailsRegisteredEvent(eventregisteredlist, Eventconn);
		                		eventlist = dbconnectionEvent.GetDetailsRegisteredEventBasedDay(eventregisteredlist, Eventconn);

		                		if(eventlist.size()>0) {
		                		  if (index < eventlist.size()) {
		                			  labelUpcomingEvent.setText("Your upcoming Event:\n"+ (index+1)+". "+
		                		        		eventlist.get(index).getName()+ "\non "+eventlist.get(index).getDate()+ " "+
		                		        		eventlist.get(index).getTimestart()+ " - "+eventlist.get(index).getTimeend()+  " at "+
		                		        		eventlist.get(index).getVenue());
		                		    
		                		        index++;
		                		    } else {
		                		       index=0;
		                		    }
		                		}else {
		                			
		                			labelUpcomingEvent.setText("Your upcoming Event:\n"+"No event registered!");
		                		}
		                		}
		                	else {//if organizer log in
		                		timeloop.cancel();
		                		labelUpcomingEvent.setVisible(false);

		                	}
		                }
		            }
		         }, 0, time); // Every second
		   }
		   
		   return timer;
		}
}
