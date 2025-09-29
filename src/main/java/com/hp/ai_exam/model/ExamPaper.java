package com.hp.ai_exam.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class ExamPaper {
    private String id;
    private String subject;
    private String year;
    private String paperNumber;
    private String sourceType;
    @JsonProperty("legalStatus")
    private LegalStatus status;
    private List<Question> questions;

    public ExamPaper() {}

    public ExamPaper(String id, String subject, String year, LegalStatus status, List<Question> questions) {
        this.id = id;
        this.subject = subject;
        this.year = year;
        this.status = status;
        this.questions = questions;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getYear() { return year; }
    public void setYear(String year) { this.year = year; }

    public String getPaperNumber() { return paperNumber; }
    public void setPaperNumber(String paperNumber) { this.paperNumber = paperNumber; }

    public String getSourceType() { return sourceType; }
    public void setSourceType(String sourceType) { this.sourceType = sourceType; }

    public LegalStatus getStatus() { return status; }
    public void setStatus(LegalStatus status) { this.status = status; }

    public List<Question> getQuestions() { return questions; }
    public void setQuestions(List<Question> questions) { this.questions = questions; }
}
