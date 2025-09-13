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

public class DeleteServlet extends HttpServlet {
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		int id = Integer.parseInt(req.getParameter("id"));
		DoctorsDao dao = new DoctorsDao();
		dao.Delete(id);
		
		// db logic
		/*try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/doctorr", "root", "root");
			PreparedStatement ps = con.prepareStatement("Delete from doctors_data  where id=?");
			ps.setInt(1, id);
			
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}*/
		
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		pw.write("<h3>Record Deleted successfully</h3>");
		pw.close();

	}

}
