package models;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String name;
    private String email;
    private List<String> interests;
    private String skillLevel;

    public User(String name, String email) {
        this.name = name;
        this.email = email;
        this.interests = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public List<String> getInterests() {
        return interests;
    }

    public void addInterest(String interest) {
        this.interests.add(interest);
    }

    public String getSkillLevel() {
        return skillLevel;
    }

    public void setSkillLevel(String skillLevel) {
        this.skillLevel = skillLevel;
    }
}