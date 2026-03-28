package in.bloodsync.servlet.api;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import com.google.gson.Gson;

import in.bloodsync.dao.AdminDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AdminDashboard extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("application/json");
		resp.setCharacterEncoding("UTF-8");
		PrintWriter pw = resp.getWriter();
		Gson gson = new Gson();
		try {
			int [] counts = AdminDao.getTotalBloodBankCounts();
			
			Map<String, Integer> mapData = new HashMap<>();
			mapData.put("total_donors", counts[0]);
			mapData.put("blood_request", counts[1]);
			mapData.put("stock_units", counts[2]);
			
			//Converting map data to JSON
			
			String jsonData = gson.toJson(mapData);
			
			//sending response as json
			pw.print(jsonData);
		}catch(SQLException ex) {
			//sending error response as json
			pw.print(gson.toJson(Map.of("error", "failed", "message", ex.getMessage())));
		}finally {
			pw.flush();
		}
		
	}
}
