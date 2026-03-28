package in.bloodsync.servlet.api;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;

import in.bloodsync.dao.BloodDonorDao;
import in.bloodsync.pojo.BloodDonorPojo;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ManageDonors extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		resp.setContentType("application/json");
		resp.setCharacterEncoding("UTF-8");
		PrintWriter pw = resp.getWriter();
		Gson gson = new Gson();

		try {
			// Fetch donor list from the database
			List<BloodDonorPojo> donors = BloodDonorDao.getAllDonors();

			// Convert List to JSON
			String jsonData = gson.toJson(donors);

			// Send JSON response
			pw.print(jsonData);
		} catch (SQLException ex) {
			// Send error response in JSON format
			pw.print(gson.toJson(Map.of("error", "failed", "message", ex.getMessage())));
		} finally {
			pw.close();
		}
	}

	@Override
	protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("application/json");
		resp.setCharacterEncoding("UTF-8");
		PrintWriter pw = resp.getWriter();
		Gson gson = new Gson();
		try {
			// Delete donor from the database
			int id = Integer.parseInt(req.getParameter("id"));
			boolean result = BloodDonorDao.deleteDonorById(id);

			if (result) {
				pw.print(gson.toJson(Map.of("result", true)));
			} else {
				pw.print(gson.toJson(Map.of("error", "false", "message", "Delete failed")));
			}
		} catch (SQLException ex) {
			pw.print(gson.toJson(Map.of("error", ex.getMessage())));
		} finally {
			pw.flush();
		}
	}

	@Override
	protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("application/json");
		resp.setCharacterEncoding("UTF-8");
		PrintWriter pw = resp.getWriter();
		Gson gson = new Gson();
		try {
			// Update donor unit from the database
			int id = Integer.parseInt(req.getParameter("id"));
			int unit = Integer.parseInt(req.getParameter("unit"));
			boolean result = BloodDonorDao.updateDonorUnitById(id, unit);

			if (result) {
				pw.print(gson.toJson(Map.of("result", true)));
			} else {

				pw.print(gson.toJson(Map.of("error", "failed", "message", "Update failed")));
			}
		} catch (SQLException ex) {
			pw.print(gson.toJson(Map.of("error", ex.getMessage())));
		} finally {
			pw.flush();
		}
	}

}