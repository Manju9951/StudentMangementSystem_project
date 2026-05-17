package com.nit.controller;
import java.io.IOException;
import java.sql.SQLException;
import com.nit.dao.StudentDao;
import com.nit.dto.Student;

	import jakarta.servlet.ServletException;
	import jakarta.servlet.annotation.WebServlet;
	import jakarta.servlet.http.HttpServlet;
	import jakarta.servlet.http.HttpServletRequest;
	import jakarta.servlet.http.HttpServletResponse;
	@WebServlet("/add")
	public class AddStudentServlet extends HttpServlet{
		@Override
	protected void  service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
			 //int id = Integer.parseInt(req.getParameter("id"));
			String name=req.getParameter("name");
			String email=req.getParameter("email");
			String branch=req.getParameter("branch");
			
			Student s=new Student();
			s.setName(name);
			s.setEmail(email);
			s.setBranch(branch);
			
			StudentDao dao=new StudentDao();
			
			try {
				dao.addStudent(s);
				resp.sendRedirect("list");
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}



	}


