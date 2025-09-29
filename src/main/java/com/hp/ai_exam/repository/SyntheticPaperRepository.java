package com.hp.ai_exam.repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hp.ai_exam.model.ExamPaper;
import com.hp.ai_exam.model.LegalStatus;
import com.hp.ai_exam.model.Question;
import org.springframework.stereotype.Repository;

import jakarta.annotation.PostConstruct;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;

@Repository
public class SyntheticPaperRepository {

    private final Map<String, ExamPaper> papers = new HashMap<>();

    @PostConstruct
    public void init() {
        ObjectMapper mapper = new ObjectMapper();
        try (InputStream is = getClass().getResourceAsStream("/data/synthetic_papers.json")) {
            List<ExamPaper> loaded = mapper.readValue(is, new TypeReference<List<ExamPaper>>() {});
            for (ExamPaper p : loaded) {
                papers.put(p.getId(), p);
            }
        } catch (IOException e) {
            // fallback: in case JSON not found, load synthetic sample
            ExamPaper sample = new ExamPaper(
                    "maths-2023-paper1",
                    "Mathematics",
                    "2023",
                    LegalStatus.PUBLIC,
                    List.of(
                            new Question("Q1", "Differentiate f(x) = 3x^2 + 2x + 1"),
                            new Question("Q2", "Solve for x: 2x + 5 = 11")
                    )
            );
            papers.put(sample.getId(), sample);
        }
    }

    public List<ExamPaper> findAll() {
        return new ArrayList<>(papers.values());
    }

    public ExamPaper findById(String id) {
        return papers.get(id);
    }
}
