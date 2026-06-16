package com.example.PathForge.gfg.service;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class GfgApiService {

    public Map<String, Object> getUserData(
            String username
    ) {

        String url =
                "https://practiceapi.geeksforgeeks.org/api/v1/user/problems/submissions/";

        RestTemplate restTemplate =
                new RestTemplate();

        HttpHeaders headers =
                new HttpHeaders();

        headers.setContentType(
                MediaType.APPLICATION_JSON
        );

        Map<String, String> requestBody =
                Map.of(
                        "handle",
                        username,
                        "requestType",
                        "",
                        "year",
                        "",
                        "month",
                        ""
                );

        HttpEntity<Map<String, String>>
                requestEntity =
                new HttpEntity<>(
                        requestBody,
                        headers
                );

        ResponseEntity<Map> response =
                restTemplate.exchange(
                        url,
                        HttpMethod.POST,
                        requestEntity,
                        Map.class
                );

        return response.getBody();
    }

    public Map<String, Object>
getSubmissionActivity(
        String username,
        int year
) {

    String url =
            "https://practiceapi.geeksforgeeks.org/api/v1/user/problems/submissions/";

    RestTemplate restTemplate =
            new RestTemplate();

    HttpHeaders headers =
            new HttpHeaders();

    headers.setContentType(
            MediaType.APPLICATION_JSON
    );

    Map<String, Object> requestBody =
            Map.of(
                    "handle",
                    username,

                    "requestType",
                    "getYearwiseUserSubmissions",

                    "year",
                    year,

                    "month",
                    ""
            );

    HttpEntity<Map<String, Object>>
            requestEntity =
            new HttpEntity<>(
                    requestBody,
                    headers
            );

    ResponseEntity<Map> response =
            restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    requestEntity,
                    Map.class
            );

    return response.getBody();
}
}