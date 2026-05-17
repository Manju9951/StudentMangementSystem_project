package com.nit.util;

	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.SQLException;

	public class  DButil {
		
		private final static  String url="jdbc:mysql://localhost:3306/student_db_pb";
		private final  static String user_name="root";
		private  final static  String password="root";
		public   static Connection getConnection() throws ClassNotFoundException, SQLException {
			
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection conn=DriverManager.getConnection(url,user_name,password);
		return conn;
		}
	}


