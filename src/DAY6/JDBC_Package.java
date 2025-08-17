package DAY6;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDBC_Package {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Steps to connect JDBC
		// 1. load the drivers class
		String Driver="com.mysql.cj.jdbc.Driver"; // for creating dynamic class
		String url="jdbc:mysql://localhost:3306/java11";
		String user="root";
		String pas="Arshad@2003";
		//2 establish connection object
		
		
		
		try {
			Class.forName(Driver);
			Connection con = DriverManager.getConnection(url,user,pas);
			System.out.println("Driver loaded successfully");
			// create statement object.
			
			Statement stmt=con.createStatement();
			System.out.println("Connnection established successfully");
			
			// Step 4: Execute SQL to create table
            String sql = "CREATE TABLE IF NOT EXISTS employee (" +
                    "id INT," +
                    "name VARCHAR(100)," +
                    "company VARCHAR(50)" +
                    ")";
            System.out.println("Table 'employee' created successfully \n");
            //INSERT QUERY in the table
//            String sql1="Insert into employee values(1,'Shadab','Google')";
//            stmt.executeUpdate(sql1);
            
            
            // READ query for the table.
//            String selectSQL = "SELECT * FROM employee";
//            ResultSet rs = stmt.executeQuery(selectSQL);
//            System.out.println("Employee records:");
//            while (rs.next()) {
//                int id = rs.getInt("id");
//                String name = rs.getString("name");
//                String company = rs.getString("company");
//                System.out.println(id + " | " + name + " | " + company);
//            }
//            rs.close();
//           
            // ALTER Coloumn in the TABLE.
//            String sql1 = "ALTER TABLE employee CHANGE COLUMN salary company VARCHAR(50)";
//           
            // UPDATE QUERY
//            String updateSQL = "UPDATE employee SET name = 'Jane Smith', company = 'Globex Inc' WHERE id = 1";
//            int rowsUpdated = stmt.executeUpdate(updateSQL);
//            System.out.println("Rows updated: " + rowsUpdated);
//            stmt.executeUpdate(sql);
//            
         // DELETE: Delete employee by id
//            String deleteSQL = "DELETE FROM employee WHERE id = 1";
//            int rowsDeleted = stmt.executeUpdate(deleteSQL);
//            System.out.println("Rows deleted: " + rowsDeleted);


            

			
			// 4 execute the query
			
//			stmt.execute(sql1);
			
			// 5 close the connection object.
			con.close();
			
			System.out.println("Done");
		}
		catch(Exception e) {
			e.printStackTrace();
		}

	}

}
