package com.example;

import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/update")
public class UpdateEmployeeServlet extends HttpServlet {
	protected void doPost(HttpServletRequest req, HttpServletResponse res) {

		try {

			int id = Integer.parseInt(req.getParameter("id"));
			String name = req.getParameter("name");
			double salary = Double.parseDouble(req.getParameter("salary"));

			Connection con = DBUtil.getConnection();

			PreparedStatement ps = con.prepareStatement("update emp set name=?, salary=? where id=?");

			ps.setString(1, name);
			ps.setDouble(2, salary);
			ps.setInt(3, id);

			ps.executeUpdate();

			res.getWriter().println("Employee Updated");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
