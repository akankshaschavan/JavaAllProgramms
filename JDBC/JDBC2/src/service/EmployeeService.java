package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import connection.JDBCConnection;
import model.Employee;

public class EmployeeService {
	
	private Connection con;
	private Statement smt;
	private PreparedStatement insertPsmt,updatePsmt;
	private ResultSet rs;
	
	
		
		public EmployeeService() throws ClassNotFoundException,SQLException {
			con = JDBCConnection.getConnection();
			insertPsmt = con.prepareStatement("insert into Employee values (?,?,?)");
		    updatePsmt = con.prepareStatement("update Employee set name = ?,salary = ? where id = ?");
			smt = con.createStatement();	
			
			smt.execute(""
					+"create table if not exists Employee("
					+"id int primary key,"
					+"name varchar(50),"
					+"salary Float )");
			}
		public void insert(Employee emp) throws SQLException{
			insertPsmt.setInt(1, emp.getId());
			insertPsmt.setString(2, emp.getName());
			insertPsmt.setFloat(3, emp.getSalary());
			insertPsmt.execute();
		}
		public List<Employee> display() throws SQLException{
			rs=smt.executeQuery("Select *from Employee");
			List<Employee> employees = new ArrayList();
			while(rs.next()) {
				employees.add(new Employee(rs.getInt(1),rs.getString(2),rs.getFloat(3)));
				
			}
			return employees;
			
		}
		public Employee search(Integer id) throws SQLException{
			rs = smt.executeQuery("Select *from Employee where id = " +id.intValue());
			Employee temp = null;
			if(rs.next()) {
				temp = new Employee();
				temp.setId(rs.getInt(1));
				temp.setName(rs.getString(2));
				temp.setSalary(rs.getFloat(3));
			}
			return temp;
		}
		public List<Employee> search(String name) throws SQLException{
			
			rs = smt.executeQuery("Select *from Employee where name like'%" + name + "%'");
			List<Employee> employees = new ArrayList<Employee>();
			while(rs.next()) {//first row ,second row
				Employee temp = new Employee();
				temp.setId(rs.getInt(1));
				temp.setName(rs.getString(2));
				temp.setSalary(rs.getFloat(3));
				
				employees.add(temp);
				
			}
			return employees;
		}
		
		public boolean delete(Integer id) throws SQLException{
			Employee result = search(id);
			if(result == null) {
				return false;	
			}
			smt.execute("Delete from Employee where id = " +id.intValue());
			return true;
			
		}
		
		public boolean update(Employee emp) throws SQLException {

		    Employee temp = search(emp.getId());
		    if (temp == null) {
		        return false; // employee not found
		    }

		    updatePsmt.setString(1, emp.getName()); // name
		    updatePsmt.setFloat(2, emp.getSalary()); // salary
		    updatePsmt.setInt(3, emp.getId()); // where id

		    updatePsmt.executeUpdate();
		    return true;
		}

		
}
