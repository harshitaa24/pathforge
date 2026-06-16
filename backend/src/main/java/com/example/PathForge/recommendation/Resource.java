
package com.example.PathForge.recommendation;

public class Resource {

    private String title;
    private String url;

    public Resource(
            String title,
            String url) {

        this.title = title;
        this.url = url;
    }

    public String getTitle() {
        return title;
    }

    public String getUrl() {
        return url;
    }
}

