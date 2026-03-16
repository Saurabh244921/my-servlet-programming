package model;

public class Portfolio {

    private String name;
    private String about;
    private String skills;

    public Portfolio() {}

    public Portfolio(String name, String about, String skills) {
        this.name = name;
        this.about = about;
        this.skills = skills;
    }

    public String getName() {
        return name;
    }

    public String getAbout() {
        return about;
    }

    public String getSkills() {
        return skills;
    }
}
