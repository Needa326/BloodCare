package in.bloodsync.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import in.bloodsync.dbutil.DBConnection;
import in.bloodsync.pojo.BloodStockPojo;

public class BloodStockDao {
	private static Connection conn;
	private static PreparedStatement ps;
	private static ResultSet rs;

	public static List<BloodStockPojo> getAllBloodStock() throws SQLException {
		conn = DBConnection.getConnection();
		ps = conn.prepareStatement("SELECT * FROM blood_stock");

		rs = ps.executeQuery();
		List<BloodStockPojo> bloodStockList = new ArrayList<>();

		while (rs.next()) {
			BloodStockPojo stock = new BloodStockPojo();
			stock.setBloodType(rs.getString("blood_type"));
			stock.setAvailableUnits(rs.getInt("available_units"));
			stock.setDonatedUnits(rs.getInt("donated_units"));
			stock.setTotalUnits(rs.getInt("total_units"));

			bloodStockList.add(stock);
		}

		rs.close();
		ps.close();
		return bloodStockList;
	}

	public static boolean updateBloodStock(int id, int units) throws SQLException {
		conn = DBConnection.getConnection();
		System.out.println("units "+units);
		String query = "UPDATE blood_stock SET available_units = available_units + ?, "
				+ "total_units = total_units + ? "
				+ "WHERE blood_type = (SELECT blood_type FROM blood_donors WHERE donor_id=?)";

		ps = conn.prepareStatement(query);
		ps.setInt(1, units); // Increment available units
		ps.setInt(2, units); // Ensure total_units reflects the updated available_units
		ps.setInt(3, id); // Get blood type based on donor ID

		int rowAffectedCount = ps.executeUpdate();

		return rowAffectedCount > 0;

	}

	public static boolean updateBloodStockByRequestId(int id) throws SQLException {
		conn = DBConnection.getConnection();

		Object[] obj = getBloodTypeAndUnitsById(id);

		String bloodType = (String) obj[0];
		int requestedUnits = (int) obj[1];
		int availableUnits = getUnitsByType(bloodType);

		if (availableUnits >= requestedUnits) {
			String query = "UPDATE blood_stock " 
					+ "SET available_units = available_units - ?, "
					+ "donated_units = donated_units + ?, "
					+ "total_units = (available_units - ?) + (donated_units + ?) WHERE blood_type = ?";

			ps = conn.prepareStatement(query);
			ps.setInt(1, requestedUnits); // Reduce available units
			ps.setInt(2, requestedUnits); // Increase donated units
			ps.setInt(3, requestedUnits); // Ensure total_units reflects the updated available_units
			ps.setInt(4, requestedUnits); // Ensure total_units reflects updated donated_units
			ps.setString(5, bloodType); // Specify which blood type to update

			int rowAffectedCount = ps.executeUpdate();

			return rowAffectedCount > 0;

		}

		return false;
	}

	public static Object[] getBloodTypeAndUnitsById(int id) throws SQLException {
		conn = DBConnection.getConnection();

		// Fetch blood type and units of given request id
		String query = "SELECT blood_type, requested_units FROM blood_requests WHERE request_id=?";
		ps = conn.prepareStatement(query);
		ps.setInt(1, id);
		rs = ps.executeQuery();
		Object[] obj = new Object[2];
		if (rs.next()) {
			int units = rs.getInt("requested_units");
			String bloodType = rs.getString("blood_type");
			obj[0] = bloodType;
			obj[1] = units;
		}

		return obj;
	}

	public static int getUnitsByType(String bloodType) throws SQLException {
		conn = DBConnection.getConnection();

		String query2 = "SELECT available_units FROM blood_stock WHERE blood_type=?";
		ps = conn.prepareStatement(query2);
		ps.setString(1, bloodType);
		rs = ps.executeQuery();
		int availableUnits = 0;
		if (rs.next()) {
			availableUnits = rs.getInt("available_units");
		}
		return availableUnits;
	}

}
