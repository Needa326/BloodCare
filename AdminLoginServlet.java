package in.bloodsync.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AdminLoginServlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("text/html");
		PrintWriter pw = resp.getWriter();
		
		ServletConfig sc = super.getServletConfig();
		String adminEmail = sc.getInitParameter("admin_email");
		String adminPassword = sc.getInitParameter("admin_password");
		
		String email = req.getParameter("email");
		String password = req.getParameter("password");
		
		if(adminEmail.equalsIgnoreCase(email) && adminPassword.equals(password)) {
			resp.sendRedirect("html/admin/admin_dashboard.html");
		}else {
			RequestDispatcher rd = req.getRequestDispatcher("html/response_handling.html");
			pw.println("<title>Login Denied!</title>");
			pw.println("<div class='wrapper'>");
			pw.println("<div class='container'>");
			pw.println("<h1 class='red'>Login Denied!</h2>");
			pw.println("<p>Invalid email id or password!</p>");
			pw.println("<a href='html/admin/admin_login.html' class='btn'>Try Once Again!</a>");
			pw.println("</div></div>");
			pw.flush();
			rd.include(req, resp);
		}
	}
}
