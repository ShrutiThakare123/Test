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

public class SpecialityServlet extends HttpServlet {

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		String Speciality = (req.getParameter("Speciality"));
		DoctorsDao dao = new DoctorsDao();
		Doctor d = dao.selectBySpeciality(Speciality);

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



