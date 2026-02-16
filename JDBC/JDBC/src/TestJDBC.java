import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class TestJDBC {
	
	public static void main(String[] agrgs) {
		
		Connection con = null;
		Statement smt = null;
		ResultSet rs = null;
		
		try {
			con = JDBCConnection.getConnection("root","root", "jdbc");
			smt = con.createStatement();
			smt.execute("Create table if not exists employee1("
			+"id int primary key,"
		    +"name varchar(50),"
			+ "salary Float)");
			
			PreparedStatement psmt = con.prepareStatement("insert into Employee1 values(?,?,?)");

			Scanner sc =new Scanner(System.in);
			System.out.println("How many Employee details you want to enter");
			int n = sc.nextInt();
			for(int i=1; i<n ; i++) {
				System.out.println("Enter ID :");
				int id = sc.nextInt();
				System.out.println("Enetr Name :");
				String name = sc.next();
				System.out.println("Enter Salary");
				Float salary = sc.nextFloat();
				
				psmt.setInt(1,id);
				psmt.setString(2,name);
				psmt.setFloat(3, id);
				psmt.execute();
			}
			
			rs = smt.executeQuery("Select *from Employee1");
			while(rs.next()) {
				System.out.println("Id : "+rs.getInt("id"));
				System.out.println("Name :" +rs.getString("name"));
				System.out.println("Salary : " +rs.getFloat("salary"));
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
