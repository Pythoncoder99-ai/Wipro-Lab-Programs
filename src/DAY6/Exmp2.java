package DAY6;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import com.mysql.cj.jdbc.result.ResultSetMetaData;

public class Exmp2 {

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
		
//		String sql1="insert into employee values(5,'Shadab','Infogain')";
//		String sql3="insert into employee values(7,'Arshad','Infogain')";
//		String sql4="insert into employee values(8,'Shadab','Infogain')";
//		String sql5="insert into employee values(10,'Shadab','Infogain')";
//		String sql2="update employee set name='Arshad',company='Tennr', where id=5";
//		stmt.addBatch(sql2);
//		stmt.addBatch(sql3);
//		stmt.addBatch(sql4);
//		stmt.addBatch(sql5);
//		stmt.executeBatch();
		String sql="select * from employee";
		ResultSet rs=stmt.executeQuery(sql);
		while(rs.next()) {
			System.out.println(rs.getInt(1)+" "+rs.getString(2)+rs.getString(3));
		}
//		
		ResultSetMetaData rsd= (ResultSetMetaData) rs.getMetaData();
		System.out.println(rsd.getColumnCount());
		System.out.println(rsd.getTableName(1));
		System.out.println(rsd.getColumnClassName(1)+rsd.getColumnClassName(1));
		System.out.println("Done");

	}

}
