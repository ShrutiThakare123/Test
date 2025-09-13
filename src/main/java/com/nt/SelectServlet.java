package com.nt;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.nt.dao.DoctorsDao;
import com.nt.entity.Doctor;

public class SelectServlet extends HttpServlet {

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		int id = Integer.parseInt(req.getParameter("id"));
		/*try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/doctorr","root","root");
			PreparedStatement ps = con.prepareStatement("select * from doctors_data where id = ?");
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			PrintWriter pw = res.getWriter();
			res.setContentType("text/html");
			if(rs.next()) {
				int i = rs.getInt("id");
				String name = rs.getString("name");
				String degree = rs.getString("degree");
				String experience = rs.getString("experience");
				String speciality = rs.getString("speciality");
				int age= rs.getInt("age");
				String availabletime = rs.getString("availabletime");
				int fee= rs.getInt("fee");
				
				Doctor d = new Doctor(id, name, degree,experience,speciality,age,availabletime,fee);
				req.setAttribute("doctors_data", d);
				
				RequestDispatcher rd = req.getRequestDispatcher("display.jsp");
				rd.forward(req, res);
			}else {
				//No record found
				pw.write("<h3>No record found!!!</h3>");
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}*/
		DoctorsDao dao = new DoctorsDao();
		Doctor d = dao.selectById(id);

		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");

		if (d != null) {
			req.setAttribute("doctors_data", d);
			RequestDispatcher rd = req.getRequestDispatcher("display.jsp");
			rd.forward(req, res);
		} else {
			pw.write("<h3>No record found!!!</h3>");
		}

	}
}
























