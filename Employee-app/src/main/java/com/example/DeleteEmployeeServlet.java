package com.example;

import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/delete")
public class DeleteEmployeeServlet extends HttpServlet {
	protected void doPost(HttpServletRequest req, HttpServletResponse res) {

		try {

			int id = Integer.parseInt(req.getParameter("id"));

			Connection con = DBUtil.getConnection();

			PreparedStatement ps = con.prepareStatement("delete from emp where id=?");

			ps.setInt(1, id);

			ps.executeUpdate();

			res.getWriter().println("Employee Deleted");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
