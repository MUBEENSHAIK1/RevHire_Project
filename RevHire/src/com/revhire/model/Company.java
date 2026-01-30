package com.revhire.model;

public class Company {

    private String employerEmail;
    private String name;
    private String industry;
    private String size;
    private String description;
    private String website;
    private String location;

    public Company(String employerEmail, String name, String industry,
                   String size, String description,
                   String website, String location) {

        this.employerEmail = employerEmail;
        this.name = name;
        this.industry = industry;
        this.size = size;
        this.description = description;
        this.website = website;
        this.location = location;
    }

    // getters
    public String getEmployerEmail() { return employerEmail; }
    public String getName() { return name; }
    public String getIndustry() { return industry; }
    public String getSize() { return size; }
    public String getDescription() { return description; }
    public String getWebsite() { return website; }
    public String getLocation() { return location; }
}
