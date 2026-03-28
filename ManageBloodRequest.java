package in.bloodsync.servlet.api;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;

import in.bloodsync.dao.BloodRequestDao;
import in.bloodsync.pojo.BloodRequestPojo;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet to fetch and return the list of blood requests in JSON format.
 */
public class ManageBloodRequest extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		// Set response content type to JSON and encoding to UTF-8
		resp.setContentType("application/json");
		resp.setCharacterEncoding("UTF-8");
		Gson gson = new Gson();
		// Get PrintWriter to send response
		PrintWriter pw = resp.getWriter();

		try {
			// Fetch blood request list from the database
			List<BloodRequestPojo> bloodRequests = BloodRequestDao.getAllBloodRequests();

			// Convert List to JSON using Gson
			String jsonData = gson.toJson(bloodRequests);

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

	@Override
	protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// Set response content type to JSON and encoding to UTF-8
		resp.setContentType("application/json");
		resp.setCharacterEncoding("UTF-8");
		PrintWriter pw = resp.getWriter();

		int id = Integer.parseInt(req.getParameter("id"));
		String status = req.getParameter("status");
		Gson gson = new Gson();

		try {
			boolean answer = BloodRequestDao.updateStatusById(id, status);
			if (answer) {
				pw.print(gson.toJson(Map.of("result", "true")));
			} else {
				pw.print(gson.toJson(Map.of("stock", "failed", "message", "Blood Stock is not available for this type")));
			}
		} catch (SQLException ex) {
			gson.toJson(Map.of("error", "failed", "message", ex.getMessage()));
		} finally {
			// Close the PrintWriter to complete the response
			pw.flush();
		}
	}
}
