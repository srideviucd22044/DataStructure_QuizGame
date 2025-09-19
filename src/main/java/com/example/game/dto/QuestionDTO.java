package com.example.game.dto;

import java.util.List;

public class QuestionDTO {
    private Long id;
    private String questionText;
    private List<String> hints;       // text clues
    private List<String> hintImages;  // image paths (e.g., "/images/stack_hint1.png")

    public QuestionDTO() {}

    public QuestionDTO(Long id, String questionText, List<String> hints, List<String> hintImages) {
        this.id = id;
        this.questionText = questionText;
        this.hints = hints;
        this.hintImages = hintImages;
    }

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getQuestionText() { return questionText; }
    public void setQuestionText(String questionText) { this.questionText = questionText; }
    public List<String> getHints() { return hints; }
    public void setHints(List<String> hints) { this.hints = hints; }
    public List<String> getHintImages() { return hintImages; }
    public void setHintImages(List<String> hintImages) { this.hintImages = hintImages; }
}
