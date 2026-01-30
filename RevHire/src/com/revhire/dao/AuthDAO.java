package com.revhire.dao;

import java.sql.Connection;







import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.revhire.model.User;
import com.revhire.util.DBConnection;

public class AuthDAO {

    // ---------------- REGISTER USER ----------------
    public static boolean registerUser(User user) {

        String sql =
            "INSERT INTO USERS " +
            "(USER_ID, EMAIL, PASSWORD, ROLE, SECURITY_QUESTION, SECURITY_ANSWER) " +
            "VALUES (USER_SEQ.NEXTVAL, ?, ?, ?, ?, ?)";

        Connection con = null;
        PreparedStatement ps = null;

        try {
            con = DBConnection.getConnection();
            ps = con.prepareStatement(sql);

            ps.setString(1, user.getEmail());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getRole());
            ps.setString(4, user.getSecurityQuestion());
            ps.setString(5, user.getSecurityAnswer());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Error during registration");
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
    
    
    
    

    // ---------------- LOGIN USER ----------------
    public static User loginUser(String email, String password) {

        String sql =
            "SELECT * FROM USERS WHERE EMAIL = ? AND PASSWORD = ?";

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = DBConnection.getConnection();
            ps = con.prepareStatement(sql);

            ps.setString(1, email);
            ps.setString(2, password);

            rs = ps.executeQuery();

            if (rs.next()) {
                User user = new User(
                        rs.getInt("USER_ID"),
                        rs.getString("EMAIL"),
                        rs.getString("PASSWORD"),
                        rs.getString("ROLE")
                );

                user.setSecurityQuestion(
                        rs.getString("SECURITY_QUESTION"));
                user.setSecurityAnswer(
                        rs.getString("SECURITY_ANSWER"));

                return user;
            }

        } catch (Exception e) {
            System.out.println("Error during login");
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

        return null;
    }
    
    
 // ---------------- CHANGE PASSWORD ----------------
    public static boolean changePassword(
            String email, String oldPassword, String newPassword) {

        String sql =
            "UPDATE USERS SET PASSWORD = ? WHERE EMAIL = ? AND PASSWORD = ?";

        Connection con = null;
        PreparedStatement ps = null;

        try {
            con = DBConnection.getConnection();
            ps = con.prepareStatement(sql);

            ps.setString(1, newPassword);
            ps.setString(2, email);
            ps.setString(3, oldPassword);

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            System.out.println("Error changing password");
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
    
 // ---------------- FORGOT PASSWORD ----------------
    public static boolean forgotPassword(
            String email, String answer, String newPassword) {

        String sql =
            "UPDATE USERS SET PASSWORD = ? " +
            "WHERE EMAIL = ? AND SECURITY_ANSWER = ?";

        Connection con = null;
        PreparedStatement ps = null;

        try {
            con = DBConnection.getConnection();
            ps = con.prepareStatement(sql);

            ps.setString(1, newPassword);
            ps.setString(2, email);
            ps.setString(3, answer);

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            System.out.println("Error resetting password");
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
