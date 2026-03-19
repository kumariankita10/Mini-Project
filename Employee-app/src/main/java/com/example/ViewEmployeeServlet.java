package com.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/view")
public class ViewEmployeeServlet extends HttpServlet {
	protected void doGet(HttpServletRequest req, HttpServletResponse res) {

		try {

			Connection con = DBUtil.getConnection();

			PreparedStatement ps = con.prepareStatement("select * from emp");

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				res.getWriter().println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getDouble(3));
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
