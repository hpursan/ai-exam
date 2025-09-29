package com.hp.ai_exam.controller;

import com.hp.ai_exam.model.ExamPaper;
import com.hp.ai_exam.repository.SyntheticPaperRepository;
import com.hp.ai_exam.service.AiSolutionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/papers")
public class PaperController {

    private final SyntheticPaperRepository repo;
    private final AiSolutionService aiSolutionService;

    public PaperController(SyntheticPaperRepository repo, AiSolutionService aiSolutionService) {
        this.repo = repo;
        this.aiSolutionService = aiSolutionService;
    }

    // GET /api/papers
    @GetMapping
    public List<ExamPaper> getAllPapers() {
        return repo.findAll();
    }

    // GET /api/papers/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ExamPaper> getPaperById(@PathVariable("id") String id) {
        ExamPaper paper = repo.findById(id);
        if (paper == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(paper);
    }

    // POST /api/papers/{id}/answers
    @PostMapping("/{id}/answers")
    public ResponseEntity<Map<String, String>> generateAnswers(@PathVariable("id") String id) {
        ExamPaper paper = repo.findById(id);
        if (paper == null) {
            return ResponseEntity.notFound().build();
        }

        try {
            Map<String, String> answers = aiSolutionService.generateAnswers(paper);
            return ResponseEntity.ok(answers);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).build();
        }
    }
}
