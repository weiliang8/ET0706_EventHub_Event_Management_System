package application;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Time;
import java.time.LocalDate;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class DBConnectionEvent {
	Connection conn = null;
	PreparedStatement preparedStatement = null;
	ResultSet resultSet = null;
    ObservableList<Event>EventList = FXCollections.observableArrayList();
    
	static DBConnectionRegisteredEvent dbconnectionRegisteredEvent = new DBConnectionRegisteredEvent();
	Connection registeredEvent_conn = null;



		
	public static Connection connectdb() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/eventhub", "<REPLACE_USERNAME>", "<REPLACE_PASSWORD>");
			return conn;
		} catch (Exception e) {
			System.out.println("error");
			return null;
		}
	}

	public boolean InsertEventQuery(String name,String type, String venue, LocalDate date, String timestart,String timeend, float price, int agemin,int agemax,int slot,String organizer,int organizerid,Connection conn) {
		this.conn = conn;
		
		String sql = "INSERT INTO events (name,type,venue,date,timestart,timeend,price,agemin,agemax,slot,organizer,organizerid) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
		try {
			preparedStatement = conn.prepareStatement(sql);
			preparedStatement.setString(1, name);
			preparedStatement.setString(2, type);
			preparedStatement.setString(3, venue);
			preparedStatement.setDate(4, Date.valueOf(date));
			preparedStatement.setString(5, timestart);
			preparedStatement.setString(6, timeend);
			preparedStatement.setFloat(7, price);
			preparedStatement.setInt(8, agemin);
			preparedStatement.setInt(9, agemax);
			preparedStatement.setInt(10, slot);
			preparedStatement.setString(11, organizer);
			preparedStatement.setInt(12, organizerid);
			preparedStatement.executeUpdate();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	
	public boolean UpdateEventQuery(String name,String type, String venue, LocalDate date, String timestart,String timeend, float price, int agemin,int agemax,int slot,String organizer,int eventid,String eventname,Connection conn) {
		this.conn = conn;
		
		String sql = "UPDATE events SET name = ?,type = ?,venue = ?,date = ?,timestart = ?,timeend = ?,price = ?,agemin = ?,agemax = ?,slot = ?,organizer = ? WHERE id LIKE ? AND name LIKE ?";
		try {
			preparedStatement = conn.prepareStatement(sql);
			preparedStatement.setString(1, name);
			preparedStatement.setString(2, type);
			preparedStatement.setString(3, venue);
			preparedStatement.setDate(4, Date.valueOf(date));
			preparedStatement.setString(5, timestart);
			preparedStatement.setString(6, timeend);
			preparedStatement.setFloat(7, price);
			preparedStatement.setInt(8, agemin);
			preparedStatement.setInt(9, agemax);
			preparedStatement.setInt(10, slot);
			preparedStatement.setString(11, organizer);
			preparedStatement.setInt(12, eventid);
			preparedStatement.setString(13, eventname);
			preparedStatement.executeUpdate();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	
	public boolean UpdateOrganizernameQuery(int org_id,String newname, Connection conn) {
		this.conn = conn;
		
		String sql = "UPDATE events SET organizer = ? WHERE organizerid LIKE ?";
		try {
			preparedStatement = conn.prepareStatement(sql);
			preparedStatement.setString(1, newname);
			preparedStatement.setInt(2, org_id);
	
			preparedStatement.executeUpdate();

			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	
	public ObservableList<Event> GetAllEventBasedOrganizer(String username,Connection conn) {
		
		String sql = "SELECT id , name, type, venue, date, timestart, timeend, price, agemin, agemax, slot, organizer, slottaken FROM events WHERE organizer LIKE ?";
		try {
			//Statement = conn.createStatement();
			preparedStatement = conn.prepareStatement(sql);
			preparedStatement.setString(1, username);
			resultSet = preparedStatement.executeQuery();
			EventList.clear();
			
			while(resultSet.next()) {
				int id =resultSet.getInt("id");
				String name = resultSet.getString("name");
				String type = resultSet.getString("type");
				String venue= resultSet.getString("venue");
				Date date= resultSet.getDate("date");
				String timestart=resultSet.getString("timestart");
				String timeend=resultSet.getString("timeend");
				float price=resultSet.getFloat("price");
				int agemin=resultSet.getInt("agemin");
				int agemax=resultSet.getInt("agemax");
				int slot=resultSet.getInt("slot");
				String organizer=resultSet.getString("organizer");
				int slottaken=resultSet.getInt("slottaken");
				
				//populate the list
				EventList.add(new Event(id,name,type,venue,date,timestart,timeend,price,agemin,agemax,slot,organizer,slottaken));
			}
			return EventList;


		}catch (Exception e) {
			e.printStackTrace();
		}
		return null;
		
	}
	
public ObservableList<Event> GetAllEventBasedUserAge(int age,Connection conn) {
		
		//String sql = "SELECT id , name, type, venue, date, timestart, timeend, price, agemin, agemax, slot, organizer, slottaken FROM events WHERE organizer LIKE ?";
		String sql = "SELECT id , name, type, venue, date, timestart, timeend, price, agemin, agemax, slot, organizer, slottaken FROM events WHERE agemin <= ? AND agemax >= ? AND slot > slottaken";

		

		try {
			//Statement = conn.createStatement();
			preparedStatement = conn.prepareStatement(sql);
			preparedStatement.setInt(1, age);
			preparedStatement.setInt(2, age);
			resultSet = preparedStatement.executeQuery();
			EventList.clear();
			
			while(resultSet.next()) {
				int id =resultSet.getInt("id");
				String name = resultSet.getString("name");
				String type = resultSet.getString("type");
				String venue= resultSet.getString("venue");
				Date date= resultSet.getDate("date");
				String timestart=resultSet.getString("timestart");
				String timeend=resultSet.getString("timeend");
				float price=resultSet.getFloat("price");
				int agemin=resultSet.getInt("agemin");
				int agemax=resultSet.getInt("agemax");
				int slot=resultSet.getInt("slot");
				String organizer=resultSet.getString("organizer");
				int slottaken=resultSet.getInt("slottaken");
				
				//populate the list
				EventList.add(new Event(id,name,type,venue,date,timestart,timeend,price,agemin,agemax,slot,organizer,slottaken));
			}
			return EventList;


		}catch (Exception e) {
			e.printStackTrace();
		}
		return null;
		
	}

public ObservableList<Event> GetAllEventBasedUserAge(int userid,String username,int age,Connection conn) {
	    registeredEvent_conn = 	 dbconnectionRegisteredEvent.connectdb();


		//String sql = "SELECT id , name, type, venue, date, timestart, timeend, price, agemin, agemax, slot, organizer, slottaken FROM events WHERE organizer LIKE ?";
		String sql = "SELECT id , name, type, venue, date, timestart, timeend, price, agemin, agemax, slot, organizer, slottaken FROM events WHERE agemin <= ? AND agemax >= ? AND slot > slottaken AND date > CURDATE()";

		

		try {
			//Statement = conn.createStatement();
			preparedStatement = conn.prepareStatement(sql);
			preparedStatement.setInt(1, age);
			preparedStatement.setInt(2, age);
			resultSet = preparedStatement.executeQuery();
			EventList.clear();
			
			while(resultSet.next()) {
				int id =resultSet.getInt("id");
				String name = resultSet.getString("name");
				String type = resultSet.getString("type");
				String venue= resultSet.getString("venue");
				Date date= resultSet.getDate("date");
				String timestart=resultSet.getString("timestart");
				String timeend=resultSet.getString("timeend");
				float price=resultSet.getFloat("price");
				int agemin=resultSet.getInt("agemin");
				int agemax=resultSet.getInt("agemax");
				int slot=resultSet.getInt("slot");
				String organizer=resultSet.getString("organizer");
				int slottaken=resultSet.getInt("slottaken");
				
				//populate the list
				if(!dbconnectionRegisteredEvent.CheckEventRegistered(userid, username, id, name, registeredEvent_conn))
				EventList.add(new Event(id,name,type,venue,date,timestart,timeend,price,agemin,agemax,slot,organizer,slottaken));
			}
			return EventList;


		}catch (Exception e) {
			e.printStackTrace();
		}
		return null;
		
	}


	
	public void DeleteEventQuery(int id,String name,Connection conn) {
		String sql = "DELETE FROM events WHERE id LIKE ? AND name LIKE ?";
		try {
			preparedStatement = conn.prepareStatement(sql);
			preparedStatement.setInt(1, id);
			preparedStatement.setString(2, name);
			preparedStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void IncEventQuery(int id,Connection conn) {
		String sql = "UPDATE events SET slottaken = slottaken + 1 WHERE id=?";
		
		try {
			preparedStatement = conn.prepareStatement(sql);
			preparedStatement.setInt(1, id);
			preparedStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void DecEventQuery(String name,Connection conn) {
		String sql = "UPDATE events SET slottaken = slottaken - 1 WHERE name=?";
		
		try {
			preparedStatement = conn.prepareStatement(sql);
			preparedStatement.setString(1, name);
			preparedStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public ObservableList<Event> GetDetailsRegisteredEvent(ObservableList<EventRegistered> eventlist,Connection conn) {
		EventList.clear();
		eventlist.forEach((event) -> { 
			 String eventname=event.getEventname();
			 int eventid = event.getEventid();
//			System.out.println(eventname);
//			System.out.println(eventid);
			
			String sql = "SELECT * FROM events WHERE id LIKE ? AND name LIKE ?";
			try {
				//Statement = conn.createStatement();
				preparedStatement = conn.prepareStatement(sql);
				preparedStatement.setInt(1, eventid);
				preparedStatement.setString(2, eventname);

				resultSet = preparedStatement.executeQuery();
				
				while(resultSet.next()) {
					int id =resultSet.getInt("id");
					String name = resultSet.getString("name");
					String type = resultSet.getString("type");
					String venue= resultSet.getString("venue");
					Date date= resultSet.getDate("date");
					String timestart=resultSet.getString("timestart");
					String timeend=resultSet.getString("timeend");
					float price=resultSet.getFloat("price");
					int slot=resultSet.getInt("slot");
					String organizer=resultSet.getString("organizer");
					int slottaken=resultSet.getInt("slottaken");

					EventList.add(new Event(id,name,type,venue,date,timestart,timeend,price,slot,organizer,slottaken));
				}


			}catch (Exception e) {
				e.printStackTrace();
			}
			
		});
		
		return EventList;
		
	}
	
	public ObservableList<Event> GetDetailsRegisteredEventBasedDay(ObservableList<EventRegistered> eventlist,Connection conn) {
		EventList.clear();
		eventlist.forEach((event) -> { 
			 String eventname=event.getEventname();
			 int eventid = event.getEventid();
//			System.out.println(eventname);
//			System.out.println(eventid);
			
			String sql = "SELECT * FROM events WHERE id LIKE ? AND name LIKE ? AND date BETWEEN CURDATE() AND DATE_ADD(CURDATE(), INTERVAL 5 DAY)";
			try {
				//Statement = conn.createStatement();
				preparedStatement = conn.prepareStatement(sql);
				preparedStatement.setInt(1, eventid);
				preparedStatement.setString(2, eventname);

				resultSet = preparedStatement.executeQuery();
				
				while(resultSet.next()) {
					int id =resultSet.getInt("id");
					String name = resultSet.getString("name");
					String type = resultSet.getString("type");
					String venue= resultSet.getString("venue");
					Date date= resultSet.getDate("date");
					String timestart=resultSet.getString("timestart");
					String timeend=resultSet.getString("timeend");
					float price=resultSet.getFloat("price");
					int slot=resultSet.getInt("slot");
					String organizer=resultSet.getString("organizer");
					int slottaken=resultSet.getInt("slottaken");

					EventList.add(new Event(id,name,type,venue,date,timestart,timeend,price,slot,organizer,slottaken));
				}


			}catch (Exception e) {
				e.printStackTrace();
			}
			
		});
		
		return EventList;
		
	}
	}
	
	

