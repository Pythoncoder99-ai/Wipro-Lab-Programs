package DAY6;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class PreparedStmt {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		String driver="com.mysql.cj.jdbc.Driver";
		String url="jdbc:mysql://localhost:3306/java11";
		String user="root";
		String pass="Arshad@2003";
		
		Class.forName(driver);
		System.out.println("Driver loaded Successfully");
		Connection con=DriverManager.getConnection(url,user,pass);
		Statement stmt=con.createStatement();
		System.out.println("Connection Successfully Established.");
		
		String sql="insert into employee values(?,?,?)";
		PreparedStatement pst=con.prepareStatement(sql);
		pst.setInt(1, 11);
		pst.setString(2, "Jadeja");
		pst.setString(3, "lenovo");
		
		pst.execute();
		
		System.out.println("Done");
	}

}
