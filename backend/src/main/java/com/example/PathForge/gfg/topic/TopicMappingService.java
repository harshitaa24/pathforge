package com.example.PathForge.gfg.topic;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

@Service
public class TopicMappingService {

    private final Map<String, String>
            topicMap =
            new HashMap<>();

    @PostConstruct
    public void loadDataset() {

        try {

            InputStream inputStream =
                    getClass()
                            .getClassLoader()
                            .getResourceAsStream(
                                    "dataset/gfg_topic_mapping.csv"
                            );

            if(inputStream == null) {

                throw new RuntimeException(
                        "CSV file not found"
                );
            }

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(
                                    inputStream,
                                    StandardCharsets.UTF_8
                            )
                    );

            String line;

            // skip header
            reader.readLine();

            while((line =
                    reader.readLine())
                    != null) {

                String[] parts =
                        line.split(",");

                if(parts.length >= 3) {

                    String problemName =
                            parts[1]
                                    .trim()
                                    .toLowerCase();

                    String topic =
                            parts[2]
                                    .trim();

                    topicMap.put(
                            problemName,
                            topic
                    );
                }
            }

            System.out.println(
                    "Loaded Topics: "
                    + topicMap.size()
            );

        } catch(Exception e) {

            e.printStackTrace();
        }
    }

    public String getTopic(
        String problemName
) {

    String normalizedProblem =
            normalizeText(
                    problemName
            );

    // EXACT MATCH

    if(topicMap.containsKey(
            normalizedProblem
    )) {

        return topicMap.get(
                normalizedProblem
        );
    }

    // FUZZY MATCH

    String bestTopic =
            "Unknown";

    int bestScore = 0;

    for(Map.Entry
            <String, String>
            entry :

            topicMap
                    .entrySet()) {

        String csvProblem =
                normalizeText(
                        entry.getKey()
                );

        int score = 0;

        String[] words =
                normalizedProblem
                        .split(" ");

        for(String word :
                words) {

            if(word.length() > 2
            &&
            csvProblem.contains(
                    word
            )) {

                score++;
            }
        }

        if(score > bestScore) {

            bestScore =
                    score;

            bestTopic =
                    entry.getValue();
        }
    }

    // threshold

    if(bestScore >= 2) {

        return bestTopic;
    }

    return "Unknown";
}

private String normalizeText(
        String text
) {

    return text
            .toLowerCase()
            .replaceAll(
                    "[^a-z0-9 ]",
                    ""
            )
            .replaceAll(
                    "\\s+",
                    " "
            )
            .trim();
}
}