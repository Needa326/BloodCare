package in.bloodsync.servlet.api;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import in.bloodsync.dao.BloodStockDao;
import in.bloodsync.pojo.BloodStockPojo;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ManageBloodStock extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		// Set response type to JSON and encoding to UTF-8
		resp.setContentType("application/json");
		resp.setCharacterEncoding("UTF-8");
		Gson gson = new Gson();
		// Get PrintWriter to send response
		PrintWriter pw = resp.getWriter();

		try {
			// Fetch blood stock details from the database
			List<BloodStockPojo> bloodStockList = BloodStockDao.getAllBloodStock();

			// Convert List to JSON using Gson

			String jsonData = gson.toJson(bloodStockList);

			// Send JSON response
			pw.print(jsonData);
		} catch (SQLException ex) {
			// If an SQL exception occurs, send an error response in JSON format
			gson.toJson(Map.of("error", "failed", "message", ex.getMessage()));
		} finally {
			// Close the PrintWriter to complete the response
			pw.flush();
		}
	}
}
