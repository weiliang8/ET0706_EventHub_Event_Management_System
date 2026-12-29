package application;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DBConnection {
	Connection conn = null;
	PreparedStatement preparedStatement = null;
	ResultSet resultSet = null;
		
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

	public LoginInfo LoginQuery(String username,String password,Connection conn) {
		LoginInfo user;
		this.conn = conn;
		String sql = "SELECT * FROM users WHERE username = ? and password = ?";
		try {
			preparedStatement = conn.prepareStatement(sql);
			preparedStatement.setString(1, username);
			preparedStatement.setString(2, password);
			resultSet = preparedStatement.executeQuery();

			if (!resultSet.next()) {
				return null;
			} else {
				user = getUserObj(resultSet);
				return user;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	private LoginInfo getUserObj(ResultSet rs) throws SQLException {
		Organizer organizer;
		User user;
		//System.out.println("db : "+rs.getString("username"));
		if (rs.getString("type").equals("organizer")) {
			organizer = new Organizer(rs.getInt("id"),rs.getString("username"),rs.getString("password"),rs.getString("email"),rs.getString("type"));
			return organizer;
		}else if (rs.getString("type").equals("user")) {
			user = new User(rs.getInt("id"),rs.getString("username"),rs.getString("password"),rs.getString("email"),rs.getString("residentialarea"),rs.getInt("age"),rs.getString("type"));
			return user;
		}
		return null;
		
	}
	
	
	public boolean InsertUserQuery(String username,String password, String email, String residentialarea, int age,Connection conn) {
		this.conn = conn;
		
		String sql = "INSERT INTO users (username,password,email,residentialarea,age,type) VALUES (?,?,?,?,?,?)";
		try {
			preparedStatement = conn.prepareStatement(sql);
			preparedStatement.setString(1, username);
			preparedStatement.setString(2, password);
			preparedStatement.setString(3, email);
			preparedStatement.setString(4, residentialarea);
			preparedStatement.setInt(5, age);
			preparedStatement.setString(6, "user");
			preparedStatement.executeUpdate();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	
	public boolean UpdateOrganizerQuery(String username,String password, String email,int orgid,String orgname, Connection conn) {
		this.conn = conn;
		
		String sql = "UPDATE users SET username = ?, password = ?,email = ? WHERE id LIKE ? AND username LIKE ?";
		try {
			preparedStatement = conn.prepareStatement(sql);
			preparedStatement.setString(1, username);
			preparedStatement.setString(2, password);
			preparedStatement.setString(3, email);
			preparedStatement.setInt(4, orgid);
			preparedStatement.setString(5, orgname);
			preparedStatement.executeUpdate();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	
	public boolean UpdateUserQuery(String username,String password, String email, String residentialarea, int age,int orgid,String orgname, Connection conn) {
		this.conn = conn;
		System.out.println(age);
		String sql = "UPDATE users SET username = ?, password = ?,email = ?,residentialarea = ?,age = ? WHERE id LIKE ? AND username LIKE ?";
		try {
			preparedStatement = conn.prepareStatement(sql);
			preparedStatement.setString(1, username);
			preparedStatement.setString(2, password);
			preparedStatement.setString(3, email);
			preparedStatement.setString(4, residentialarea);
			preparedStatement.setInt(5, age);
			preparedStatement.setInt(6, orgid);
			preparedStatement.setString(7, orgname);
			preparedStatement.executeUpdate();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	
	public boolean InsertOrganizerQuery(String username,String password, String email, Connection conn) {
		this.conn = conn;
		
		String sql = "INSERT INTO users (username,password,email,type) VALUES (?,?,?,?)";
		try {
			preparedStatement = conn.prepareStatement(sql);
			preparedStatement.setString(1, username);
			preparedStatement.setString(2, password);
			preparedStatement.setString(3, email);
			preparedStatement.setString(4, "organizer");
			preparedStatement.executeUpdate();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	
	public LoginInfo Reloaduserobj(int id,String usertype,Connection conn) {
		LoginInfo user;
		this.conn = conn;
		String sql = "SELECT * FROM users WHERE id = ? and type = ?";
		try {
			preparedStatement = conn.prepareStatement(sql);
			preparedStatement.setInt(1, id);
			preparedStatement.setString(2, usertype);

			resultSet = preparedStatement.executeQuery();

			if (!resultSet.next()) {
				return null;
			} else {
				user = getUserObj(resultSet);
				return user;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
}
