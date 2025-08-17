package DAY6;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Exmp4 {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		String driver="com.mysql.cj.jdbc.Driver";
		String url="jdbc:mysql://localhost:3306/java11";
		String user="root";
		String pass="Arshad@2003";
		
		Class.forName(driver);
		System.out.println("Driver loaded Successfully");
		Connection con=DriverManager.getConnection(url,user,pass);
		System.out.println("Connection Successfully Established.");
		CallableStatement cst=con.prepareCall("{call empt()}");
		
		System.out.println("\nBelow is the callable query from SQL DB\n");
		
		ResultSet rs=cst.executeQuery();
		
		while(rs.next()) {
			System.out.println(rs.getInt(1)+" "+ rs.getString(2)+" "+rs.getString(3));
		}
				

	}

}
