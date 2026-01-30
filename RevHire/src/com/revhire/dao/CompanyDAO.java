package com.revhire.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.revhire.model.Company;
import com.revhire.util.DBConnection;

public class CompanyDAO {

	public static boolean saveCompany(Company company) {

	    String sql =
	        "INSERT INTO COMPANIES " +
	        "(COMPANY_ID, EMPLOYER_EMAIL, COMPANY_NAME, INDUSTRY, COMPANY_SIZE, DESCRIPTION, WEBSITE, LOCATION) " +
	        "VALUES (COMPANY_SEQ.NEXTVAL, ?, ?, ?, ?, ?, ?, ?)";

	    Connection con = null;
	    PreparedStatement ps = null;

	    try {
	        con = DBConnection.getConnection();
	        ps = con.prepareStatement(sql);

	        ps.setString(1, company.getEmployerEmail());
	        ps.setString(2, company.getName());        // COMPANY_NAME
	        ps.setString(3, company.getIndustry());
	        ps.setString(4, company.getSize());        // COMPANY_SIZE
	        ps.setString(5, company.getDescription());
	        ps.setString(6, company.getWebsite());
	        ps.setString(7, company.getLocation());

	        ps.executeUpdate();
	        return true;

	    } catch (Exception e) {
	        System.out.println("Company registration failed.");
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
