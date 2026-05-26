package com.tap;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
public class Servelt extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		String req1 = req.getParameter("name");
		String req2 = req.getParameter("pwd");
		PrintWriter out = res.getWriter();
		out.println("Your Name is correct" + req1 +"Let u know");
		}
	

}
