package DAY6;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Assignment {

    public static void main(String[] args) throws Exception {

        String driver = "com.mysql.cj.jdbc.Driver";
        String url = "jdbc:mysql://localhost:3306/Student_Data";
        String user = "root";
        String pass = "Arshad@2003";

        // Create Table
        String sql = "CREATE TABLE IF NOT EXISTS Student (" +
                     "Std_ID INT," +
                     "Std_name VARCHAR(100)," +
                     "Std_Pass_Yr VARCHAR(50)," +
                     "Std_City VARCHAR(50)" +
                     ")";

        Class.forName(driver);
        System.out.println("Driver loaded Successfully");
        Connection con = DriverManager.getConnection(url, user, pass);
        Statement stmt = con.createStatement();
        System.out.println("Connection Successfully Established.");

        stmt.executeUpdate(sql); // Create table

        // Insert statements (all values in quotes as needed!)
//        String sql1 = "INSERT INTO Student VALUES (1, 'Shadab', '2024', 'Bglr')";
//        String sql3 = "INSERT INTO Student VALUES (2, 'Arshad', '2024', 'Bglr')";
//        String sql4 = "INSERT INTO Student VALUES (3, 'Arif', '2024', 'Hyd')";
//        String sql5 = "INSERT INTO Student VALUES (4, 'Harsh', '2023', 'Delhi')";
//
//        stmt.addBatch(sql1);
//        stmt.addBatch(sql3);
//        stmt.addBatch(sql4);
//        stmt.addBatch(sql5);
//        stmt.executeBatch();

        System.out.println("Records inserted successfully");
        con.close();
        
        String sql5="select * from employee";
		ResultSet rs=stmt.executeQuery(sql);
		while(rs.next()) {
			System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+ rs.getString(4));
		}
    }
}

		//Read
//		String sql2="update employee set name='Arshad',company='Tennr', where id=5";
//		stmt.addBatch(sql2);
//		stmt.addBatch(sql3);
//		stmt.addBatch(sql4);
//		stmt.addBatch(sql5);
//		stmt.executeBatch();
		

//	}
//
//}
