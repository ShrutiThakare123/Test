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

public class UpdateServlet extends HttpServlet {
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		int id = Integer.parseInt(req.getParameter("id"));
		String experience = req.getParameter("experience");
		int age = Integer.parseInt(req.getParameter("age"));
		String availabletime = req.getParameter("availabletime");

		int fee = Integer.parseInt(req.getParameter("fee"));
		
		DoctorsDao dao = new DoctorsDao();
		dao.UpdateDetails(id, experience,age,availabletime,fee);
		

		
		
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		pw.write("<h3>Doctors Data updated successfully</h3>");
		pw.close();

	}

}







