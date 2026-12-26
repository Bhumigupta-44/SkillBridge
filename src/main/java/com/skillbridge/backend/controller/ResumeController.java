
package com.skillbridge.backend.controller;

import com.skillbridge.backend.entity.Resume;
import com.skillbridge.backend.service.ResumeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/resumes")
public class ResumeController {

    private final ResumeService resumeService;

    public ResumeController(ResumeService resumeService) {
        this.resumeService = resumeService;
    }

    @PostMapping
    public Resume saveResume(@RequestBody Resume resume) {
        return resumeService.saveResume(resume);
    }
}
