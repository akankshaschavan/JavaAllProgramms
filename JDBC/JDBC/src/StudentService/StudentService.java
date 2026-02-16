package StudentService;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import Connection.JDBCConnection;
import student.Student;

public class StudentService {
	Connection con = null;
	ResultSet rs = null;
	PreparedStatement psmt = null;
	Statement smt = null;
	
	public StudentService() throws ClassNotFoundException,SQLException{
		
		con = JDBCConnection.getConnection("root","root","student");
		psmt = con.prepareStatement("insert into student values(?,?,?)");
		con.createStatement().execute("" + "Create table if not exists Student(" 
		        + " id int primary key,"
				+ " name varchar(60), "
				+ " marks float )");
		smt = con.createStatement();
	}



	//insert
	public void insert (Student s) throws SQLException {
		psmt.setInt(1, s.getId());
		psmt.setString(2, s.getName());
		psmt.setFloat(3, s.getMarks());
		psmt.execute();
	}
	
	//display
	
	public List<Student> display() throws SQLException{
		smt = con.createStatement();
		rs = smt.executeQuery("select *from student");
		
	List<Student> students = new ArrayList<Student>();
	while(rs.next()) {
		students.add(new Student(rs.getInt(1),rs.getString(2),rs.getFloat(3)));
	}
	return students;
	}
	
	//search by id
	
	public Student search(Integer id) throws SQLException {
		rs = smt.executeQuery("Select *from student where id = "+id.intValue());
		while(rs.next()) {
			if(rs.getInt(1) == id) {
				return new Student(rs.getInt(1),rs.getString(2),rs.getFloat(3));
			}
		}
		return null;
	}
	
	//search by name
	public List<Student> search(String name) throws SQLException{
		rs = smt.executeQuery("Select *from student where name LIKE '%" + name + "%'");
		List<Student> students  = new ArrayList<Student>();
		while(rs.next()) {
			if(rs.getString(2).equalsIgnoreCase(name)) {
				students.add(new Student(rs.getInt(1),rs.getString(2),rs.getFloat(3)));
				
			}
		}
		return students;
	}
	//delete
	public boolean delete (Integer id) throws SQLException{
		if(search(id) == null)
			return false;
		smt.execute("delete from Student where id = " +id.intValue());
		return true;
	}
	
	//update
	public boolean update(Student s) throws SQLException{
		if(search(s.getId()) == null) {
			return false;
	}
	String sql ="Update student set name=?, marks=? where id = ?";
	PreparedStatement psUpdate = con.prepareStatement(sql);
	psUpdate.setString(1, s.getName());
	psUpdate.setFloat(2,s.getMarks());
	psUpdate.setInt(3,s.getId());
	
	psUpdate.executeUpdate();
	return true;
	}


}
