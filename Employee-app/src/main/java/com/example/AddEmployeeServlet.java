package com.example;

import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/add")
public class AddEmployeeServlet extends HttpServlet {
	protected void doPost(HttpServletRequest req, HttpServletResponse res) {

		try {

			int id = Integer.parseInt(req.getParameter("id"));
			String name = req.getParameter("name");
			double salary = Double.parseDouble(req.getParameter("salary"));

			Connection con = DBUtil.getConnection();

			PreparedStatement ps = con.prepareStatement("insert into emp values(?,?,?)");

			ps.setInt(1, id);
			ps.setString(2, name);
			ps.setDouble(3, salary);

			ps.executeUpdate();

			res.getWriter().println("Employee Added Successfully");

		} catch (Exception e) {
			e.printStackTrace();

		}
	}
}
