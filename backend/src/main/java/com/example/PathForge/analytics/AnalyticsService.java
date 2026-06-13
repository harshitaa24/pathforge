
package com.example.PathForge.analytics;

import com.example.PathForge.leetcode.ContestStats;
import com.example.PathForge.leetcode.LeetCodeService;
import com.example.PathForge.leetcode.LeetCodeStats;
import com.example.PathForge.leetcode.SubmissionCalendar;
import com.example.PathForge.leetcode.TopicStats;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.PathForge.analytics.WeakAreaDetector;

import java.util.List;

@Service
public class AnalyticsService {

    @Autowired
    private LeetCodeService leetCodeService;

    @Autowired
    private WeakAreaDetector weakAreaDetector;

    @Autowired private ConsistencyAnalyzer consistencyAnalyzer;

    @Autowired
private ReadinessCalculator readinessCalculator;

    public AnalyticsResult analyze(String email) {

        List<TopicStats> topics =leetCodeService.fetchTopicStats(email);

        return weakAreaDetector.analyzeTopics(topics);
    }

   
public ConsistencyResult analyzeConsistency(String email) {

    SubmissionCalendar calendar =leetCodeService.getSubmissionCalendar(email);

    return consistencyAnalyzer.analyze(calendar);
}

public ReadinessResult calculateReadiness(String email) {

    AnalyticsResult analytics = analyze(email);

    ConsistencyResult consistency = analyzeConsistency(email);

    ContestStats contest = leetCodeService.getContestStats(email);

    LeetCodeStats stats = leetCodeService.syncProfile(email);

    return readinessCalculator.calculate(
            analytics,
            consistency,
            contest,
            stats
    );
}

}
