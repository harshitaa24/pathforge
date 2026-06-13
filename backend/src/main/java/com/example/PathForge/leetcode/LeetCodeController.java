package com.example.PathForge.leetcode;


import com.example.PathForge.dto.UsernameRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/leetcode")
@CrossOrigin("*")
public class LeetCodeController {

    @Autowired
    private LeetCodeService leetCodeService;

    @PostMapping("/sync")
    public LeetCodeStats syncProfile(
        @RequestBody UsernameRequest request) {

        return leetCodeService.syncProfile(
        request.getEmail()
    );
}

    @PostMapping("/topics")
    public List<TopicStats> getTopics(
        @RequestBody UsernameRequest request) {

            return leetCodeService
            .fetchTopicStats(
                request.getEmail()
            );
}

    @PostMapping("/calendar")
    public SubmissionCalendar calendar(
        @RequestBody UsernameRequest request) {

            return leetCodeService
            .getSubmissionCalendar(
                    request.getEmail()
            );
}

    @PostMapping("/contest")
    public ContestStats contest(
        @RequestBody UsernameRequest request) {

            return leetCodeService
            .getContestStats(
                    request.getEmail()
            );
}
    }
