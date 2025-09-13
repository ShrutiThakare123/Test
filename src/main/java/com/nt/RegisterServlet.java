package com.nt;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.nt.dao.DoctorsDao;

public class RegisterServlet extends HttpServlet{
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		//get data from req object
		int id = Integer.parseInt(req.getParameter("t1"));
		String name = req.getParameter("t2");
		String degree = req.getParameter("t3");
		String experience = req.getParameter("t4");
		String speciality = req.getParameter("t5");
		int age = Integer.parseInt(req.getParameter("t6"));
		String availabletime = req.getParameter("t7");

		int fee = Integer.parseInt(req.getParameter("t8"));
		
		DoctorsDao dao = new DoctorsDao();
		dao.register(id, name, degree,experience,speciality,age,availabletime,fee);
		

		
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
				

		pw.write("<!DOCTYPE html>");
		pw.write("<html>");
		pw.write("<head>");
		pw.write("<meta charset='UTF-8'>");
		pw.write("<title>Registration Success</title>");
		pw.write("<style>");
		pw.write("body {");
		pw.write("  font-family: Arial, sans-serif;");
		pw.write("  background-color: #e6ffe6;");
		pw.write("  display: flex;");
		pw.write("  justify-content: center;");
		pw.write("  align-items: center;");
		pw.write("  height: 100vh;");
		pw.write("  margin: 0;");
		pw.write("}");
		pw.write(".success-message {");
		pw.write("  background-color: #d4edda;");
		pw.write("  color: #155724;");
		pw.write("  border: 1px solid #c3e6cb;");
		pw.write("  padding: 20px 30px;");
		pw.write("  border-radius: 10px;");
		pw.write("  box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);");
		pw.write("  font-size: 20px;");
		pw.write("  font-weight: bold;");
		pw.write("  text-align: center;");
		pw.write("}");
		pw.write("</style>");
		pw.write("</head>");
		pw.write("<body>");
		pw.write("<div class='success-message'>Registered Successfully!</div>");
		pw.write("</body>");
		pw.write("</html>");

		pw.close();

		
	}
}






