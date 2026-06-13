package com.example.PathForge.leetcode;


import com.example.PathForge.user.User;
import com.example.PathForge.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;
import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import java.time.LocalDate;
import java.time.Instant;
import java.time.ZoneId;

@Service
public class LeetCodeService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RestTemplate restTemplate;

    public LeetCodeStats syncProfile(String email) {

    User user = userRepository
            .findByEmail(email)
            .orElse(null);

    if(user == null) {
        return null;
    }

    String username =
            user.getLeetcodeUsername();

    String url =
            "https://leetcode.com/graphql";

    String query = """
    query getUserProfile($username: String!) {
      matchedUser(username: $username) {

        username

        submitStats {

          acSubmissionNum {
            difficulty
            count
          }

          totalSubmissionNum {
            difficulty
            count
          }
        }

        profile {
          ranking
        }
      }
    }
    """;

    Map<String, Object> variables =
            new HashMap<>();

    variables.put(
            "username",
            username
    );

    Map<String, Object> requestBody =
            new HashMap<>();

    requestBody.put("query", query);
    requestBody.put(
            "variables",
            variables
    );

    HttpHeaders headers =
            new HttpHeaders();

    headers.setContentType(
            MediaType.APPLICATION_JSON
    );

    HttpEntity<Map<String, Object>>
            entity =
            new HttpEntity<>(
                    requestBody,
                    headers
            );

    ResponseEntity<String> response =
            restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    entity,
                    String.class
            );

    try {

        ObjectMapper mapper =
                new ObjectMapper();

        JsonNode root =
                mapper.readTree(
                        response.getBody()
                );

        JsonNode userNode =
                root.path("data")
                        .path("matchedUser");

        String fetchedUsername =
                userNode.path("username")
                        .asText();

        JsonNode stats =
                userNode.path("submitStats")
                        .path("acSubmissionNum");
        
        JsonNode totalStats =
        userNode.path("submitStats")
                .path("totalSubmissionNum");

        int easy = 0;
        int medium = 0;
        int hard = 0;
        int total = 0;
        int totalSubmissions = 0;

        for(JsonNode stat : stats) {

            String difficulty =
                    stat.path("difficulty")
                            .asText();

            int count =
                    stat.path("count")
                            .asInt();

            switch (difficulty) {

                case "Easy":
                    easy = count;
                    break;

                case "Medium":
                    medium = count;
                    break;

                case "Hard":
                    hard = count;
                    break;

                case "All":
                    total = count;
                    break;
            }
        }
        for(JsonNode stat : totalStats) {

                String difficulty =
                stat.path("difficulty").asText();

                if(difficulty.equals("All")) {

                totalSubmissions = stat.path("count").asInt();
                break;
        }
        }

        int ranking =
                userNode.path("profile")
                        .path("ranking")
                        .asInt();

        double acceptanceRate = 0;

if(totalSubmissions > 0) {

    acceptanceRate =
            ((double) total
                    / totalSubmissions)
                    * 100;
}

        return new LeetCodeStats(
                fetchedUsername,
                easy,
                medium,
                hard,
                total,
                ranking,
                 Math.round(
                acceptanceRate * 100
        ) / 100.0
        );

    } catch (Exception e) {

        e.printStackTrace();
        return null;
    }
}

public List<TopicStats> fetchTopicStats(
        String email) {

    User user = userRepository
            .findByEmail(email)
            .orElse(null);

    if(user == null) {
        return List.of();
    }

    String username =
            user.getLeetcodeUsername();

    String url =
            "https://leetcode.com/graphql";

    String query = """
        query skillStats($username: String!) {
          matchedUser(username: $username) {
            tagProblemCounts {
              advanced {
                tagName
                problemsSolved
              }
              intermediate {
                tagName
                problemsSolved
              }
              fundamental {
                tagName
                problemsSolved
              }
            }
          }
        }
        """;

    Map<String, Object> variables =
            new HashMap<>();

    variables.put(
            "username",
            username
    );

    Map<String, Object> requestBody =
            new HashMap<>();

    requestBody.put("query", query);
    requestBody.put(
            "variables",
            variables
    );

    HttpHeaders headers =
            new HttpHeaders();

    headers.setContentType(
            MediaType.APPLICATION_JSON
    );

    HttpEntity<Map<String, Object>>
            entity =
            new HttpEntity<>(
                    requestBody,
                    headers
            );

    ResponseEntity<String> response =
            restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    entity,
                    String.class
            );

    try {

        ObjectMapper mapper =
                new ObjectMapper();

        JsonNode root =
                mapper.readTree(
                        response.getBody()
                );

        JsonNode tagCounts =
                root.path("data")
                        .path("matchedUser")
                        .path("tagProblemCounts");

        List<TopicStats> topics =
                new ArrayList<>();

        String[] categories = {
                "fundamental",
                "intermediate",
                "advanced"
        };

        for(String category :
                categories) {

            for(JsonNode tag :
                    tagCounts.path(category)) {

                String tagName =
                        tag.path("tagName")
                                .asText();

                int solved =
                        tag.path(
                                "problemsSolved")
                                .asInt();

                topics.add(
                        new TopicStats(
                                tagName,
                                solved
                        )
                );
            }
        }

        return topics;

    } catch(Exception e) {

        e.printStackTrace();
        return List.of();
    }
}

