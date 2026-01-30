package com.revhire.service;

import com.revhire.dao.CompanyDAO;
import com.revhire.model.Company;

public class CompanyService {

    // Register company and return status
    public static boolean registerCompany(Company company) {

        boolean success = CompanyDAO.saveCompany(company);

        if (success) {
            System.out.println("Company registered successfully.");
        } else {
            System.out.println("Company registration failed.");
        }

        return success;
    }
}
