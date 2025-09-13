package com.nt;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.nt.dao.DoctorsDao;
import com.nt.entity.Doctor;

public class SelectAllServlet extends HttpServlet{

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		DoctorsDao dao = new DoctorsDao();
		List<Doctor> list = dao.allRecords();
		req.setAttribute("doctors_datalist", list);
		RequestDispatcher rd = req.getRequestDispatcher("displayAll.jsp");
		rd.forward(req, res);
	}

		/*try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/doctorr","root","root");
			PreparedStatement ps = con.prepareStatement("select * from doctors_data");
			ResultSet rs = ps.executeQuery();
			List<Doctor> list = new ArrayList<>();
			while(rs.next()) {
				int id = rs.getInt("id");
				String name = rs.getString("name");
				String degree = rs.getString("degree");
				String experience = rs.getString("experience");
				String speciality = rs.getString("speciality");
				int age= rs.getInt("age");
				String availabletime = rs.getString("availabletime");
				int fee= rs.getInt("fee");
				
				Doctor d = new Doctor(id, name, degree,experience,speciality,age,availabletime,fee);
				list.add(d);
			}
			
			req.setAttribute("doctors_datalist", list);
			RequestDispatcher rd = req.getRequestDispatcher("displayAll.jsp");
			rd.forward(req, res);
			
		} catch (Exception e) {
			e.printStackTrace();
		}*/
	}

