package com.example.PathForge.ml;

public class ProfileBadge {

    private String badgeName;
    private String description;

    public ProfileBadge(
            String badgeName,
            String description) {

        this.badgeName = badgeName;
        this.description = description;
    }

    public String getBadgeName() {
        return badgeName;
    }

    public String getDescription() {
        return description;
    }
}