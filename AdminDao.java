
package in.bloodsync.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import in.bloodsync.dbutil.DBConnection;

public class AdminDao {
	
	
	public static int[] getTotalBloodBankCounts() throws SQLException{
		Connection conn= DBConnection.getConnection();
		Statement st = conn.createStatement();
		ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM blood_donors");
		int totalDonors=0;
		if(rs.next()) {
			totalDonors = rs.getInt(1);
		}
		rs = st.executeQuery("SELECT COUNT(*) FROM blood_requests WHERE status='Pending'");
		int totalRequest=0;
		if(rs.next()) {
			totalRequest=rs.getInt(1);
		}
		rs = st.executeQuery("SELECT SUM(available_units) FROM blood_stock");
		int totalUnits=0;
		if(rs.next()) {
			totalUnits=rs.getInt(1);
		}
		return new int[] {totalDonors,totalRequest,totalUnits};
	}
	
	

}
