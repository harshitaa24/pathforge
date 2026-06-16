package com.example.PathForge.gfg.service;

import com.example.PathForge.gfg.dto.GfgAnalysisResponseDTO;
import com.example.PathForge.user.User;
import com.example.PathForge.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.PathForge.gfg.topic.TopicMappingService;
import com.example.PathForge.gfg.dto.TopicStatsDTO;
import com.example.PathForge.analytics.AnalyticsResult;
import com.example.PathForge.analytics.WeakAreaDetector;
import com.example.PathForge.gfg.GfgTopicStats;

import java.time.Year;
import java.util.*;

@Service
public class GfgAnalysisService {

    @Autowired
    private GfgApiService gfgApiService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
private WeakAreaDetector weakAreaDetector;

    @Autowired
private TopicMappingService topicMappingService;

    public GfgAnalysisResponseDTO
    analyzeUser(String email) {

        // FIND USER

        User user =
                userRepository
                        .findByEmail(
                                email
                        )
                        .orElseThrow(
                                () ->
                                        new RuntimeException(
                                                "User not found"
                                        )
                        );

        // GET USERNAME

        String username =
                user
                        .getLeetcodeUsername();

        // FETCH SUBMISSION DATA

        Map<String, Object>
                submissionResponse =
                gfgApiService
                        .getUserData(
                                username
                        );

        // FETCH ACTIVITY DATA

        Map<String, Object>
                activityResponse =
                gfgApiService
                        .getSubmissionActivity(
                                username,
                                Year.now().getValue()
                        );

        GfgAnalysisResponseDTO
                responseDTO =
                new GfgAnalysisResponseDTO();

        // TOTAL COUNT

        responseDTO.setTotal(
                (Integer)
                        submissionResponse
                                .getOrDefault(
                                        "count",
                                        0
                                )
        );

        // RESULT MAP

        Map<String, Object>
                resultMap =
                (Map<String, Object>)
                        submissionResponse
                                .get("result");

        // EASY COUNT

        Map<String, Object>
                easyMap =
                (Map<String, Object>)
                        resultMap.getOrDefault(
                                "Easy",
                                new HashMap<>()
                        );

        responseDTO.setEasy(
                easyMap.size()
        );

        // MEDIUM COUNT

        Map<String, Object>
                mediumMap =
                (Map<String, Object>)
                        resultMap.getOrDefault(
                                "Medium",
                                new HashMap<>()
                        );

        responseDTO.setMedium(
                mediumMap.size()
        );

        // HARD COUNT

        Map<String, Object>
                hardMap =
                (Map<String, Object>)
                        resultMap.getOrDefault(
                                "Hard",
                                new HashMap<>()
                        );

        responseDTO.setHard(
                hardMap.size()
        );

        // BASIC COUNT

        Map<String, Object>
                basicMap =
                (Map<String, Object>)
                        resultMap.getOrDefault(
                                "Basic",
                                new HashMap<>()
                        );

        responseDTO.setBasic(
                basicMap.size()
        );

        // SOLVED PROBLEMS

        List<Map<String, String>>
                solvedProblems =
                new ArrayList<>();

        Map<String, Integer>
        topicCountMap =
        new HashMap<>();

        List<Map<String, Object>>
                allProblems =
                new ArrayList<>();

        allProblems.addAll(
                easyMap.values()
                        .stream()
                        .map(v ->
                                (Map<String, Object>) v)
                        .toList()
        );

        allProblems.addAll(
                mediumMap.values()
                        .stream()
                        .map(v ->
                                (Map<String, Object>) v)
                        .toList()
        );

        allProblems.addAll(
                hardMap.values()
                        .stream()
                        .map(v ->
                                (Map<String, Object>) v)
                        .toList()
        );

        allProblems.addAll(
                basicMap.values()
                        .stream()
                        .map(v ->
                                (Map<String, Object>) v)
                        .toList()
        );

        Map<String, Integer>
        languageCount =
        new HashMap<>();

        for (Map<String, Object>
                problem : allProblems) {

            Map<String, String>
                    problemMap =
                    new HashMap<>();

            problemMap.put(
                    "problemName",
                    (String)
                            problem.get(
                                    "pname"
                            )
            );

            problemMap.put(
                    "language",
                    (String)
                            problem.get(
                                    "lang"
                            )
            );

            String language =
        (String)
                problem.get(
                        "lang"
                );

                languageCount.put(
                        language,

                        languageCount
                                .getOrDefault(
                                        language,
                                        0
                                ) + 1
                );

            solvedProblems
                    .add(problemMap);

                String problemName =
        (String)
                problem.get(
                        "pname"
                );

String topic =
        topicMappingService
                .getTopic(
                        problemName
                );

topicCountMap.put(
        topic,

        topicCountMap
                .getOrDefault(
                        topic,
                        0
                ) + 1
);
        }

        responseDTO
                .setSolvedProblems(
                        solvedProblems
                );

        List<TopicStatsDTO>
        topicStats =
        new ArrayList<>();

for(Map.Entry
        <String, Integer>
        entry :

        topicCountMap
                .entrySet()) {

    topicStats.add(
            new TopicStatsDTO(
                    entry.getKey(),
                    entry.getValue()
            )
    );
}

responseDTO
        .setTopicStats(
                topicStats
        );

        List<GfgTopicStats>
        gfgTopics =
        new ArrayList<>();

for(
        TopicStatsDTO
        topic :

        topicStats
) {

    gfgTopics.add(
            new GfgTopicStats(
                    topic
                            .getTopic(),

                    topic
                            .getSolvedCount()
            )
    );
}

AnalyticsResult
        analytics =
        weakAreaDetector
                .analyzeGfgTopics(
                        gfgTopics
                );

responseDTO
        .setAnalytics(
                analytics
        );

        String primaryLanguage =
        languageCount
                .entrySet()
                .stream()
                .max(
                        Map.Entry
                                .comparingByValue()
                )
                .map(
                        Map.Entry::getKey
                )
                .orElse(
                        "Unknown"
                );

responseDTO
        .setPrimaryLanguage(
                primaryLanguage
        );

        // ACTIVITY

        Map<String, Integer>
                activityMap =
                new HashMap<>();

        Map<String, Object>
                activityResult =
                (Map<String, Object>)
                        activityResponse
                                .get("result");

        for (String key :
                activityResult.keySet()) {

            activityMap.put(
                    key,
                    (Integer)
                            activityResult
                                    .get(key)
            );
        }

        responseDTO
                .setActivity(
                        activityMap
                );

        responseDTO
                .setCurrentStreak(
                        calculateCurrentStreak(
                        activityMap
                )
        );

        // ==================
// CONSISTENCY SCORE
// ==================

int activeDays =
        activityMap
                .size();

int streak =
        calculateCurrentStreak(
                activityMap
        );

int consistencyScore =
        calculateConsistency(
                activeDays,
                streak
        );

responseDTO
        .setConsistencyScore(
                consistencyScore
        );

        // ==================
// READINESS SCORE
// ==================

int readinessScore =
        calculateReadiness(
                analytics,
                consistencyScore,
                responseDTO
        );

responseDTO
        .setReadinessScore(
                readinessScore
        );

return responseDTO;
}

// ==================
// HELPER METHODS
// ==================

private int
calculateConsistency(
        int activeDays,
        int streak
) {

    int score = 0;

    // ACTIVE DAYS SCORE

    if(activeDays > 50) {

        score += 50;

    } else if(
            activeDays > 20
    ) {

        score += 30;

    } else {

        score += 10;
    }

    // STREAK SCORE

    if(streak > 20) {

        score += 50;

    } else if(
            streak > 7
    ) {

        score += 30;

    } else {

        score += 10;
    }

    return Math.min(
            score,
            100
    );
}

private int
calculateCurrentStreak(
        Map<String, Integer>
                activityMap
) {

    int streak = 0;

    java.time.LocalDate
            date =
            java.time
                    .LocalDate
                    .now();

    // If today inactive,
    // start yesterday

    if(!activityMap
            .containsKey(
                    date
                    .toString()
            )) {

        date =
                date
                .minusDays(1);
    }

    while(true) {

        String currentDate =
                date.toString();

        Integer submissions =
                activityMap
                        .get(
                                currentDate
                        );

        if(submissions != null
        &&
        submissions > 0) {

            streak++;

            date =
                    date.minusDays(1);

        } else {

            break;
        }
    }

    return streak;
}

private int
calculateReadiness(
        AnalyticsResult
                analytics,

        int
                consistencyScore,

        GfgAnalysisResponseDTO
                dto
) {

    // ==================
    // TOPIC SCORE
    // ==================

    int strong =
            analytics
                    .getStrongTopics()
                    .size();

    int moderate =
            analytics
                    .getModerateTopics()
                    .size();

    int weak =
            analytics
                    .getWeakTopics()
                    .size();

    int total =
            strong +
            moderate +
            weak;

    int topicScore = 0;

    if(total > 0) {

        topicScore =
                (
                        strong * 100
                        +
                        moderate * 60
                        +
                        weak * 20
                ) / total;
    }

    // ==================
    // DIFFICULTY SCORE
    // ==================

    int totalSolved =
            dto.getTotal();

    double mediumRatio =
            (dto.getMedium()
            * 100.0)
            /
            totalSolved;

    double hardRatio =
            (dto.getHard()
            * 100.0)
            /
            totalSolved;

    int difficultyScore;

    if(
        mediumRatio > 35
        &&
        hardRatio > 10
    ) {

        difficultyScore =
                90;

    } else if(
            mediumRatio > 20
    ) {

        difficultyScore =
                70;

    } else {

        difficultyScore =
                40;
    }

    // ==================
    // FINAL SCORE
    // ==================

    return (int)
            (
                    topicScore
                    * 0.45

                    +

                    consistencyScore
                    * 0.30

                    +

                    difficultyScore
                    * 0.25
            );
}
}