public SubmissionCalendar getSubmissionCalendar(
        String email) {

    User user = userRepository
            .findByEmail(email)
            .orElse(null);

    if(user == null) {
        return null;
    }

    String username =
            user.getLeetcodeUsername();

    String url =
            "https://leetcode.com/graphql";

    String query = """
        query userCalendar($username: String!) {
          matchedUser(username: $username) {
            userCalendar {
              submissionCalendar
            }
          }
        }
        """;

    Map<String, Object> variables =
            new HashMap<>();

    variables.put(
            "username",
            username
    );

    Map<String, Object> requestBody =
            new HashMap<>();

    requestBody.put("query", query);
    requestBody.put(
            "variables",
            variables
    );

    HttpHeaders headers =
            new HttpHeaders();

    headers.setContentType(
            MediaType.APPLICATION_JSON
    );

    HttpEntity<Map<String, Object>>
            entity =
            new HttpEntity<>(
                    requestBody,
                    headers
            );

    ResponseEntity<String> response =
            restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    entity,
                    String.class
            );

    try {

        ObjectMapper mapper =
                new ObjectMapper();

        JsonNode root =
                mapper.readTree(
                        response.getBody()
                );

        String calendarJson =
                root.path("data")
                        .path("matchedUser")
                        .path("userCalendar")
                        .path("submissionCalendar")
                        .asText();

        Map<String, Integer> submissions =
                mapper.readValue(
                        calendarJson,
                        Map.class
                );

        int activeDays = 0;
        int streak = 0;

        LocalDate today =
                LocalDate.now();

        for(String timestamp :
                submissions.keySet()) {

            int count =
                    submissions.get(timestamp);

            if(count > 0) {
                activeDays++;
            }
        }

        while(true) {

            long epoch =
                    today.atStartOfDay(
                            ZoneId.systemDefault()
                    )
                    .toEpochSecond();

            String key =
                    String.valueOf(epoch);

            Integer count =
                    submissions.get(key);

            if(count != null &&
                    count > 0) {

                streak++;
                today =
                        today.minusDays(1);

            } else {
                break;
            }
        }

        return new SubmissionCalendar(
                activeDays,
                streak,
                submissions
        );

    } catch(Exception e) {

        e.printStackTrace();
        return null;
    }
}

public ContestStats getContestStats(
        String email) {

    User user = userRepository
            .findByEmail(email)
            .orElse(null);

    if(user == null) {
        return null;
    }

    String username =
            user.getLeetcodeUsername();

    String url =
            "https://leetcode.com/graphql";

    String query = """
        query userContestRanking($username: String!) {
          userContestRanking(username: $username) {
            attendedContestsCount
            rating
            globalRanking
            topPercentage
          }
        }
        """;

    Map<String, Object> variables =
            new HashMap<>();

    variables.put(
            "username",
            username
    );

    Map<String, Object> requestBody =
            new HashMap<>();

    requestBody.put(
            "query",
            query
    );

    requestBody.put(
            "variables",
            variables
    );

    HttpHeaders headers =
            new HttpHeaders();

    headers.setContentType(
            MediaType.APPLICATION_JSON
    );

    HttpEntity<Map<String, Object>>
            entity =
            new HttpEntity<>(
                    requestBody,
                    headers
            );

    ResponseEntity<String> response =
            restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    entity,
                    String.class
            );

    try {

        ObjectMapper mapper =
                new ObjectMapper();

        JsonNode root =
                mapper.readTree(
                        response.getBody()
                );

        JsonNode contestNode =
                root.path("data")
                        .path(
                            "userContestRanking"
                        );

        if(contestNode.isMissingNode()
                || contestNode.isNull()) {

            return new ContestStats(
                    0,
                    0,
                    0,
                    100
            );
        }

        double rating =
                contestNode.path(
                        "rating")
                        .asDouble();

        int contests =
                contestNode.path(
                        "attendedContestsCount")
                        .asInt();

        int globalRanking =
                contestNode.path(
                        "globalRanking")
                        .asInt();

        double topPercentage =
                contestNode.path(
                        "topPercentage")
                        .asDouble();

        return new ContestStats(
                rating,
                contests,
                globalRanking,
                topPercentage
        );

    } catch(Exception e) {

        e.printStackTrace();
        return null;
    }
}
}
