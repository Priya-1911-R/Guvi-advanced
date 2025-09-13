package jdbc;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.mysql.cj.xdevapi.Statement;

public class InsertRecored {
	
	public static void main(String args[]) throws SQLException {
		
		Connection con = null;
		
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jfsd", "root", "dharshini@1911");
			
			PreparedStatement stmt = con.prepareStatement("Insert into employee values (?, ?, ?, ?, ?, ?)");
			stmt.setInt(1, 4);
			stmt.setString(2, "Yogi");
			stmt.setString(3, "yogi@gmail.com");
			stmt.setInt(4, 25000);
			stmt.setString(5, "Tuticorin");
			stmt.setInt(6, 201);
			
			int status = stmt.executeUpdate();
			
			if(status == 1) {
				System.out.println("Record success fully inserted");
			} else {
				System.out.println("Record not inserted");
			}
			
		} catch(Exception e) {
			e.printStackTrace();
		} finally {
			con.close();
		}
		
	}

}