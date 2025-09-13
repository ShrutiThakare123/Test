package com.nt.dao;

import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;

import com.nt.entity.Doctor;
import com.nt.drutility.ConnectionFact;

public class DoctorsDao {
	public List<Doctor> allRecords() {
	
	try {
		//Class.forName("com.mysql.cj.jdbc.Driver");
		//Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/doctorr","root","root");
		Connection con = ConnectionFact.getCon();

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
		return list;
		
		//req.setAttribute("doctors_datalist", list);
		//RequestDispatcher rd = req.getRequestDispatcher("displayAll.jsp");
		//rd.forward(req, res);
		
	} catch (Exception e) {
		e.printStackTrace();
	}
	return null;
	}


public Doctor selectById(int id) {
		try {
			//Class.forName("com.mysql.cj.jdbc.Driver");
			//Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/doctorr","root","root");
			Connection con = ConnectionFact.getCon();

			PreparedStatement ps = con.prepareStatement("select * from doctors_data where id = ?");
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			//PrintWriter pw = res.getWriter();
			//res.setContentType("text/html");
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
				return d;
				//req.setAttribute("doctors_data", d);
				
				//RequestDispatcher rd = req.getRequestDispatcher("display.jsp");
				//rd.forward(req, res);
			}//else {
				//No record found
				//pw.write("<h3>No record found!!!</h3>");
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}

return null;

	}
public Doctor selectBySpeciality(String Speciality) {
	try {
		//Class.forName("com.mysql.cj.jdbc.Driver");
		//Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/doctorr","root","root");
		Connection con = ConnectionFact.getCon();

		PreparedStatement ps = con.prepareStatement("select * from doctors_data where speciality = ?");
		ps.setString(1, Speciality);
		ResultSet rs = ps.executeQuery();
		//PrintWriter pw = res.getWriter();
		//res.setContentType("text/html");
		if(rs.next()) {
			int id = rs.getInt("id");
			String name = rs.getString("name");
			String degree = rs.getString("degree");
			String experience = rs.getString("experience");
			String speciality = rs.getString("speciality");
			int age= rs.getInt("age");
			String availabletime = rs.getString("availabletime");
			int fee= rs.getInt("fee");
			
			
			Doctor d = new Doctor(id, name, degree,experience,speciality,age,availabletime,fee);
			return d;
			//req.setAttribute("doctors_data", d);
			
			//RequestDispatcher rd = req.getRequestDispatcher("display.jsp");
			//rd.forward(req, res);
		}//else {
			//No record found
			//pw.write("<h3>No record found!!!</h3>");
		
		
	} catch (Exception e) {
		e.printStackTrace();
	}

return null;

}
	
	public void Delete(int id) {
		try {
			Connection con = ConnectionFact.getCon();

			//Class.forName("com.mysql.cj.jdbc.Driver");
			//Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/doctorr", "root", "root");
			PreparedStatement ps = con.prepareStatement("Delete from doctors_data  where id=?");
			ps.setInt(1, id);
			
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	
	public void UpdateDetails(int id, String experience,int age, String availabletime,int fee) {

	try {
		Connection con = ConnectionFact.getCon();

		PreparedStatement ps = con.prepareStatement("update doctors_data set experience=?, age=?, availabletime=?,fee=? where id=?");
		ps.setString(1,experience );
		ps.setInt(2,age);
		ps.setString(3,availabletime);
		ps.setInt(4, fee);
		ps.setInt(5, id);
		ps.executeUpdate();
	} catch (Exception e) {
		e.printStackTrace();
	}
	}
	
	
	public void register(int id, String name, String degree,String experience,String speciality,int age, String availabletime,int fee) {
		try {
			Connection con = ConnectionFact.getCon();

			PreparedStatement ps = con.prepareStatement("insert into doctors_data values(?,?,?,?,?,?,?,?)");
			ps.setInt(1, id);
			ps.setString(2, name);
			ps.setString(3, degree);
			ps.setString(4, experience);
			ps.setString(5, speciality);
			ps.setInt(6, age);
			ps.setString(7, availabletime);
			ps.setInt(8, fee);
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	
}



