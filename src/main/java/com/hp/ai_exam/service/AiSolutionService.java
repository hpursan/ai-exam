package com.hp.ai_exam.service;

import com.hp.ai_exam.model.ExamPaper;
import com.hp.ai_exam.model.Question;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AiSolutionService {

    public Map<String, String> generateAnswers(ExamPaper paper) {
        Map<String, String> answers = new HashMap<>();
        for (Question q : paper.getQuestions()) {
            answers.put(q.getId(), "Stub answer for: " + q.getText());
        }
        return answers;
    }

    public Map<String, Boolean> verifyAnswers(Map<String, String> answers) {
        Map<String, Boolean> verification = new HashMap<>();
        for (String qid : answers.keySet()) {
            verification.put(qid, true);
        }
        return verification;
    }
}
