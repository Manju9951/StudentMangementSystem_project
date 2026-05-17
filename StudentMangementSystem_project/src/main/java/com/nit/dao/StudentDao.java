package com.nit.dao;

	import java.sql.Connection;
	import java.sql.PreparedStatement;
	import java.sql.ResultSet;
	import java.sql.SQLException;
	import java.util.ArrayList;
	import java.util.List;

	import com.nit.dto.Student;
import com.nit.util.DButil;
	

	public class StudentDao {
		// 1.save student
		public void addStudent(Student s) throws SQLException, ClassNotFoundException {
			String query = "INSERT INTO STUDENT(NAME,EMAIL,BRANCH) VALUES(?,?,?)";
			Connection conn = DButil.getConnection();
			PreparedStatement ps = conn.prepareStatement(query);
			  ps.setString(1, s.getName());
			    ps.setString(2, s.getEmail());
			    ps.setString(3, s.getBranch());
			ps.executeUpdate();
		}

		// 2.updateStudent
		public void updateStudent(Student s) throws ClassNotFoundException, SQLException {
			String query = "UPDATE STUDENT SET NAME=?,EMAIL=?,BRANCH=? WHERE ID=?";
			Connection conn = DButil.getConnection();
			PreparedStatement ps = conn.prepareStatement(query);
			ps.setString(1, s.getName());
		    ps.setString(2, s.getEmail());
		    ps.setString(3, s.getBranch());
		    ps.setInt(4, s.getId());

		    ps.executeUpdate();
		}

		public void deleteStudent(int id) throws ClassNotFoundException, SQLException {
			String query = "DELETE FROM STUDENT WHERE ID=?";
			Connection conn = DButil.getConnection();
			PreparedStatement ps = conn.prepareStatement(query);
			ps.setInt(1, id);
			ps.executeUpdate();
		}

		public List<Student> getAllStudent() throws ClassNotFoundException, SQLException {
			List<Student> list = new ArrayList();
			String query = "SELECT * FROM STUDENT";
			Connection conn = DButil.getConnection();
			PreparedStatement ps = conn.prepareStatement(query);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				Student s = new Student();
				s.setId(rs.getInt(1));
				s.setName(rs.getString(2));
				s.setEmail(rs.getString(3));
				s.setBranch(rs.getString(4));
				list.add(s);
			}
			return list;
		}

		public Student getStudentById(int id) throws ClassNotFoundException, SQLException {
			String query = "SELECT * FROM STUDENT WHERE ID=?";
			Connection conn = DButil.getConnection();
			PreparedStatement ps = conn.prepareStatement(query);
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				Student s = new Student();
				s.setId(rs.getInt(1));
				s.setName(rs.getString(2));
				s.setEmail(rs.getString(3));
				s.setBranch(rs.getString(4));
				return s;
			}
			return null;
		}

	}


