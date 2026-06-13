
package com.example.PathForge.recommendation;

import java.util.List;

public class RoadmapPhase {

    private String phase;
    private String topic;
    private String goal;
    private String why;

    private List<Resource>
            resources;

    public RoadmapPhase(
            String phase,
            String topic,
            String goal,
            String why,
            List<Resource>
                    resources) {

        this.phase = phase;
        this.topic = topic;
        this.goal = goal;
        this.why = why;
        this.resources =
                resources;
    }

    public String getPhase() {
        return phase;
    }

    public String getTopic() {
        return topic;
    }

    public String getGoal() {
        return goal;
    }

    public String getWhy() {
        return why;
    }

    public List<Resource>
    getResources() {

        return resources;
    }
}
