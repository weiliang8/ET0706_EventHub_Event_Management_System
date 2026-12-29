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

public class DBConnectionRegisteredEvent {
	Connection conn = null;
	PreparedStatement preparedStatement = null;
	ResultSet resultSet = null;
	ObservableList<Event> EventList = FXCollections.observableArrayList();
	ObservableList<EventRegistered> EventRegisteredList = FXCollections.observableArrayList();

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

	public boolean InsertRegisterEventQuery(int eventid, String eventname, int userid, String username,
			String useremail, Connection conn) {
		this.conn = conn;

		String sql = "INSERT INTO registeredevents (eventid,eventname,userid,username,useremail) VALUES (?,?,?,?,?)";
		try {
			preparedStatement = conn.prepareStatement(sql);
			preparedStatement.setInt(1, eventid);
			preparedStatement.setString(2, eventname);
			preparedStatement.setInt(3, userid);
			preparedStatement.setString(4, username);
			preparedStatement.setString(5, useremail);
			preparedStatement.executeUpdate();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public void DeleteEventQuery(int id, String name, Connection conn) {
//		String sql = "DELETE FROM events WHERE id LIKE ? AND name LIKE ?";
//		try {
//			preparedStatement = conn.prepareStatement(sql);
//			preparedStatement.setInt(1, id);
//			preparedStatement.setString(2, name);
//			preparedStatement.executeUpdate();
//		} catch (SQLException e) {
//			e.printStackTrace();
//		}
	}

	public ObservableList<EventRegistered> GetAllRegisteredEvent(int userid, Connection conn) {

		String sql = "SELECT * FROM registeredevents WHERE userid LIKE ?";
		try {
			// Statement = conn.createStatement();
			preparedStatement = conn.prepareStatement(sql);
			preparedStatement.setInt(1, userid);
			resultSet = preparedStatement.executeQuery();
			EventRegisteredList.clear();

			while (resultSet.next()) {
				int id = resultSet.getInt("id");
				int eventid = resultSet.getInt("eventid");
				String eventname = resultSet.getString("eventname");
				String username = resultSet.getString("username");
				// populate the list
				EventRegisteredList.add(new EventRegistered(id, eventid, eventname, userid, username));
			}
			return EventRegisteredList;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;

	}
	
	
	
	public ObservableList<EventRegistered> GetallUserEvent(int userid, Connection conn) {

		String sql = "SELECT * FROM registeredevents WHERE userid LIKE ?";
		try {
			// Statement = conn.createStatement();
			preparedStatement = conn.prepareStatement(sql);
			preparedStatement.setInt(1, userid);

			resultSet = preparedStatement.executeQuery();
			EventRegisteredList.clear();

			while (resultSet.next()) {
				int id = resultSet.getInt("id");
				int eventid = resultSet.getInt("eventid");
				String eventname = resultSet.getString("eventname");
				// populate the list
				EventRegisteredList.add(new EventRegistered(id,eventid,eventname));
			}
			return EventRegisteredList;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;

	}
	
	public ObservableList<EventRegistered> GetAllAttendee(int eventid,String eventname, Connection conn) {

		String sql = "SELECT * FROM registeredevents WHERE eventid LIKE ? AND eventname LIKE ?";
		try {
			// Statement = conn.createStatement();
			preparedStatement = conn.prepareStatement(sql);
			preparedStatement.setInt(1, eventid);
			preparedStatement.setString(2, eventname);

			resultSet = preparedStatement.executeQuery();
			EventRegisteredList.clear();

			while (resultSet.next()) {
				int id = resultSet.getInt("id");
				String username = resultSet.getString("username");
				String useremail = resultSet.getString("useremail");
				// populate the list
				EventRegisteredList.add(new EventRegistered(id,username,useremail));
			}
			return EventRegisteredList;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;

	}

	public boolean CheckEventRegistered(int userid, String username, int eventid,String eventname, Connection conn) {
		ObservableList<Event> filtered_list = null;
		
		String sql = "SELECT * FROM registeredevents WHERE userid LIKE ? AND  username LIKE ? AND eventid LIKE ? AND eventname LIKE ?";
		try {
			// Statement = conn.createStatement();
			preparedStatement = conn.prepareStatement(sql);
			preparedStatement.setInt(1, userid);
			preparedStatement.setString(2, username);
			preparedStatement.setInt(3, eventid);
			preparedStatement.setString(4, eventname);
			resultSet = preparedStatement.executeQuery();

			if (resultSet.next()) {
				return true;
			}else {
				return false;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		
		return false;

	}

	public void DeleteRegisteredEventQuery(String username, String eventname, Connection conn) {
		String sql = "DELETE FROM registeredevents WHERE username LIKE ? AND eventname LIKE ?";
		try {
			preparedStatement = conn.prepareStatement(sql);
			preparedStatement.setString(1, username);
			preparedStatement.setString(2, eventname);

			preparedStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void DeleteAttendeeEventQuery(int id, Connection conn) {
		String sql = "DELETE FROM registeredevents WHERE id LIKE ? ";
		try {
			preparedStatement = conn.prepareStatement(sql);
			preparedStatement.setInt(1, id);

			preparedStatement.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void UpdateUserinfoQuery(int user_id,String newname,String newemail, Connection conn) {
		this.conn = conn;
		
		String sql = "UPDATE registeredevents SET username = ?, useremail = ? WHERE userid LIKE ?";
		try {
			preparedStatement = conn.prepareStatement(sql);
			preparedStatement.setString(1, newname);
			preparedStatement.setString(2, newemail);
			preparedStatement.setInt(3, user_id);
	
			preparedStatement.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return ;
	}
	
	public void UpdateEventinfoQuery(int eventid,String newname, Connection conn) {
		this.conn = conn;
		
		String sql = "UPDATE registeredevents SET eventname = ? WHERE eventid LIKE ?";
		try {
			preparedStatement = conn.prepareStatement(sql);
			preparedStatement.setString(1, newname);
			preparedStatement.setInt(2, eventid);
	
			preparedStatement.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return ;
	}
}
