package org.example;

import  java.util.List;

public class Profile {
    private User user;
    private String bio;
    private List<String> skills;

    public Profile(User user, String bio, List<String> skills) {
        this.user = user;
        this.bio = bio;
        this.skills = skills;
    }

    public User getUser() { return user; }
    public String getBio() { return bio; }
    public List<String> getSkills() { return skills; }

    @Override
    public String toString() {
        return "Profile{\n  user=" + user + ",\n  bio='" + bio + "',\n  skills=" + skills + "\n}";
    }
}
