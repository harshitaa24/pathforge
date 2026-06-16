package com.example.PathForge.gfg.controller;

import com.example.PathForge.dto.UsernameRequest;
import com.example.PathForge.gfg.dto.GfgAnalysisResponseDTO;
import com.example.PathForge.gfg.service.GfgAnalysisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/gfg")
@CrossOrigin("*")
public class GfgController {

    @Autowired
    private GfgAnalysisService
            gfgAnalysisService;

    @PostMapping("/dashboard")
    public GfgAnalysisResponseDTO
    analyzeUser(
            @RequestBody
            UsernameRequest request
    ) {

        return gfgAnalysisService
                .analyzeUser(
                        request.getEmail()
                );
    }
}