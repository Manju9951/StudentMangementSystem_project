package com.nit.controller;
 import java.io.IOException;
	import java.sql.SQLException;

	import com.nit.dao.StudentDao;

	import jakarta.servlet.ServletException;
	import jakarta.servlet.annotation.WebServlet;
	import jakarta.servlet.http.HttpServlet;
	import jakarta.servlet.http.HttpServletRequest;
	import jakarta.servlet.http.HttpServletResponse;
	@WebServlet("/delete")
	public class DeleteStudentServlet  extends HttpServlet{
		@Override
		protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException, IOException{
			int id=Integer.parseInt(req.getParameter("id"));
			StudentDao dao=new StudentDao();
			try {
				dao.deleteStudent(id);
				res.sendRedirect("list");
			} catch (ClassNotFoundException | SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

	}
