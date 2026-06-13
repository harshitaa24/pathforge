
package com.example.PathForge.analytics;

import java.util.List;

public class AnalyticsResult {

    private List<TopicInsight> weakTopics;
    private List<TopicInsight> moderateTopics;
    private List<TopicInsight> strongTopics;

    public AnalyticsResult(
            List<TopicInsight> weakTopics,
            List<TopicInsight> moderateTopics,
            List<TopicInsight> strongTopics) {

        this.weakTopics =
                weakTopics;

        this.moderateTopics =
                moderateTopics;

        this.strongTopics =
                strongTopics;
    }

    public List<TopicInsight> getWeakTopics() {
        return weakTopics;
    }

    public List<TopicInsight> getModerateTopics() {
        return moderateTopics;
    }

    public List<TopicInsight> getStrongTopics() {
        return strongTopics;
    }
}
