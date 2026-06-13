
package com.example.PathForge.recommendation;

import com.example.PathForge.dto.UsernameRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recommendation")
@CrossOrigin("*")
public class RecommendationController {

    @Autowired
    private RecommendationService
            recommendationService;

    @PostMapping("/generate")
    public List<RoadmapPhase>
    roadmap(
            @RequestBody
            UsernameRequest request) {

        return recommendationService
                .generateRoadmap(
                        request.getEmail()
                );
    }
}
