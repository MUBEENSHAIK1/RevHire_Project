package com.revhire.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.revhire.model.Job;
import com.revhire.util.DBConnection;

public class JobDAO {

    // ---------------- CREATE JOB ----------------
    public static boolean createJob(Job job) {

        String sql =
            "INSERT INTO JOBS " +
            "(JOB_ID, TITLE, COMPANY, LOCATION, JOB_TYPE, EXPERIENCE, EMPLOYER_EMAIL) " +
            "VALUES (JOB_SEQ.NEXTVAL, ?, ?, ?, ?, ?, ?)";

        Connection con = null;
        PreparedStatement ps = null;

        try {
            con = DBConnection.getConnection();
            ps = con.prepareStatement(sql);

            ps.setString(1, job.getTitle());
            ps.setString(2, job.getCompany());
            ps.setString(3, job.getLocation());
            ps.setString(4, job.getJobType());
            ps.setInt(5, job.getExperience());
            ps.setString(6, job.getEmployerEmail());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error creating job");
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

    // ---------------- VIEW ALL JOBS ----------------
    public static List<Job> getAllJobs() {

        List<Job> jobs = new ArrayList<Job>();
        String sql = "SELECT * FROM JOBS";

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = DBConnection.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                Job job = new Job(
                        rs.getInt("JOB_ID"),
                        rs.getString("TITLE"),
                        rs.getString("COMPANY"),
                        rs.getString("LOCATION"),
                        rs.getString("JOB_TYPE"),
                        rs.getInt("EXPERIENCE"),
                        rs.getString("EMPLOYER_EMAIL")
                );
                jobs.add(job);
            }

        } catch (Exception e) {
            System.out.println("Error fetching jobs");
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

        return jobs;
    }

    // ---------------- SEARCH JOBS ----------------
    public static List<Job> searchJobs(String keyword) {

        List<Job> jobs = new ArrayList<Job>();

        String sql =
            "SELECT * FROM JOBS " +
            "WHERE LOWER(TITLE) LIKE ? OR LOWER(LOCATION) LIKE ?";

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = DBConnection.getConnection();
            ps = con.prepareStatement(sql);

            String key = "%" + keyword.toLowerCase() + "%";
            ps.setString(1, key);
            ps.setString(2, key);

            rs = ps.executeQuery();

            while (rs.next()) {
                Job job = new Job(
                        rs.getInt("JOB_ID"),
                        rs.getString("TITLE"),
                        rs.getString("COMPANY"),
                        rs.getString("LOCATION"),
                        rs.getString("JOB_TYPE"),
                        rs.getInt("EXPERIENCE"),
                        rs.getString("EMPLOYER_EMAIL")
                );
                jobs.add(job);
            }

        } catch (Exception e) {
            System.out.println("Error searching jobs");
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

        return jobs;
    }
}
