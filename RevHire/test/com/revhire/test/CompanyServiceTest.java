package com.revhire.test;

import static org.junit.Assert.*;
import org.junit.Test;

import com.revhire.service.CompanyService;

public class CompanyServiceTest {

    @Test
    public void testCompanyServiceLoads() {
        assertNotNull(new CompanyService());
    }
}
