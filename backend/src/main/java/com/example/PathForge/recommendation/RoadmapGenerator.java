
package com.example.PathForge.recommendation;

import com.example.PathForge.analytics.AnalyticsResult;
import com.example.PathForge.analytics.TopicInsight;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class RoadmapGenerator {

    public List<RoadmapPhase>
    generateRoadmap(
            AnalyticsResult analytics) {

        List<RoadmapPhase>
                roadmap =
                new ArrayList<>();

        int phase = 1;

        // Weak topics first

        for(TopicInsight topic :
                analytics
                        .getWeakTopics()) {

            roadmap.add(
                    buildPhase(
                            phase,
                            topic
                    )
            );

            phase++;
        }

        // Moderate topics

        for(TopicInsight topic :
                analytics
                        .getModerateTopics()) {

            roadmap.add(
                    buildPhase(
                            phase,
                            topic
                    )
            );

            phase++;
        }

        return roadmap;
    }

    private RoadmapPhase
    buildPhase(
            int phase,
            TopicInsight topic) {

        return new RoadmapPhase(

                "Phase " + phase
                + " — Weeks "
                + ((phase * 2) - 1)
                + " & "
                + (phase * 2),

                topic.getTopicName(),

                generateGoal(topic),

                generateWhy(topic),

                getResources(
                        topic
                                .getTopicName()
                )
        );
    }

    private String generateGoal(
            TopicInsight topic) {

        int solved =
                topic
                        .getSolvedCount();

        if(solved <= 2) {

            return
                "Solve 8 beginner problems";
        }

        if(solved <= 5) {

            return
                "Solve 12 problems (Easy + Medium)";
        }

        return
            "Solve 15 medium problems";
    }

    private String generateWhy(
            TopicInsight topic) {

        return
            "Only "
            + topic
                    .getSolvedCount()
            + " solved — "
            + topic
                    .getReason();
    }

    private List<Resource>
    getResources(
            String topic) {

        List<Resource>
                resources =
                new ArrayList<>();

        switch(topic){

            case "Graph Theory":

                resources.add(
                        new Resource(
                                "NeetCode Graph Playlist",
                                "https://www.youtube.com/@NeetCode"
                        )
                );

                resources.add(
                        new Resource(
                                "Striver Graph Series",
                                "https://takeuforward.org"
                        )
                );

                break;

            case "Dynamic Programming":

                resources.add(
                        new Resource(
                                "NeetCode DP Playlist",
                                "https://www.youtube.com/@NeetCode"
                        )
                );

                resources.add(
                        new Resource(
                                "Striver DP Series",
                                "https://takeuforward.org"
                        )
                );

                break;

            default:

                resources.add(
                        new Resource(
                                "LeetCode Topic Practice",
                                "https://leetcode.com/problemset/"
                        )
                );
        }

        return resources;
    }
}
