package com.revhire.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.revhire.model.Application;
import com.revhire.util.DBConnection;

public class ApplicationDAO {

    // ---------------- APPLY FOR JOB ----------------
	public static boolean applyForJob(int jobId, String email)
 {

        String sql =
            "INSERT INTO APPLICATIONS " +
            "(APPLICATION_ID, JOB_ID, APPLICANT_EMAIL, STATUS) " +
            "VALUES (APPLICATION_SEQ.NEXTVAL, ?, ?, 'APPLIED')";

        Connection con = null;
        PreparedStatement ps = null;

        try {
            con = DBConnection.getConnection();
            ps = con.prepareStatement(sql);

            ps.setInt(1, jobId);
            ps.setString(2, email);

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error applying for job");
            e.printStackTrace();
            return false;

        } finally {
            try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        
     }
	
	
	// Check if user already applied for the job
	public static boolean hasAlreadyApplied(int jobId, String email) {

	    String sql =
	        "SELECT COUNT(*) FROM APPLICATIONS WHERE JOB_ID = ? AND APPLICANT_EMAIL = ?";

	    Connection con = null;
	    PreparedStatement ps = null;
	    ResultSet rs = null;

	    try {
	        con = DBConnection.getConnection();
	        ps = con.prepareStatement(sql);

	        ps.setInt(1, jobId);
	        ps.setString(2, email);

	        rs = ps.executeQuery();

	        if (rs.next()) {
	            return rs.getInt(1) > 0;
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    } finally {
	        try {
	            if (rs != null) rs.close();
	            if (ps != null) ps.close();
	            if (con != null) con.close();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    return false;
	}


	
	
	
	

    // ---------------- VIEW ALL APPLICATIONS ----------------
	public static List<Application> getAllApplications()
 {

        List<Application> apps = new ArrayList<Application>();
        String sql = "SELECT * FROM APPLICATIONS";

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = DBConnection.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Application app = new Application(
                        rs.getInt("APPLICATION_ID"),
                        rs.getInt("JOB_ID"),
                        rs.getString("APPLICANT_EMAIL"),
                        rs.getString("STATUS")
                );
                apps.add(app);
            }

        } catch (Exception e) {
            System.out.println("Error fetching applications");
            e.printStackTrace();

        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return apps;
    }

    // ---------------- VIEW APPLICATIONS BY USER ----------------
    public static List<Application> getApplicationsByEmail(String email)
 {

        List<Application> apps = new ArrayList<Application>();

        String sql =
            "SELECT * FROM APPLICATIONS WHERE APPLICANT_EMAIL = ?";

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = DBConnection.getConnection();
            ps = con.prepareStatement(sql);

            ps.setString(1, email);
            rs = ps.executeQuery();

            while (rs.next()) {
                Application app = new Application(
                        rs.getInt("APPLICATION_ID"),
                        rs.getInt("JOB_ID"),
                        rs.getString("APPLICANT_EMAIL"),
                        rs.getString("STATUS")
                );
                apps.add(app);
            }

        } catch (Exception e) {
            System.out.println("Error fetching user applications");
            e.printStackTrace();

        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return apps;
    }

    // ---------------- UPDATE APPLICATION STATUS ----------------
    public static boolean updateApplicationStatus(int appId, String status)
 {

        String sql =
            "UPDATE APPLICATIONS SET STATUS = ? WHERE APPLICATION_ID = ?";

        Connection con = null;
        PreparedStatement ps = null;

        try {
            con = DBConnection.getConnection();
            ps = con.prepareStatement(sql);

            ps.setString(1, status);
            ps.setInt(2, appId);

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            System.out.println("Error updating application status");
            e.printStackTrace();
            return false;

        } finally {
            try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    
 // ---------------- WITHDRAW APPLICATION ----------------
    public static boolean withdrawApplication(int applicationId) {

        String sql =
            "UPDATE APPLICATIONS SET STATUS = 'WITHDRAWN' WHERE APPLICATION_ID = ?";

        Connection con = null;
        PreparedStatement ps = null;

        try {
            con = DBConnection.getConnection();
            ps = con.prepareStatement(sql);

            ps.setInt(1, applicationId);

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            System.out.println("Error withdrawing application");
            e.printStackTrace();
            return false;

        } finally {
            try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

}
