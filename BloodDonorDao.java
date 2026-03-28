package in.bloodsync.dao;

import in.bloodsync.dbutil.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import in.bloodsync.pojo.BloodDonorPojo;

public class BloodDonorDao {

	private static PreparedStatement stmt;
	private static Connection conn;
	private static Statement st;
	private static ResultSet rs;

	// Add a new donor (avoiding explicit insert for 'available' since it has a
	// default value)
	public static boolean addDonor(BloodDonorPojo donor) throws SQLException {
		conn = DBConnection.getConnection();
		String query = "INSERT INTO blood_donors (name, blood_type, city, contact) VALUES (?, ?, ?, ?)";
		stmt = conn.prepareStatement(query);
		stmt.setString(1, donor.getName());
		stmt.setString(2, donor.getBloodType());
		stmt.setString(3, donor.getCity());
		stmt.setString(4, donor.getContact());

		int rowsInserted = stmt.executeUpdate();
		stmt.close();
		return rowsInserted > 0;
	}

	// Retrieve all donors
	public static List<BloodDonorPojo> getAllDonors() throws SQLException {
		conn = DBConnection.getConnection();
		String query = "SELECT * FROM blood_donors";
		st = conn.createStatement();
		rs = st.executeQuery(query);

		List<BloodDonorPojo> donors = new ArrayList<>();
		BloodDonorPojo donor;
		while (rs.next()) {
			donor = new BloodDonorPojo();
			donor.setDonorId(rs.getInt("donor_id"));
			donor.setName(rs.getString("name"));
			donor.setBloodType(rs.getString("blood_type"));
			donor.setCity(rs.getString("city"));
			donor.setContact(rs.getString("contact"));
			donor.setBloodUnit(rs.getInt("blood_unit"));
			donors.add(donor);
		}
		rs.close();
		st.close();
		return donors;
	}

	// Delete donor
	public static boolean deleteDonorById(int donorId) throws SQLException {
		conn = DBConnection.getConnection();
		String query = "DELETE FROM blood_donors WHERE donor_id=?";
		stmt = conn.prepareStatement(query);
		stmt.setInt(1, donorId);

		int rowsUpdated = stmt.executeUpdate();
		stmt.close();
		return rowsUpdated > 0;
	}

	// Update donor unit
	public static boolean updateDonorUnitById(int id, int unit) throws SQLException {
		conn = DBConnection.getConnection();
		String query = "UPDATE blood_donors SET blood_unit=? WHERE donor_id=?";
		stmt = conn.prepareStatement(query);
		stmt.setInt(1, unit);
		stmt.setInt(2, id);

		int rowsUpdated = stmt.executeUpdate();
		boolean result = BloodStockDao.updateBloodStock(id, unit);
		stmt.close();
		return (rowsUpdated > 0 && result);
	}

}