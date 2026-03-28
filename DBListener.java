package in.bloodsync.dbutil;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;

public class DBListener implements ServletContextListener{
	
	@Override
	public void contextInitialized(ServletContextEvent e) {
		ServletContext sc=e.getServletContext();
		String url = sc.getInitParameter("url");
		String username = sc.getInitParameter("username");
		String password = sc.getInitParameter("password");
		DBConnection.openConnection(url, username, password);
	}
	
	@Override
	public void contextDestroyed(ServletContextEvent e) {
		DBConnection.closeConnection();
	}
}
