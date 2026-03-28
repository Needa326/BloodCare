package in.bloodsync.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import in.bloodsync.dbutil.DBConnection;
import in.bloodsync.pojo.BloodRequestPojo;

public class BloodRequestDao {

	private static Connection conn;
	private static PreparedStatement ps;

	public static boolean addBloodRequest(BloodRequestPojo request) throws SQLException {
		conn = DBConnection.getConnection();
		ps = conn.prepareStatement(
				"INSERT INTO blood_requests (hospital_name, blood_type, urgency, requested_units) VALUES(?,?,?,?)");

		ps.setString(1, request.getHospitalName());
		ps.setString(2, request.getBloodType());
		ps.setString(3, request.getUrgency());
		ps.setInt(4, request.getRequestedUnits());

		int rowAffectedCount = ps.executeUpdate();
		ps.close();
		return rowAffectedCount > 0;
	}

	public static List<BloodRequestPojo> getAllBloodRequests() throws SQLException {
		conn = DBConnection.getConnection();
		ps = conn.prepareStatement("SELECT * FROM blood_requests");

		ResultSet rs = ps.executeQuery();
		List<BloodRequestPojo> bloodRequests = new ArrayList<>();
		BloodRequestPojo request;
		while (rs.next()) {
			request = new BloodRequestPojo();
			request.setRequestId(rs.getInt("request_id"));
			request.setHospitalName(rs.getString("hospital_name"));
			request.setBloodType(rs.getString("blood_type"));
			request.setUrgency(rs.getString("urgency"));
			request.setRequestDate(rs.getDate("request_date"));
			request.setStatus(rs.getString("status"));
			request.setRequestedUnits(rs.getInt("requested_units"));

			bloodRequests.add(request);
		}

		rs.close();
		ps.close();
		return bloodRequests;
	}

	public static boolean updateStatusById(int id, String status) throws SQLException {
		conn = DBConnection.getConnection();

		// If status is approve then first check blood is available or not of this
		// requested type
		boolean answer = false;
		if (status.equalsIgnoreCase("approved")) {
			answer = BloodStockDao.updateBloodStockByRequestId(id);
			if(!answer) {
				return false;
			}
		}
		String query = "UPDATE blood_requesst SET status=? WHERE request_id=?";
		ps = conn.prepareStatement(query);
		ps.setString(1, status);
		ps.setInt(2, id);

		int rowAffectedCount = ps.executeUpdate();
		return rowAffectedCount > 0;
	}
}
