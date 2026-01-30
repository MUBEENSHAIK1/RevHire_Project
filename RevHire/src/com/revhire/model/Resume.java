package com.revhire.model;

public class Resume {

    private String objective;
    private String education;
    private String experience;
    private String skills;
    private String projects;

    public Resume(String objective, String education,
                  String experience, String skills,
                  String projects) {
        this.objective = objective;
        this.education = education;
        this.experience = experience;
        this.skills = skills;
        this.projects = projects;
    }

    // getters & setters
    public String getObjective() { return objective; }
    public void setObjective(String objective) { this.objective = objective; }

    public String getEducation() { return education; }
    public void setEducation(String education) { this.education = education; }

    public String getExperience() { return experience; }
    public void setExperience(String experience) { this.experience = experience; }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }

    public String getProjects() { return projects; }
    public void setProjects(String projects) { this.projects = projects; }

    @Override
    public String toString() {
        return "\n--- Resume ---" +
               "\nObjective: " + objective +
               "\nEducation: " + education +
               "\nExperience: " + experience +
               "\nSkills: " + skills +
               "\nProjects: " + projects;
    }
}
